# Student Management System

A desktop-based **Student Management System** built using **Java Swing, PostgreSQL, and Maven**. The application provides an interactive interface for managing student records, storing academic information, filtering data, exporting reports, and analyzing academic performance through graphical dashboards. It also includes a chatbot interface for querying student information using natural-language-style questions.

## Features

### 1. Student Data Management
- Add student details, including first name, last name, standard, and subject-wise marks.
- Display student records in a structured `JTable`.
- Insert and retrieve student records directly from PostgreSQL.
- Delete student records.
- Clear table data with confirmation dialogs.

### 2. Database Integration
- PostgreSQL connectivity using JDBC.
- Prepared statements for database operations.
- Separate database interfaces and implementation classes.
- Dedicated database operations for student records and analytics.
- Centralized database connection management.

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
- Draggable split-pane divider to resize application panels.
- Keyboard shortcut for dashboard refresh.

### 5. Student Search & Filtering
- Real-time student record filtering using `DocumentListener`.
- Search records dynamically without modifying the database.
- Integrated table sorting and filtering using `TableRowSorter`.
- Search across student information displayed in the table.

### 6. Student Data Export
- Export student table data as a PNG image.
- Include table headers and columns in the exported image.
- Save reports using a file chooser.
- Export the currently displayed table data.

### 7. Chatbot Integration
- Dedicated chatbot interface integrated into the desktop application.
- Floating chatbot launcher for opening and closing the chatbot panel.
- Separation of chatbot UI, controller, service, and data-access responsibilities.
- Intent recognition for processing student-related queries.
- Retrieve student count and top-performing students.
- Identify failed students.
- Retrieve toppers by standard.
- Calculate subject-wise averages.
- Search for individual student records.
- Generate dashboard summaries from database analytics.

### 8. Student Report Card Generator *(In Development)*
- JasperReports integration for report generation.
- Planned individual student report cards.
- Planned subject-wise marks, total marks, percentage, and result.
- Planned PDF export and printing functionality.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java (JDK 25) | Core application development |
| Java Swing | Desktop GUI development |
| PostgreSQL | Relational database management |
| JDBC | Database connectivity |
| Maven | Dependency and project management |
| JFreeChart | Graphical data visualization |
| JasperReports 7.0.8 | Report generation |
| FlatLaf | Swing UI look and feel |
| Eclipse IDE | Development environment |

## Project Structure

```text
StudentManagementSystem/
│
├── src/
│   ├── com/
│   │   └── msproject/
│   │       ├── chatbot/
│   │       │   ├── ChatbotLauncher.java
│   │       │   ├── ChatbotPanel.java
│   │       │   ├── ChatbotViewInterface.java
│   │       │   ├── ChatbotController.java
│   │       │   ├── ChatbotService.java
│   │       │   ├── IntentRecognizer.java
│   │       │   ├── ChatbotResponse.java
│   │       │   ├── ChatbotIntent.java
│   │       │   ├── ChatbotDataInterface.java
│   │       │   ├── ChatbotData.java
│   │       │   └── DashboardSummary.java
│   │       │
│   │       ├── customization/
│   │       │   ├── ThemeColors.java
│   │       │   ├── ThemeColorsInterface.java
│   │       │   └── ThemeManager.java
│   │       │
│   │       ├── report/
│   │       │   ├── ReportGenerator.java
│   │       │   ├── ReportService.java
│   │       │   └── ReportData.java
│   │       │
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
│   ├── reports/
│   │   └── StudentReport.jrxml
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

*Note: The structure illustrates the current and planned ideas. The report package and report-generation classes are planned until implemented.*

## Setup & Installation

### Prerequisites
- Java JDK 25
- PostgreSQL
- Apache Maven
- Eclipse IDE or another Java IDE
- Jaspersoft Studio

### Steps to Run

1. **Clone the repository:**

   ```bash
   git clone https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPOSITORY.git
   ```

2. Open the project in Eclipse.
3. Import it as an **Existing Maven Project**.
4. Configure PostgreSQL and create the required database and student table using `Database_Setup.txt`.
5. Configure database credentials using the connection settings expected by `DatabaseConnection.java`.
6. Allow Maven to download and resolve project dependencies.
7. Run `App.java` to launch the application.

## Database Configuration

Make sure PostgreSQL is running and the required database and table have been created.

Keep database credentials private.

## Report Generation

The project uses JasperReports 7.0.8 for the planned report-card generation functionality.

The report template is maintained under:

```text
src/reports/StudentReport.jrxml
```

The template will be populated with student information retrieved from the database and exported as a PDF once the report-generation implementation is completed.

## Author

**Sahil Salunke**

- GitHub: [INDIAN123456890](https://github.com/INDIAN123456890)

---

Developed using Java Swing and PostgreSQL to explore desktop application development, object-oriented programming, database integration, software architecture, interactive data management, chatbot integration, and academic performance analytics.
