# Online Quiz Game Web Application

A full-stack, responsive, and modern quiz game application with an interactive UI, built using **Spring Boot (Backend)** and Vanilla **HTML, CSS, JavaScript (Frontend)**.

---

## 🚀 Features

- **User Authentication**: Register and Login functionality. Ensure distinct roles (Admin/User).
- **Quiz Dashboard**: Distinct categories (General, Science, History, Technology).
- **Interactive Quiz Interface**: Clean UI with timer, progress tracking, and instant feedback.
- **Scoring & Leaderboard**: Stores and compares user scores across the system.
- **Admin Dashboard**: Full CRUD capabilities to manage quiz questions securely.
- **Modern UI**: Implements Glassmorphism, animations, gradients, and full responsiveness without heavy CSS frameworks.

---

## 🛠️ Tech Stack

**Backend**
- Spring Boot 3.2+
- Spring Web & Spring Data JPA
- Spring Security (BCrypt password encoding)
- SQLite (for zero-setup instant local testing)

**Frontend**
- HTML5
- CSS3 (Custom Variables, Flexbox, CSS Grid)
- Vanilla JavaScript (Fetch API, DOM manipulation)

---

## ⚙️ Prerequisites

1. **Java Development Kit (JDK 17)** installed.
2. **Maven 3.6+** installed.
3. Git (optional).

---

## 🏃‍♂️ How to Run the Application Locally

### Step 1: Clone or Set up the Directory
Ensure you have the `OnlineQuizApp` directory with the provided structure.

### Step 2: Build the Application
Open your terminal or command prompt, navigate to the `OnlineQuizApp` root directory (where `pom.xml` is located), and run:
```bash
mvn clean install
```
*(This command will download all necessary Spring Boot dependencies and build the application).*

### Step 3: Run the Spring Boot Server
Start the application using the Maven wrapper or command:
```bash
mvn spring-boot:run
```
*(The backend server will start on port `8080`. SQLite database file `quizapp.db` will be auto-generated in the root directory).*

### Step 4: Open the Frontend
The frontend files are integrated into the Spring Boot backend via the `src/main/resources/static` directory. 
Simply open your web browser and navigate to:
[http://localhost:8080/](http://localhost:8080/)

---

## 🎮 How to use the Application

1. **Register**: First, click "Register". You can check "Register as Admin" to gain admin privileges.
2. **Admin Panel**: If registered as an Admin, click "Go to Admin Dashboard" to add questions. Be sure to add some questions before taking the quiz. Include questions for different categories.
3. **Play**: Go to the Dashboard, pick a category, and test your knowledge.
4. **Leaderboard**: Once you complete a quiz, view your score against others in the Leaderboard.

---

## 🗄️ Database Configuration (Optional: Switching to MySQL)

Currently, the app uses **SQLite** for instant plug-and-play testing without installing a database server. 
If you wish to switch to MySQL:
1. Open `src/main/resources/application.properties`.
2. Comment out the SQLite properties.
3. Uncomment the MySQL properties.
4. Make sure your local MySQL server is running, and the database `quizapp` is created.
5. In `pom.xml`, uncomment the `mysql-connector-j` dependency.
