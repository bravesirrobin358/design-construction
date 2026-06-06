import datetime
import pandas as pd
import streamlit as st
from utils.api_endpoints import (
    add_team_member,
    get_all_students,
    get_teams_for_course,
    modify_team_parameters,
    remove_team_member,
    update_team_parameters,
)
from utils.authentication import loginWrapper
from utils.dataframe_utils import format_dates, map_ids_to_names
from utils.sidebar import sidebar

st.set_page_config(page_title="Manage Teams", layout="wide")


def get_added_and_removed_members(list1, list2):
    """
    Compares two lists and identifies added and removed members.

    Args:
        list1 (list): The original list.
        list2 (list): The updated list.

    Returns:
        tuple: (added_members, removed_members)
    """
    added_members = [item for item in list2 if item not in list1]
    removed_members = [item for item in list1 if item not in list2]
    return added_members, removed_members


def team_management_page():
    if "course" not in st.session_state:
        st.switch_page("homepage.py")
    sidebar()
    st.header(f"Manage {st.session_state.course}")

    with st.expander(label="Set/Update Team Parameters For Course", expanded=False):
        with st.form(key="set_param_form"):
            max_team_size: int = st.number_input(label="Max Team Size", min_value=1)
            min_team_size: int = st.number_input(label="Min Team Size", min_value=1)
            team_formation_deadline: datetime.date = st.date_input(
                label="Team Formation Deadline", min_value=datetime.date.today() + datetime.timedelta(days=1)
            )

            invalid_input: bool = max_team_size < min_team_size

            submit = st.form_submit_button()

            if submit and not invalid_input:
                status: bool = update_team_parameters(
                    {
                        "teamParametersId": st.session_state.course,
                        "minTeamSize": min_team_size,
                        "maxTeamSize": max_team_size,
                        "teamFormationDeadLine": team_formation_deadline.isoformat(),
                    },
                    token=st.session_state.user_info["idToken"],
                )

                if status:
                    st.success("Class Parameters Updated.")
                else:
                    st.error("Failed to update class parameters.")

            elif submit and invalid_input:
                st.error("Inputted Parameters are Invalid.")

    st.header(f"Visualize Teams")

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

    with st.expander(label="Modify a Team's Parameters", expanded=True):
        with st.form(key="search_team_params_form"):
            team_id: str = st.text_input(label="Enter Team ID")
            search: bool = st.form_submit_button()

            if search:
                st.session_state.searched_team_params = (
                    st.session_state.teams.loc[st.session_state.teams["id"] == team_id]
                    .iloc[0]
                    .to_dict()
                )

        if "searched_team_params" in st.session_state:
            with st.form(key="update_given_team_param_form"):
                st.write("Change Team Parameters")

                max_team_size: int = st.number_input(
                    label="Max Team Size",
                    value=st.session_state.searched_team_params["maxTeamSize"],
                    min_value=1,
                )

                min_team_size: int = st.number_input(
                    label="Min Team Size",
                    value=st.session_state.searched_team_params["minTeamSize"],
                    min_value=1,
                )

                team_formation_deadline: datetime.date = st.date_input(
                    label="Team Formation Deadline",
                    value=st.session_state.searched_team_params.get(
                        "teamFormationDeadline", datetime.date(2024, 6, 2)
                    ),
                )

                input_valid: bool = (
                    min_team_size <= max_team_size
                    and min_team_size > 0
                    and max_team_size > 0
                )
                submit: bool = st.form_submit_button()

            if submit and input_valid:
                status: bool = modify_team_parameters(
                    {
                        "teamParametersId": team_id,
                        "minTeamSize": min_team_size,
                        "maxTeamSize": max_team_size,
                        "teamFormationDeadLine": team_formation_deadline.isoformat(),
                    },
                    st.session_state.user_info["idToken"],
                )

                if status:
                    st.success("Update Made!")
                else:
                    st.error("Update Failed.")

            elif submit and not input_valid:
                st.error("The provided parameters are not valid.")

    with st.expander(label="Add/Remove Members from Team", expanded=True):
        with st.form(key="search_team_members_form"):
            team_id: str = st.text_input(label="Enter Team ID")
            search: bool = st.form_submit_button()

            if search:
                st.session_state.searched_team_members = (
                    st.session_state.teams.loc[st.session_state.teams["id"] == team_id]
                    .iloc[0]
                    .to_dict()["teamMembers"]
                )

        if "searched_team_members" in st.session_state:
            with st.form(key="modify_team_members_form"):
                updated_members: list[str] = st.multiselect(
                    label="Set Team Members",
                    options=list(st.session_state.id_to_name_mapping.values()),
                    default=st.session_state.searched_team_members,
                )

                submit: bool = st.form_submit_button()

                if submit:
                    # logic for checking what team members were added/removed
                    added_members, removed_members = get_added_and_removed_members(
                        st.session_state.searched_team_members, updated_members
                    )

                    name_to_id: dict = {
                        value: key
                        for key, value in st.session_state.id_to_name_mapping.items()
                    }

                    print(name_to_id)

                    for member in added_members:
                        user_id = name_to_id[member]
                        print(team_id)
                        print(user_id)
                        add_team_member(
                            team_id, user_id, st.session_state.user_info["idToken"]
                        )

                    for member in removed_members:
                        user_id = name_to_id[member]
                        remove_team_member(
                            team_id, user_id, st.session_state.user_info["idToken"]
                        )

                    st.success("Updated Team Members")


loginWrapper(team_management_page)
