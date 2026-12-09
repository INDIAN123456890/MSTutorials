# Student Management System

A Java Swing-based desktop application for managing student records, storing academic information, and analysing student performance. Built with PostgreSQL, JDBC, and Maven, it features interactive dashboards, real-time search and filtering, a chatbot, and student report generation.

## Features

### 1. Student Data Management
- Add student details, including first name, last name, standard, and subject-wise marks.
- Display student records using `JTable`.
- Insert and retrieve records from PostgreSQL.
- Delete individual student records.
- Clear table data with confirmation dialogs.
- Track pending database deletions.

### 2. Database Integration
- PostgreSQL connectivity using JDBC.
- Prepared statements for database operations.
- Separate interfaces and implementation classes.
- Dedicated database operations for student records and analytics.
- Centralized database connection management.

### 3. Interactive Dashboard & Analytics
- Display total student count.
- Identify top-performing students.
- Calculate topper percentages and handle multiple toppers.
- Analyse subject-wise average marks.
- Visualize pass/fail student distribution.
- Generate graphical visualizations using JFreeChart.
- Refresh dashboard data dynamically.

### 4. Dynamic Display Controls
- Menu-based checkbox controls.
- Show or hide the student data insertion panel.
- Independently control tabular and graphical views.
- Resizable split-pane divider.
- Keyboard shortcut for dashboard refresh.

### 5. Student Search & Filtering
- Real-time filtering using `DocumentListener`.
- Search student records without modifying database data.
- Table sorting and filtering using `TableRowSorter`.
- Search across displayed student information.

### 6. Student Data Export
- Export student table data as PNG images.
- Include table headers and selected columns in exports.
- Export currently displayed table data, including filtered records.
- Save exported images using `JFileChooser`.

### 7. Chatbot Integration
- Dedicated chatbot interface integrated into the application.
- Floating chatbot launcher.
- Separate UI, controller, service, and data-access components.
- Intent recognition for student-related queries.
- Retrieve student count and top-performing students.
- Identify failed students.
- Retrieve toppers by standard.
- Calculate subject-wise averages.
- Search for individual student records.
- Generate dashboard summaries through database analytics.

### 8. Student Report Card Generator
- JasperReports 7.0.8 integration.
- Generate individual student report cards.
- Display student details and subject-wise marks.
- Calculate total marks and percentage.
- Determine grades and pass/fail results.
- Export report cards as PDF files.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java (JDK 25) | Core application development |
| Java Swing | Desktop GUI |
| PostgreSQL | Relational database |
| JDBC | Database connectivity |
| Maven | Dependency management |
| JFreeChart | Data visualization |
| JasperReports 7.0.8 | PDF report generation |
| FlatLaf | Swing look and feel |
| Apache Commons BeanUtils | Java bean property access |
| Eclipse IDE | Development environment |

## Project Structure

```text
MSTutorials/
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
│   │       │   ├── ReportData.java
│   │       │   ├── ReportGenerator.java
│   │       │   ├── ReportGeneratorInterface.java
│   │       │   └── ReportService.java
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

## Setup & Installation

### Prerequisites
- Java JDK 25
- PostgreSQL
- Apache Maven
- Eclipse IDE or another Java IDE
- Jaspersoft Studio 7.0.8

### Steps to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/INDIAN123456890/MSTutorials.git
   ```

2. Open the project in Eclipse.
3. Import it as an **Existing Maven Project**.
4. Configure PostgreSQL and create the database and student table using `Database_Setup.txt`.
5. Configure database credentials according to `DatabaseConnection.java`.
6. Allow Maven to download and resolve project dependencies.
7. Run `App.java` to launch the application.

## Database Configuration

The application uses PostgreSQL for storing student records.

- Make sure PostgreSQL is running.
- Create the required database and table using `Database_Setup.txt`.
- Configure the database credentials locally.
- Keep database credentials private and never commit `.env` or other files containing secrets.

## Report Generation

The application uses JasperReports 7.0.8 to generate individual student report cards.

The JRXML template is maintained at:

```text
src/reports/StudentReport.jrxml
```

The report module separates responsibilities into:
- `ReportData` – holds student information for reports.
- `ReportGeneratorInterface` – defines the report generation contract.
- `ReportGenerator` – compiles, fills, and exports reports.
- `ReportService` – converts application data into report data and coordinates generation.

## Author

**Sahil Salunke**

- GitHub: [INDIAN123456890](https://github.com/INDIAN123456890)

---

Developed using Java Swing and PostgreSQL to explore desktop application development, object-oriented programming, database integration, software architecture, interactive data management, chatbot integration, and academic performance analytics.
