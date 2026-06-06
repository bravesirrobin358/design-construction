import streamlit as st
from utils.callbacks import redirect_to_team_page
from utils.firebase_auth_utils import delete_account, sign_out


def sidebar():
    with st.sidebar:

        homepage = st.button(label="Home :house:")

        if homepage:
            st.switch_page("homepage.py")

        courses: list[str] = ["SEG3102"]

        st.write("**Courses:**")

        seg_clicked = st.button(
            label=courses[0] + ":computer:",
        )

        if seg_clicked:
            clear_page_session()
            redirect_to_team_page(courses[0])

        # Sign out
        st.button(label="Sign Out", on_click=sign_out, type="primary")


def clear_page_session() -> None:
    keys_to_keep = {"user_info", "signed_in"}  # Keys to preserve
    keys_to_delete = [key for key in st.session_state.keys() if key not in keys_to_keep]

    for key in keys_to_delete:
        del st.session_state[key]
