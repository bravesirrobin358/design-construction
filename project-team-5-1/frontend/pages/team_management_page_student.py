import pandas as pd
import streamlit as st
from utils.api_endpoints import (
    accept_student,
    create_team,
    get_all_students,
    get_teams_for_course,
    join_team,
    quit_team,
)
from utils.authentication import loginWrapper
from utils.dataframe_utils import format_dates, map_ids_to_names
from utils.sidebar import sidebar


def my_full_name() -> str:
    return (
        st.session_state.user_info["firstName"]
        + " "
        + st.session_state.user_info["givenName"]
    )


def is_in_team() -> bool:
    """
    Checks if the user is in a team by verifying if their full name is in the 'teamMembers' column
    of the session_state.teams DataFrame.

    If the user is found in a team:
        - Sets st.session_state.my_team to the row (as a 1-row DataFrame) where the condition matches.
        - Sets st.session_state.my_team_id to the 'id' column of that row.
        - Sets st.session_state.candidates to the 'candidateMembers' of that row.

    Returns:
        bool: True if the user is in a team, False otherwise.
    """
    my_name = my_full_name()

    # Find the row where the user's name is in the 'teamMembers' column
    for index, row in st.session_state.teams.iterrows():
        if my_name in row["teamMembers"]:
            # Set the row as a 1-row DataFrame
            st.session_state.my_team = st.session_state.teams.loc[[index]]
            st.session_state.my_team_id = row["id"]
            st.session_state.candidates = row["candidateMembers"]
            return True

    # If no match is found, return False
    return False


def is_liaison_of_team() -> bool:
    """
    Checks if the user is a liaison of a team by verifying if their full name is in the 'liaison' column
    of the session_state.teams DataFrame.

    Returns:
        bool: True if the user is a liaison, False otherwise.
    """
    my_name = my_full_name()
    return any(my_name == liaison for liaison in st.session_state.teams["liaison"])


def team_management_page():
    if "course" not in st.session_state:
        st.switch_page("homepage.py")

    if "all_students" not in st.session_state:
        st.session_state.all_students = pd.DataFrame(
            get_all_students(st.session_state.user_info["idToken"])
        )

    if "id_to_name_mapping" not in st.session_state:
        st.session_state.id_to_name_mapping = {
            row["id"]: f"{row['firstName']} {row['givenName']}"
            for _, row in st.session_state.all_students.iterrows()
        }

    if "teams" not in st.session_state:
        # get teams
        with st.status(label="Getting Teams..."):
            unnormalized_teams: pd.DataFrame = pd.DataFrame(
                get_teams_for_course(
                    st.session_state.course, st.session_state.user_info["idToken"]
                )
            )  # Get teams

            unnormalized_teams["teamMembers"] = unnormalized_teams["teamMembers"].apply(
                map_ids_to_names
            )
            unnormalized_teams["liaison"] = unnormalized_teams["liaison"].apply(
                map_ids_to_names
            )
            unnormalized_teams["candidateMembers"] = unnormalized_teams[
                "candidateMembers"
            ].apply(map_ids_to_names)

            unnormalized_teams["teamMembers"] = unnormalized_teams.apply(
                lambda row: (
                    row["teamMembers"] + [row["liaison"]]
                    if row["liaison"] not in row["teamMembers"]
                    else row["teamMembers"]
                ),
                axis=1,
            )

            unnormalized_teams["dateOfCreation"] = unnormalized_teams[
                "dateOfCreation"
            ].apply(format_dates)

            unnormalized_teams["dateOfCreation"] = pd.to_datetime(
                unnormalized_teams["dateOfCreation"],
                format="%Y-%m-%d",
                errors="coerce",
            ).dt.date

            expanded_params: pd.DataFrame = pd.json_normalize(
                unnormalized_teams["teamParameters"]
            )

            st.session_state.teams = pd.concat(
                [unnormalized_teams.drop(columns=["teamParameters"]), expanded_params],
                axis=1,
            )

            st.session_state.teams["teamFormationDeadline"] = st.session_state.teams[
                "teamFormationDeadline"
            ].apply(format_dates)

            st.session_state.teams["teamFormationDeadline"] = pd.to_datetime(
                st.session_state.teams["teamFormationDeadline"],
                format="%Y-%m-%d",
                errors="coerce",
            ).dt.date

    sidebar()

    # if student not in team, give option to create team
    if not is_in_team():
        st.header(f"Available teams")
        refresh: bool = st.button(label="Refresh Teams")

        if refresh:
            del st.session_state.teams
            st.rerun()

        st.dataframe(
            st.session_state.teams,
            use_container_width=True,
            hide_index=True,
            column_order=(
                "id",
                "name",
                "teamMembers",
                "candidateMembers",
                "liaison",
                "dateOfCreation",
                "teamFormationDeadline",
                "minTeamSize",
                "maxTeamSize",
                "complete",
            ),
            column_config={
                "id": st.column_config.TextColumn(label="Team ID"),
                "name": st.column_config.TextColumn(label="Team Name"),
                "teamMembers": st.column_config.ListColumn(
                    label="Team Members",
                ),
                "candidateMembers": st.column_config.ListColumn(
                    label="Candidate Members",
                ),
                "liaison": st.column_config.TextColumn(label="Liaison"),
                "dateOfCreation": st.column_config.DateColumn(label="Date of Creation"),
                "teamFormationDeadline": st.column_config.DateColumn(
                    label="Team Formation Deadline"
                ),
                "minTeamSize": st.column_config.NumberColumn(label="Min Team Size"),
                "maxTeamSize": st.column_config.NumberColumn(label="Max Team Size"),
                "complete": st.column_config.CheckboxColumn(label="Complete"),
            },
        )

        with st.form(key="Team Creation Form"):
            st.write("Create your Own Team")
            team_name: str = st.text_input(label="Team Name")

            submit = st.form_submit_button(label="Create Team")

        if submit:
            create_team(
                team_name,
                st.session_state.course,
                st.session_state.user_info["idToken"],
            )
            del st.session_state.teams
            st.rerun()

        # if student not in team show dataframe of all non-complete teams and give option to send team join request
        with st.expander(label="Request to Join Team", expanded=True):
            with st.form(key="team_application_form"):
                team_id = st.text_input(label="Enter Team ID")

                submit = st.form_submit_button()

                if submit:
                    join_team(team_id, st.session_state.user_info["idToken"])
                    st.success("Sent Team Join Request")

    else:
        st.header(f"My Team")
        # Display team info
        st.dataframe(
            st.session_state.my_team,
            use_container_width=True,
            hide_index=True,
            column_order=(
                "id",
                "name",
                "teamMembers",
                "candidateMembers",
                "liaison",
                "dateOfCreation",
                "teamFormationDeadline",
                "minTeamSize",
                "maxTeamSize",
                "complete",
            ),
            column_config={
                "id": st.column_config.TextColumn(label="Team ID"),
                "name": st.column_config.TextColumn(label="Team Name"),
                "teamMembers": st.column_config.ListColumn(
                    label="Team Members",
                ),
                "candidateMembers": st.column_config.ListColumn(
                    label="Candidate Members",
                ),
                "liaison": st.column_config.TextColumn(label="Liaison"),
                "dateOfCreation": st.column_config.DateColumn(label="Date of Creation"),
                "teamFormationDeadline": st.column_config.DateColumn(
                    label="Team Formation Deadline"
                ),
                "minTeamSize": st.column_config.NumberColumn(label="Min Team Size"),
                "maxTeamSize": st.column_config.NumberColumn(label="Max Team Size"),
                "complete": st.column_config.CheckboxColumn(label="Complete"),
            },
        )

        if is_liaison_of_team():
            # handle team join requests
            # display request
            candidate_dict: dict = {
                key: value
                for key, value in st.session_state.id_to_name_mapping.items()
                if value in st.session_state.candidates
            }

            if candidate_dict:
                st.write("**Students Applying to Join Your Team**")
                st.dataframe(candidate_dict)
                with st.form(key="liaison_form"):
                    st.write("**Manage Requests**")
                    student_name = st.selectbox(
                        label="Select User", options=st.session_state.candidates
                    )
                    accept_deny = st.selectbox(
                        "Accept or Deny", options=["Accept", "Deny"]
                    )

                    submit = st.form_submit_button()

                    name_to_id: dict = {
                        value: key
                        for key, value in st.session_state.id_to_name_mapping.items()
                    }

                    if submit and accept_deny == "Accept":
                        accept_student(
                            st.session_state.my_team_id,
                            name_to_id[student_name],
                            st.session_state.user_info["idToken"],
                        )
                        st.success("Accepted Student")

                    if submit and accept_deny == "Deny":
                        st.success("Denied Student")

            else:
                st.warning("No Pending Team Join Applications")

        # Give quit option
        quit_team_btn: bool = st.button(label="Quit Team")

        if quit_team_btn:
            quit_team(
                st.session_state.my_team_id, st.session_state.user_info["idToken"]
            )
            del st.session_state.teams
            st.rerun()


loginWrapper(team_management_page)
