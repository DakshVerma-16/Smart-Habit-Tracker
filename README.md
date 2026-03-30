# 🚀 Smart Habit Tracker (Java CLI Project)

## 📌 Overview

Smart Habit Tracker is a Java-based Command Line Interface (CLI) application designed to help users manage daily tasks, track productivity, and maintain consistency through streak tracking.

This project was developed as part of the *Programming in Java* course under the Bring Your Own Project (BYOP) initiative.

---

## 🎯 Problem Statement

Many students(including myself) struggle's with:

* Maintaining consistency in daily habits
* Tracking productivity effectively
* Managing multiple tasks across different areas (study, fitness, content creation, etc.)

This project provides a simple yet effective solution to track tasks, analyze performance, and build discipline.

---

## ✨ Features

### ✅ Task Management

* Add tasks with categories (Study, Gym, etc.)
* View all tasks with status
* Mark tasks as completed

### 💾 Data Persistence

* Tasks are saved using file handling
* Data remains even after restarting the program

### 📊 Analytics

* Total tasks
* Completed tasks
* Pending tasks
* Productivity percentage

### 🔥 Streak System

* Tracks consecutive days of completed tasks
* Encourages consistency and habit building

### 🧠 Clean Architecture

* Modular design using multiple classes:

  * Task
  * TaskManager
  * FileManager
  * Analytics

---

## 🏗️ Project Structure

```
HabitTracker/
│── Main.java
│── Task.java
│── TaskManager.java
│── FileManager.java
│── Analytics.java
│── tasks.txt
│── README.md
```

---

## ⚙️ Technologies Used

* Java (Core)
* OOP Concepts (Classes, Objects, Encapsulation)
* File Handling (BufferedReader, BufferedWriter)
* Collections (ArrayList, HashSet)
* Date API (LocalDate)

---

## ▶️ How to Run

### 1. Compile the project

```
javac *.java
```

### 2. Run the program

```
java Main
```

---

## 📷 Sample Output

```
==== Smart Habit Tracker ====
1. Add Task
2. View Tasks
3. Mark Task Complete
4. View Analytics
5. Exit
```

```
Your Tasks:
1. Maths | Study | 2026-03-30 | [X]
2. Gym | Fitness | 2026-03-30 | [Done]
3. DSA | Study | 2026-03-30 | [Done]
4. Laundry | Others | 2026-03-30 | [Done]
```

```
===== Analytics =====
Total Tasks: 4
Completed: 3
Pending: 1
Productivity: 75.00%
Current Streak: 1 day(s)
Good job, Keep Going!
```

---

## 🚧 Challenges Faced

* Handling file persistence correctly
* Debugging data inconsistency issues
* Managing date-based streak logic
* Ensuring clean and modular code structure

---

## 📚 What I Learned

* Practical use of Java OOP concepts
* File handling and data storage
* Debugging real-world issues
* Designing modular and scalable applications

---

## 🔮 Future Improvements

* GUI version (JavaFX / Swing)
* Mobile app version
* Database integration (MySQL)
* Notifications & reminders

---

## 👨‍💻 Author

Daksh Verma,
24BAI10814,
B.Tech AIML, VIT Bhopal University

---

## ⭐ Acknowledgment

This project was developed as part of academic coursework and enhanced with additional features to improve real-world applicability.

---

## 💡 Note

This is a CLI-based project focused on logic, structure, and problem-solving rather than UI design.
