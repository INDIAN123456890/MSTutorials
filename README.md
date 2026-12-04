# MSTutorials – Student Management System

A desktop-based **Student Management System** built using **Java Swing, PostgreSQL, and Maven**. The application provides an interactive interface for managing student records, storing academic information, filtering data, exporting student reports, and analyzing academic performance through graphical dashboards.

## Features

### 1. Student Data Management
- Add student details, including first name, last name, standard, and subject-wise marks.
- Display student records in a structured `JTable`.
- Insert and retrieve student records directly from PostgreSQL.
- Clear table data with confirmation dialogs.

### 2. Database Integration
- PostgreSQL connectivity using JDBC.
- Prepared statements for database operations.
- Separate database interfaces and implementation classes.
- Dedicated database operations for student records and analytics.

### 3. Interactive Dashboard & Analytics
- Dynamic dashboard displaying the total number of students.
- Identification of top-performing students.
- Topper percentage calculation and multiple-topper analysis.
- Subject-wise average marks analysis.
- Pass vs. Fail student distribution.
- Graphical data visualization using JFreeChart.
- Dashboard refresh functionality.

### 4. Dynamic Display Controls
- Menu bar with checkbox-based display controls.
- Show or hide the student data insertion panel.
- Independently control the visibility of tabular and graphical views.
- Draggable split-pane divider to resize the application panels.
- Keyboard shortcut for dashboard refresh.

### 5. Student Search & Filtering
- Real-time student record filtering using `DocumentListener`.
- Search records dynamically without modifying the database.
- Integrated table sorting and filtering using `TableRowSorter`.
- Search across student information displayed in the table.

### 6. Student Report Export
- Export student table data as a PNG image.
- Include table headers and columns in the exported report.
- Save reports using a file chooser.
- Generate shareable student performance reports.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java (JDK 25) | Core application development |
| Java Swing | Desktop GUI development |
| PostgreSQL | Relational database management |
| JDBC | Database connectivity |
| Maven | Dependency and project management |
| JFreeChart | Graphical data visualization |
| Eclipse IDE | Development environment |

## Project Structure

```text
MSTutorials/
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
│   │       ├── TableExporterInterface.java
│   │       ├── TableImageExporter.java
│   │       ├── RowFilterInterface.java
│   │       ├── ManageTableSorter.java
│   │       └── buttonClickListener.java
│   │
│   ├── images/
│   │   ├── java.png
│   │   └── submitButton.jpg
│   │
│   └── module-info.java
│
├── .settings/
├── .classpath
├── .project
├── .gitignore
├── Database_Setup.txt
├── pom.xml
└── README.md
```

*Note: The project structure above includes the recently added search and export classes. Adjust filenames if your actual source files differ.*

## Setup & Installation

### Prerequisites
- Java JDK 25
- PostgreSQL
- Apache Maven
- Eclipse IDE or another Java IDE

### Steps to Run

1. **Clone the repository:**

   ```bash
   git clone https://github.com/INDIAN123456890/MSTutorials.git
   ```

2. Open the project in Eclipse.
3. Import it as an **Existing Maven Project**.
4. Configure PostgreSQL and create the required database and student table using `Database_Setup.txt`.
5. Configure your database credentials using the connection settings expected by `DatabaseConnection.java`.
6. Allow Maven to download and resolve the project dependencies.
7. Run `App.java` to launch the application.

## Database Configuration

Make sure PostgreSQL is running and the required database and table have been created.

Keep database credentials private. Do not commit passwords, `.env` files, or other sensitive configuration details to GitHub.

## Author

**Sahil Salunke**

- GitHub: [INDIAN123456890](https://github.com/INDIAN123456890)

---

Developed using Java Swing and PostgreSQL to explore desktop application development, object-oriented programming, database integration, interactive data management, and academic performance analytics.
