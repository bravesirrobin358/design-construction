import streamlit as st
from utils.api_endpoints import get_users
from utils.sidebar import sidebar
from utils.authentication import loginWrapper

st.set_page_config(page_title="Home Page", layout="wide")


def main() -> None:
    sidebar()
    # Show user information

    st.write(
        "**Welcome to the Team Management System. Use the sidebar to Navigate courses.**"
    )


loginWrapper(main)
