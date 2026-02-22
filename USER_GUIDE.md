# School Clearance System - Comprehensive User's Guide

Welcome to the School Clearance System. This guide provides detailed instructions on how to use every feature of the application, categorized by user roles: **Student**, **Signatory (Faculty/Staff)**, and **Administrator**.

---

## Table of Contents
1. [General Features](#1-general-features)
    - [Login System](#login-system)
    - [Change Password](#change-password)
    - [Sign Out](#sign-out)
2. [Student Guide](#2-student-guide)
    - [Clearance Dashboard](#clearance-dashboard)
    - [Status Monitoring](#status-monitoring)
3. [Signatory Guide](#3-signatory-guide)
    - [Workplace Dashboard](#workplace-dashboard)
    - [Managing Student Clearance](#managing-student-clearance)
    - [Batch Clearance](#batch-clearance)
4. [Admin Guide](#4-admin-guide)
    - [Academic Settings](#academic-settings)
    - [Student Management](#student-management)
    - [Section Management](#section-management)
    - [Signatory Management](#signatory-management)
    - [Curriculum & Subjects](#curriculum--subjects)
    - [Administrative Accounts](#administrative-accounts)
    - [Reports](#reports)

---

## 1. General Features

### Login System
Every user must authenticate to access the system.
- **How to use:** Enter your ID (LRN for students, Username for staff) and your password.
- **Screen to attach:** `LoginScreen.kt`

### Change Password
Users can update their security credentials.
- **How to use:** Open the navigation drawer (menu icon) and select **Change Password**. Enter your current password and the new password.
- **Screen to attach:** `ChangePasswordDialog` (found in `StudentDetailScreen.kt` or `SignatoryDashboard.kt`)

### Sign Out
Securely end your session.
- **How to use:** Open the navigation drawer and tap **Logout**.
- **Screen to attach:** Navigation Drawer in any dashboard.

---

## 2. Student Guide

### Clearance Dashboard
The main screen for students to see their overall progress.
- **Features:**
    - View personal profile (Grade, Section, LRN).
    - Progress bar showing the percentage of requirements cleared.
    - Summary of academic and administrative status.
- **Screen to attach:** `StudentDetailScreen.kt` (Top profile card and progress bar)

### Status Monitoring
Detailed view of each requirement.
- **Features:**
    - **Academic Subjects:** List of all subjects for the current term and their clearance status.
    - **Administrative Requirements:** List of office clearances (Library, Clinic, etc.).
    - **Status Indicators:** "Cleared" (Green with checkmark) or "Pending" (Gray/Red). Shows which signatory cleared the requirement.
- **Screen to attach:** `StudentDetailScreen.kt` (Clearance cards list)

---

## 3. Signatory Guide

### Workplace Dashboard
Signatories see a list of their assigned duties.
- **Features:**
    - **Academic Duties:** Subjects they teach.
    - **Financial/Admin Duties:** Offices they manage (if applicable).
- **Screen to attach:** `SignatoryDashboard.kt` (Assignments Overview)

### Managing Student Clearance
Signatories can approve or revoke clearance for students in their assigned sections.
- **How to use:**
    1. Select a Subject/Account from the dashboard.
    2. Select a Section.
    3. Use the toggle switch next to a student's name to mark them as "Cleared".
- **Features:**
    - Search student by name or ID.
    - Prerequisite locking: Students cannot be cleared if they haven't met certain prerequisites (indicated by a lock icon).
- **Screen to attach:** `ClearanceScreen.kt`

### Batch Clearance
Quickly clear multiple students.
- **How to use:** Tap the **Clear All Eligible Students** button to clear everyone who has met prerequisites.
- **Screen to attach:** `ClearanceScreen.kt` (with the batch action button)

---

## 4. Admin Guide

### Academic Settings
Configure the global state of the clearance period.
- **How to use:** From the Admin Sidebar, select **Academic Settings**.
- **Features:** Set active School Year, JHS Quarter, and SHS Semester.
- **Screen to attach:** `SettingsDialog` (in `AdminDasboard.kt`)

### Student Management
Manage the student database.
- **Features:**
    - **Add Student:** Register new students with LRN, Name, and Grade Level.
    - **Edit Student:** Update existing student details.
    - **Delete Student:** Remove students from the system.
    - **View Details:** See a student's full clearance progress from the admin perspective.
- **Screen to attach:** `StudentManagementScreen.kt` and `AdminStudentDetailSceen.kt`

### Section Management
Organize the school's academic structure.
- **Features:**
    - Create and name sections for each grade level.
    - Assign/Enroll students into specific sections.
    - View student rosters per section.
- **Screen to attach:** `SectionManagementScreen.kt` and `SectionStudentListScreen.kt`

### Signatory Management
Manage faculty and staff accounts.
- **Features:**
    - Register new signatories.
    - **Assign Duties:** Map signatories to specific subjects or administrative accounts (e.g., Assigning a teacher to "Mathematics 7").
- **Screen to attach:** `SignatoryListScreen.kt` and `AssignSubjectToSignatoryScreen.kt`

### Curriculum & Subjects
Manage what subjects are required for each grade level.
- **Features:**
    - Add/Remove subjects from a grade level's curriculum.
    - Set subjects as "Mandatory" or "Elective".
- **Screen to attach:** `CurriculumHomeScreen.kt` and `CurriculumManagementScreen.kt`

### Administrative Accounts
Manage non-academic clearance requirements.
- **Features:** Create accounts like Library, Clinic, Guidance, etc., and assign them to relevant signatories.
- **Screen to attach:** `AccountListScreen.kt`

### Reports
Generate data-driven insights.
- **Features:**
    - View a list of "Fully Cleared" students.
    - Filter reports by Grade Level and Section.
    - Real-time count of cleared vs. total students.
- **Screen to attach:** `ReportsScreen.kt`
