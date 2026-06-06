import streamlit as st
import datetime


def map_ids_to_names(id_or_ids):
    # Handle single ID or list of IDs
    if isinstance(id_or_ids, list):
        return [
            st.session_state.id_to_name_mapping.get(_id, "unknown user")
            for _id in id_or_ids
        ]
    else:
        return st.session_state.id_to_name_mapping.get(id_or_ids, "unknown user")


def format_dates(date_str: str) -> str:
    # Parse the datetime string into a datetime object
    dt_object = datetime.datetime.fromisoformat(date_str.split("T")[0])

    # Format the datetime object to only the date part
    return dt_object.strftime("%Y-%m-%d")

