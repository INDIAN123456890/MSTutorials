# MSTutorials – Student Management System

A desktop-based Student Management System developed using **Java Swing**, **PostgreSQL**, and **Maven**. The application provides an interactive graphical interface for managing student records, storing academic information, and analyzing student performance through graphical dashboards.

## Features

### 1. Student Data Management
- Add student details, including name, standard, and subject-wise marks.
- Display student records in a structured JTable.
- Save student records directly to a PostgreSQL database.
- Retrieve and display previously stored records.
- Clear table data with confirmation dialogs.

### 2. Database Integration
- PostgreSQL database connectivity using JDBC.
- Prepared statements for database operations.
- Separate database interfaces and implementation classes.
- Dedicated database operations for inserting and retrieving student records.

### 3. Interactive Dashboard & Analytics
- Dynamic dashboard displaying the total number of students.
- Identification of top-performing students.
- Topper percentage calculation and multiple-topper analysis.
- Subject-wise average marks analysis.
- Pass vs. Fail student distribution.
- Graphical data visualization using JFreeChart.

### 4. Dynamic Display Controls
- Menu bar with checkbox-based display controls.
- Show or hide the student data insertion panel.
- Independently control the visibility of tabular and graphical views.
- Dashboard refresh functionality with a keyboard shortcut.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Java Swing | Desktop GUI development |
| PostgreSQL | Relational database management |
| JDBC | Database connectivity |
| Maven | Dependency and project management |
| JFreeChart | Graphical data visualization |
| Eclipse IDE | Development environment |

## 📁 Project Structure

```text
MSTutorials/
│
├── .settings/                          # Eclipse project settings
│
├── src/
│   ├── com/
│   │   └── msproject/
│   │       ├── App.java
│   │       ├── MainFrame.java
│   │       ├── LeftPanel.java
│   │       ├── RightPanel.java
│   │       ├── DashboardPanel.java
│   │       ├── MenuBar.java
│   │       ├── DisplayControls.java
│   │       ├── Database.java
│   │       ├── DatabaseConnection.java
│   │       ├── DatabaseInterface.java
│   │       ├── DatabaseAnalytics.java
│   │       ├── DatabaseAnalyticsInterface.java
│   │       ├── TableData.java
│   │       ├── RefreshDashboard.java
│   │       └── buttonClickListener.java
│   │
│   ├── images/
│   │   ├── java.png
│   │   └── submitButton.jpg
│   │
│   └── module-info.java
│
├── .classpath
├── .gitignore
├── .project
├── Database_Setup.txt
├── pom.xml
└── README.md
```

## ⚙️ Setup & Installation

### Prerequisites
- Java JDK 25
- PostgreSQL
- Maven
- Eclipse IDE or another Java IDE

### Steps to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/INDIAN123456890/MSTutorials.git
   ```

2. Open the project in Eclipse.

3. Import it as an existing Maven project.

4. Configure PostgreSQL and create the required database and student table.

5. Update the database connection settings in `DatabaseConnection.java`.

6. Allow Maven to resolve the project dependencies.

7. Run `App.java` to launch the application.

## 👨‍💻 Author

**Sahil Salunke**

GitHub: [INDIAN123456890](https://github.com/INDIAN123456890)

---

Developed as a Java Swing desktop application to explore GUI development, database integration, object-oriented programming, and data visualization.
