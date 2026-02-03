# School Clearance System Flowcharts

This document outlines the system workflow for the three main user roles: Admin, Signatory, and Student.

---

## 1. Admin System Flow

1. **Start**
2. **Login Process**
   - **Input**: Admin Username & Password
   - **System**: Validate credentials via Database
   - **Decision**: Is user authenticated?
     - **No**: Display error message -> Back to Login
     - **Yes**: Proceed to Admin Dashboard
3. **Admin Dashboard (Access Management Modules)**
   - **A. Student Management**
     - **Action**: View Student List (Read from Database)
     - **Action**: Add/Edit/Delete Student
     - **Decision**: Is data valid?
       - **No**: Show validation error
       - **Yes**: Create/Update/Delete record in Database
     - **Action**: Assign Student to Section -> Update Student record in Database
     - **Action**: View Admin Student Profile -> Read detailed clearance status from Database
   - **B. Section Management**
     - **Action**: View Section List
     - **Action**: Add/Edit/Delete Section -> Update Database
   - **C. Signatory Management**
     - **Action**: View Signatory List
     - **Action**: Add/Edit/Delete Signatory -> Update Database
     - **Action**: Assign Subjects/Accounts to Signatory -> Update Assignments table in Database
   - **D. Curriculum Management**
     - **Action**: Select Grade Level
     - **Action**: Add/Remove/Reorder Subjects -> Update Curriculum/Requirements table in Database
   - **E. Account Management**
     - **Action**: View/Manage Administrative Clearance Accounts (Library, Clinic, etc.)
   - **F. Reports**
     - **Action**: Request Clearance Report -> Read Database (Fully cleared students)
     - **Output**: Display list of cleared students
   - **G. System Settings**
     - **Action**: Change Password -> Update User table in Database
     - **Action**: Update Active Term (Year/Quarter/Semester) -> Update App Settings table
4. **Sign Out**
   - **Action**: Logout -> Clear local session & notify server -> End

---

## 2. Signatory System Flow

1. **Start**
2. **Login Process**
   - **Input**: Signatory Username & Password
   - **System**: Validate credentials via Database
   - **Decision**: Is user authenticated?
     - **No**: Display error message -> Back to Login
     - **Yes**: Proceed to Signatory Dashboard
3. **Signatory Dashboard (Duty Overview)**
   - **Action**: View Assigned Subjects/Accounts -> Read from Database
   - **Action**: Select a specific Subject or Account to manage
4. **Section & Student Selection**
   - **Action**: View Assigned Sections for the selected Subject/Account -> Read from Database
   - **Action**: Select a Section
   - **Action**: View Student List for the section with current clearance status -> Read from Database
5. **Clearance Processing**
   - **Decision**: Has the student met the requirement?
     - **Yes**: Mark as "Cleared"
     - **No**: Mark as "Unclear" (or leave as Pending)
   - **Action**: Submit Status Update (Individual or Bulk selection) -> Update Database
   - **System**: Confirm update -> Display updated status in the list
6. **Reports**
   - **Action**: View Reports -> Read Database (List students cleared by this signatory)
7. **Account Management**
   - **Action**: Change Password -> Update User table in Database
8. **Sign Out**
   - **Action**: Logout -> Clear local session & notify server -> End

---

## 3. Student System Flow

1. **Start**
2. **Login Process**
   - **Input**: Student ID & Password
   - **System**: Validate credentials via Database
   - **Decision**: Is user authenticated?
     - **No**: Display error message -> Back to Login
     - **Yes**: Proceed to Student Detail Screen
3. **View Clearance Status**
   - **System**: Fetch Student Profile & Clearance Status -> Read from Database
   - **Output**: Display personal details (Name, ID, Grade, Section) and overall Progress Bar
   - **Output**: Display categorized list (Academic Subjects vs. Admin Requirements) with status (Cleared/Pending) and Signatory names
4. **Refresh Status**
   - **Action**: Pull-to-refresh
   - **System**: Re-fetch status from Database
   - **Output**: Update UI with latest clearance data from signatories
5. **Decision**: Are all requirements cleared?
   - **No**: View "Pending" items to identify remaining obligations
   - **Yes**: Display "Fully Cleared" congratulatory card and Verified icon
6. **Account Management**
   - **Action**: Change Password -> Update User table in Database
7. **Sign Out**
   - **Action**: Logout -> Clear local session & notify server -> End
