FROM python:3.10-slim
WORKDIR /workspace
COPY requirements.txt /workspace/
RUN pip install -r requirements.txt
EXPOSE 8501
COPY . .
ENTRYPOINT ["streamlit", "run", "homepage.py"]