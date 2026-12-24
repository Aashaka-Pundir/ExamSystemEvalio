# ExamSystemEvalio
# 🚀 Evalio – Crash Recovery Exam System

\<p align="center">   \<b>An Exam Management System Designed to Protect Student Progress Against Unexpected Interruptions.\</b> \</p>

\<p align="center">   \<img src="[https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge\&logo=java)" />   \<img src="[https://img.shields.io/badge/Project-Academic%20PBL-blue?style=for-the-badge](https://img.shields.io/badge/Project-Academic%20PBL-blue?style=for-the-badge)" />   \<img src="[https://img.shields.io/badge/Status-In%20Development-yellow?style=for-the-badge](https://img.shields.io/badge/Status-In%20Development-yellow?style=for-the-badge)" /> \</p>

---

## 📌 Table of Contents

- [About the Project](#-about-the-project)
- [Problem Statement](#-problem-statement)
- [Key Features](#-key-features)
- [How It Works](#-how-it-works)
- [System Architecture](#-system-architecture)
- [Technology Stack](#-technology-stack)
- [Project Structure](#-project-structure)
- [Getting Started](#-getting-started)
- [Future Enhancements](#-future-enhancements)
- [Learning Outcomes](#-learning-outcomes)
- [Contributors](#-contributors)

---

## 💡 About the Project

**Evalio** is a Java-based examination system designed to minimize the loss of student work caused by unexpected system crashes, application failures, or interruptions.

Unlike conventional examination systems where an unexpected interruption can result in lost progress, Evalio uses automatic session saving and backup mechanisms to preserve important examination data.

The system maintains information such as:

- Student responses.
- Current question position.
- Remaining examination time.
- User session details.

Its recovery mechanism allows saved examination progress to be retrieved after an interruption.

## 🎯 Problem Statement

During online examinations, unexpected crashes, power failures, or application interruptions can cause students to lose their answers and examination progress.

Evalio addresses this problem through periodic automatic saving, backup copies, and session recovery mechanisms, helping maintain examination continuity and reduce data loss.

## ✨ Key Features

| Feature                | Description                                                         |
| ---------------------- | ------------------------------------------------------------------- |
| 🔐 User Authentication | Registration and login for teachers and students.                   |
| 📝 Question Management | Supports objective and descriptive questions.                       |
| 💾 Automatic Saving    | Saves examination progress periodically in the background.          |
| 🔄 Crash Recovery      | Retrieves previously saved examination sessions.                    |
| 🛡️ Backup Management  | Maintains a primary backup and an additional backup copy.           |
| ⏱️ Timer Management    | Preserves the remaining examination time.                           |
| 📂 File-Based Storage  | Stores questions, user information, sessions, and backups in files. |
| 🧵 Multithreading      | Uses a background thread for automatic saving.                      |

## ⚙️ How It Works

Evalio follows a simple examination and recovery workflow.

1. A student logs into the examination system.
2. The examination session begins.
3. The student answers questions.
4. A background scheduler periodically saves session progress.
5. Backup files are updated automatically.
6. If an unexpected interruption occurs, saved progress can be retrieved.
7. The student can continue from the previously saved state.

### 🔁 Examination Workflow

```mermaid
flowchart TD
    A([Start]) --> B[User Login]
    B --> C{Valid Credentials?}
    C -- No --> B
    C -- Yes --> D[Start Examination]
    D --> E[Answer Questions]
    E --> F[Background Auto Save]
    F --> G[Update Session and Backup Files]
    G --> H{Interruption?}
    H -- No --> E
    H -- Yes --> I[Load Saved Session]
    I --> J[Restore Previous Progress]
    J --> E
    E --> K[Complete Examination]
    K --> L([End])
```

### 💾 Automatic Backup Mechanism

The project uses a background `AutoSaveScheduler` that periodically saves session information.

```mermaid
flowchart TD
    A[Examination Session] --> B[AutoSaveScheduler]
    B --> C[SessionDAO]
    B --> D[BackupService]
    D --> E[BackupDAO]
    D --> F[FileBackupManager]
    C --> G[session.txt]
    E --> H[backup.txt]
    F --> I[backup_copy.txt]
```

## 🏗️ System Architecture

The project is organized into different functional modules:

| Module              | Responsibility                           |
| ------------------- | ---------------------------------------- |
| Authentication      | User registration and login              |
| Question Management | Loading and storing exam questions       |
| Session Management  | Maintaining student examination progress |
| Backup Management   | Creating and retrieving backup data      |
| Auto-Save Scheduler | Periodic background saving               |

## 🛠️ Technology Stack

| Technology                  | Purpose                                    |
| --------------------------- | ------------------------------------------ |
| Java                        | Core programming language                  |
| Java Multithreading         | Background auto-save operations            |
| File Handling               | Persistent storage of sessions and backups |
| Object-Oriented Programming | Modular code organization                  |
| Collections Framework       | Managing questions and student answers     |

## 📁 Project Structure

```text
ExamSystemEvalio/
│
├── AuthService.java
├── UserDAO.java
├── SessionDAO.java
│
├── AutoSaveScheduler.java
├── BackupDAO.java
├── BackupService.java
├── FileBackupManager.java
│
├── Question.java
├── ObjectiveQuestion.java
├── DescriptiveQuestion.java
├── QuestionStorage.java
│
├── TestInit.java
│
└── README.md
```

*Note: The structure above reflects the currently visible repository files. Some Java classes belong to packages such as `auth`, `backup`, and `question`.*

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK)
- Git
- Visual Studio Code or IntelliJ IDEA

### Clone the Repository

```bash
git clone https://github.com/Aashaka-Pundir/ExamSystemEvalio.git
```

### Navigate to the Project

```bash
cd ExamSystemEvalio
```

### Open the Project

Open the cloned folder in your preferred Java IDE.

Review the application entry point and required dependencies before running the complete application.

## 🔮 Future Enhancements

- Integration with a centralized database.
- Graphical user interface for a better examination experience.
- Secure password hashing and improved authentication.
- Real-time examination monitoring.
- Detailed result generation and analytics.
- Improved recovery and synchronization mechanisms.
- Support for multiple concurrent examination sessions.

## 📚 Learning Outcomes

Working on Evalio provides practical experience with:

- Java Object-Oriented Programming.
- Multithreading and synchronization.
- File handling and data persistence.
- Exception handling.
- Data backup and recovery concepts.
- Modular software development.
- Real-world problem-solving.

## 👩‍💻 Contributors

**Project:** Evalio – Crash Recovery Exam System

**Repository Owner:** [Aashaka Pundir](https://github.com/Aashaka-Pundir)

---

\<p align="center">
&#x20; ⭐ If you find this project interesting, consider giving it a star!
\</p>

\<p align="center">
&#x20; \<b>Built with Java | Designed for Reliable Examinations 💙\</b>
\</p>
