
---

## 🛠️ Technologies Used

| Technology | Purpose |
|----------|--------|
| Java | Core Logic |
| Swing | GUI Development |
| MySQL | Database |
| JDBC | Database Connectivity |
| HTTP API | AI Integration |

---

## ⚙️ How to Run

### 🔹 Step 1: Compile
javac -cp ".;mysql-connector-j-8.x.x.jar" -d . src/*.java

### 🔹 Step 2: Run CLI
java -cp ".;mysql-connector-j-8.x.x.jar" Main


### 🔹 Step 3: Run GUI

java -cp ".;mysql-connector-j-8.x.x.jar" ModernGUI


### 🔹 Step 4: Run as App (.jar)

java -jar App.jar


---

## 🗄️ Database Setup


CREATE DATABASE planner;
USE planner;

CREATE TABLE tasks (
name VARCHAR(100),
deadline VARCHAR(50),
priority VARCHAR(20),
category VARCHAR(50),
completed BOOLEAN
);


---



---

## 📈 Future Scope

- Mobile application (Android/iOS)
- Voice recognition integration
- Cloud-based synchronization
- Personalized AI recommendations

---

## 👩‍💻 Author

**Samriddhi Joshi**

---
