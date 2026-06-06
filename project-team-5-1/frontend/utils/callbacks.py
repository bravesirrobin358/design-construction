import streamlit as st


def redirect_to_team_page(course: str):
    st.session_state.course = course
    st.switch_page(
        f"pages/team_management_page_{st.session_state.user_info['role'].lower()}.py"
    )
