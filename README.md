# Todo App

A simple ToDo web application built with **Spring Boot (backend)** and **JavaScript + HTML/CSS (frontend)**.

## Features
- Add, update, and delete tasks
- Mark tasks as completed using checkboxes
- Filter tasks: All / Completed / Pending
- Delete all tasks
- Persistent data with database (H2/MySQL)
- Frontend communicates with backend using REST API

## Tech Stack
- **Backend:** Java 21, Spring Boot, JPA/Hibernate
- **Frontend:** HTML, CSS, JavaScript, Bootstrap
- **Database:** MySQL (configurable)

## How to Run
1. Clone the repo:
   ```bash
   git clone https://github.com/YourUsername/todoapp.git

2. Run the backend:
    cd todoapp-backend
    ./mvnw spring-boot:run
    The backend will start at http://localhost:8080/api/todos

3. Open frontend:
    Open todoapp-frontend/index.html in your browser
    Start adding tasks, mark completed, filter, and delete

Author
Bala Murali Krishna
