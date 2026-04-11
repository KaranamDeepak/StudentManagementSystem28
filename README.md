# Student Management System

A Java Swing-based application for managing student records with marks tracking and CSV persistence.

## Features

- **Add Students**: Enter student details including name, registration number, and contact information.
- **View Students**: Display all students in a table with automatic updates.
- **Search Students**: Search by student ID (Reg No) or name.
- **Edit Marks**: Click on a student's name or use the "Edit Marks" button to open a detailed dialog for entering subject marks.
- **Delete Students**: Remove students with confirmation.
- **Persistence**: All data is stored in `students.csv` for persistence across sessions.
- **Grade Calculation**: Automatic calculation of total marks, average, and grade based on entered marks.

## Subjects

The system tracks marks for the following subjects:
- Math
- Science
- English
- History
- Art

## How to Run

### Prerequisites
- Java 8 or higher installed on your system.

### Steps
1. Clone or download the repository.
2. Navigate to the project directory: `D:\StudentManagementSystem`
3. Compile the Java files:
   ```
   javac src\Main.java src\controller\StudentController.java src\model\Student.java src\view\StudentManagementUI.java src\view\StudentDetailDialog.java
   ```
4. Run the application:
   ```
   java -cp src Main
   ```

## Project Structure

```
StudentManagementSystem/
├── src/
│   ├── Main.java                          # Application entry point
│   ├── controller/
│   │   └── StudentController.java         # Business logic and CSV persistence
│   ├── model/
│   │   └── Student.java                   # Student data model
│   └── view/
│       ├── StudentManagementUI.java       # Main Swing UI
│       └── StudentDetailDialog.java       # Student details and marks dialog
├── students.csv                           # Student data storage
└── README.md                              # This file
```

## Usage

1. **Adding a Student**:
   - Fill in the form on the left side (Name, Reg No, Email, Phone).
   - Click "Add Student".
   - The student will appear in the table automatically.

2. **Editing Marks**:
   - Select a student in the table.
   - Click "Edit Marks" or double-click the student's name.
   - Enter marks for each subject in the dialog.
   - Click "Save Marks" to update.

3. **Searching**:
   - Use the search fields above the table to filter by Reg No or Name.

4. **Deleting a Student**:
   - Select a student in the table.
   - Click "Delete Student".
   - Confirm the deletion.

## Data Persistence

Student data is automatically saved to `students.csv` in the project root. The file includes all student information and marks. You can view or edit this file manually if needed.

## Technologies Used

- Java Swing for GUI
- CSV for data persistence
- Standard Java libraries

## Contributing

Feel free to fork and contribute to this project.

## License

This project is open-source. Use at your own risk.
│   │   └── Student.java                   # Student data model
│   └── view/
│       ├── StudentManagementUI.java       # Main Swing UI
│       └── StudentDetailDialog.java       # Student details and marks dialog
├── students.csv                           # Student data storage
└── README.md                              # This file
```

## Usage

1. **Adding a Student**:
   - Fill in the form on the left side (Name, Reg No, Email, Phone).
   - Click "Add Student".
   - The student will appear in the table automatically.

2. **Editing Marks**:
   - Select a student in the table.
   - Click "Edit Marks" or double-click the student's name.
   - Enter marks for each subject in the dialog.
   - Click "Save Marks" to update.

3. **Searching**:
   - Use the search fields above the table to filter by Reg No or Name.

4. **Deleting a Student**:
   - Select a student in the table.
   - Click "Delete Student".
   - Confirm the deletion.

## Data Persistence

Student data is automatically saved to `students.csv` in the project root. The file includes all student information and marks. You can view or edit this file manually if needed.

## Technologies Used

- Java Swing for GUI
- CSV for data persistence
- Standard Java libraries

## Contributing

Feel free to fork and contribute to this project.

## License

This project is open-source. Use at your own risk.
=======
A Java project to manage student records (add, update, delete, view).

## Features
- Add students
- Update student info
- View student list
- Delete students

## How to Run
1. Clone the repository
2. Compile: `javac -d out src/**/*.java`
3. Run: `java -cp out Main` 
>>>>>>> 7290b793a5b1dc2e7bae002095f5f442e3da4a59
