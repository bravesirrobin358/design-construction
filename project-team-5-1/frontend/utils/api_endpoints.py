import datetime
import requests


# Replace with your actual token
BASE_URL = "http://backend:8080"


# Function to create headers with the token
def get_headers(token: str):
    return {"Authorization": f"Bearer {token}", "Content-Type": "application/json"}


def raise_for_status(response):
    if response.status_code != 200:
        raise Exception(
            f"Request failed with status code {response.status_code}: {response.text}"
        )


def remove_team_member(team_id: str, student_id: str, token: str) -> bool:
    url = f"{BASE_URL}/removeTeamMember"
    params = {"teamId": team_id, "studentId": student_id}
    response = requests.put(url, headers=get_headers(token), params=params)
    raise_for_status(response)
    return True


def quit_team(team_id: str, token: str) -> bool:
    url = f"{BASE_URL}/quitTeam"
    params = {"teamId": team_id}
    response = requests.put(url, headers=get_headers(token), params=params)
    raise_for_status(response)
    return True


def modify_team_parameters(new_params: dict, token: str) -> bool:
    url = f"{BASE_URL}/modifyTeamParameters"
    response = requests.put(url, headers=get_headers(token), json=new_params)
    raise_for_status(response)
    return True


def join_team(team_id: str, token: str) -> bool:
    url = f"{BASE_URL}/joinTeam"
    params = {"teamId": team_id}
    response = requests.put(url, headers=get_headers(token), params=params)
    raise_for_status(response)
    return True


def change_liaison(team_id: str, student_id: str, token: str) -> bool:
    url = f"{BASE_URL}/changeLiaison"
    params = {"teamId": team_id, "studentId": student_id}
    response = requests.put(url, headers=get_headers(token), params=params)
    raise_for_status(response)
    return True


def add_team_member(team_id: str, user_id: str, token: str) -> bool:
    url = f"{BASE_URL}/addTeamMember"
    params = {"teamId": team_id, "userId": user_id}
    print(params)
    response = requests.put(url, headers=get_headers(token), params=params)
    raise_for_status(response)
    return True


def accept_student(team_id: str, student_id: str, token: str) -> bool:
    url = f"{BASE_URL}/acceptStudent"
    params = {"teamId": team_id, "studentId": student_id}
    response = requests.put(url, headers=get_headers(token), params=params)
    raise_for_status(response)
    return True


def update_team_parameters(new_params: dict, token: str) -> bool:
    print(new_params)
    url = f"{BASE_URL}/updateTeamParameters"
    response = requests.post(url, headers=get_headers(token), json=new_params)
    raise_for_status(response)
    return True


def register(
    role: str, first_name: str, given_name: str, school_id: str, token: str
) -> bool:
    url = f"{BASE_URL}/register"
    data = {
        "firstName": first_name,
        "givenName": given_name,
        "schoolId": school_id,
        "role": role,
    }
    response = requests.post(url, headers=get_headers(token), json=data)
    raise_for_status(response)
    return True


def create_team(team_name: str, course_code: str, token: str) -> bool:
    url = f"{BASE_URL}/createTeam"
    params = {"teamName": team_name, "courseCode": course_code}
    response = requests.post(url, headers=get_headers(token), params=params)
    raise_for_status(response)
    return True


def create_team_parameters(
    min_team_size: int, max_team_size: int, deadline: datetime, token: str
) -> bool:
    url = f"{BASE_URL}/createTeamParameters"
    params = {
        "minTeamSize": min_team_size,
        "maxTeamSize": max_team_size,
        "deadline": deadline.isoformat(),
    }
    response = requests.post(url, headers=get_headers(token), params=params)
    raise_for_status(response)
    return True


def get_users(user_ids: list[str], token: str) -> list[dict]:
    url = f"{BASE_URL}/users"
    params = {"userIds": user_ids}
    response = requests.get(url, headers=get_headers(token), params=params)
    raise_for_status(response)
    return response.json()


def get_teams_for_course(course_code: str, token: str) -> list[dict]:
    url = f"{BASE_URL}/teams"
    params = {"courseCode": course_code}
    response = requests.get(url, headers=get_headers(token), params=params)
    raise_for_status(response)
    return response.json()


def get_team_parameters(team_id: str, token: str) -> dict:
    url = f"{BASE_URL}/teamParameters"
    params = {"id": team_id}
    response = requests.get(url, headers=get_headers(token), params=params)
    raise_for_status(response)
    return response.json()


def get_logged_in_user(token: str) -> dict:
    url = f"{BASE_URL}/getLoggedInUser"
    response = requests.get(url, headers=get_headers(token))
    raise_for_status(response)
    return response.json()


def get_all_students(token: str) -> list[dict]:
    url = f"{BASE_URL}/getStudents"
    response = requests.get(url, headers=get_headers(token))
    raise_for_status(response)
    return response.json()

if __name__ == "__main__":
    print("Stall for debug.")
