from typing import Callable
import streamlit as st

from utils.api_endpoints import register, get_logged_in_user
from utils.firebase_auth_utils import (
    sign_in,
    create_account,
    reset_password,
)


def login() -> None:
    """Authenticate the user"""
    col1, col2, col3 = st.columns([1, 2, 1])

    # Authentication form layout
    do_you_have_an_account = col2.selectbox(
        label="Do you have an account?", options=("Yes", "No", "I forgot my password")
    )
    auth_form = col2.form(key="Authentication form", clear_on_submit=False)
    email = auth_form.text_input(label="Email")
    password = (
        auth_form.text_input(label="Password", type="password")
        if do_you_have_an_account in {"Yes", "No"}
        else auth_form.empty()
    )
    if do_you_have_an_account == "No":
        first_name = auth_form.text_input(label="First Name")
        given_name = auth_form.text_input(label="Given Name")
        school_id = auth_form.text_input(label="School ID")
        role = auth_form.selectbox(
            label="Select Your Role", options=["Instructor", "Student"]
        )
    auth_notification = col2.empty()

    # Sign In
    if do_you_have_an_account == "Yes" and auth_form.form_submit_button(
        label="Sign In", use_container_width=True, type="primary"
    ):
        with auth_notification, st.spinner("Signing in"):
            sign_in(email, password)

    # Create Account
    elif do_you_have_an_account == "No" and auth_form.form_submit_button(
        label="Create Account", use_container_width=True, type="primary"
    ):
        if len(password) >= 10:
            with auth_notification, st.spinner("Creating account"):
                token = create_account(email, password)
                if token:
                    successful_registration = register(
                        role, first_name, given_name, school_id, token
                    )

                    if not successful_registration:
                        raise RuntimeError("Registration Failed")
        else:
            st.error("Password too short.")

    # Password Reset
    elif (
        do_you_have_an_account == "I forgot my password"
        and auth_form.form_submit_button(
            label="Send Password Reset Email", use_container_width=True, type="primary"
        )
    ):
        with auth_notification, st.spinner("Sending password reset link"):
            reset_password(email)

    # Authentication success and warning messages
    if "auth_success" in st.session_state:
        auth_notification.success(st.session_state.auth_success)
        del st.session_state.auth_success
    elif "auth_warning" in st.session_state:
        auth_notification.warning(st.session_state.auth_warning)
        del st.session_state.auth_warning


def loginWrapper(pageFunc: Callable) -> None:
    """Wrapper that only allows a page to be shown if the user is logged in.

    Args:
        pageFunc (Callable): The page to be wrapped with sign in logic.
    """
    if "user_info" not in st.session_state:
        st.session_state.signed_in = False
        login()

    # Signed in checks whether we have got the info from the current user

    if st.session_state.signed_in == False and "user_info" in st.session_state:
        st.session_state.signed_in = True

        firestore_user_info = get_logged_in_user(st.session_state.user_info["idToken"])

        st.session_state.user_info.update(
            firestore_user_info
        )  # add firestore data to user info

    if "user_info" in st.session_state and st.session_state.get("signed_in", False):
        pageFunc()
