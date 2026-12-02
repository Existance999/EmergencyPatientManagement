# 🚑 Emergency Patient Management System

A Java-based **Emergency Patient Management System** that uses a Priority Queue to manage patients according to the severity of their medical emergencies. Patients with higher emergency levels are given priority and treated before those with less critical conditions.

## 📌 Project Overview

In emergency departments, patients must be treated based on the severity of their medical conditions rather than simply following the order in which they arrive.

This project demonstrates how a **Priority Queue** can be used to efficiently manage emergency patients and ensure that high-priority cases receive attention first.

## ✨ Features

- **Add Patient:** Register a new patient with their ID, name, age, and emergency level.
- **Priority-Based Treatment:** Treat patients according to emergency severity.
- **Display Waiting Patients:** View all patients currently waiting for treatment.
- **Automatic Patient ID:** Assign a unique ID to every newly registered patient.
- **Menu-Driven Interface:** Simple console-based interaction.

## 🛠️ Technologies Used

- Java
- Java Collections Framework
- PriorityQueue
- Comparable Interface
- Scanner Class

## ⚙️ Data Structures and Concepts

### 1. Priority Queue

The Java `PriorityQueue` is used to store and manage patients based on their emergency priority.

### 2. Comparable Interface

The `Patient` class implements `Comparable<Patient>` to define the ordering of patients.

### 3. Priority Assignment

Each emergency level is assigned a numerical priority:

| Emergency Level | Priority | Treatment Order |
| --------------- | -------: | --------------- |
| High            |        3 | 1st             |
| Medium          |        2 | 2nd             |
| Low             |        1 | 3rd             |
| Unknown         |        0 | Last            |

The `compareTo()` method ensures that patients with higher numerical priority are treated first.

## 🚀 How to Run

**Prerequisites:**

- Java JDK installed
- Any Java IDE or terminal

**Steps:**

1. Clone the repository:

   ```bash
   git clone https://github.com/your-username/Emergency-Patient-Management.git
   ```

2. Navigate to the project directory:

   ```bash
   cd Emergency-Patient-Management
   ```

3. Compile the Java program:

   ```bash
   javac EmergencyPatientManagement.java
   ```

4. Run the program:

   ```bash
   java EmergencyPatientManagement
   ```

## 💻 Sample Output

```text
=== Emergency Patient Management ===
1. Add new emergency patient
2. Treat next patient
3. Display waiting patients
4. Exit

Enter your choice: 1

Enter patient name: Rahul
Enter patient age: 45
Enter emergency level (High/Medium/Low): High

Patient added with ID 1

Enter your choice: 1

Enter patient name: Amit
Enter patient age: 30
Enter emergency level (High/Medium/Low): Low

Patient added with ID 2

Enter your choice: 2

Treating patient:
ID: 1, Name: Rahul, Age: 45, Emergency Level: High
```

## 📂 Project Structure

```text
Emergency-Patient-Management/
│
├── EmergencyPatientManagement.java
└── README.md
```

## 🎯 Learning Outcomes

- Understanding the implementation of Priority Queues in Java.
- Applying the Comparable interface for custom object sorting.
- Understanding priority-based scheduling.
- Using Java Collections Framework.
- Developing menu-driven Java applications.

## 🔮 Future Improvements

- Implement FIFO ordering for patients with the same emergency priority.
- Add patient record search functionality.
- Store patient records permanently using a database.
- Introduce a graphical user interface.
- Add patient treatment history.

## 👨‍💻 Author

**Sneha Nankani**

Computer Engineering Student

---

*This project was developed for learning and demonstrating the application of Priority Queue data structures in Java.*
