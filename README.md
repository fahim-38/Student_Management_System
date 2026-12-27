# student-management-system
Java Swing app to manage students, courses and enrollments.

## Features
CRUD and search, dashboard, date picker, enum selectors, validation, referential checks.

## Technologies
Java 17, Swing, object serialization.

## Install and run
Install JDK 17 or later, then from this folder:

    javac -d out src/Main.java src/*/*.java
    java -cp out Main

In IntelliJ: open the folder, mark `src` as Sources Root, run `Main` (working directory = project root).

## Structure
`src/model`, `enums`, `serialization` (.dat files), `service`, `ui`, `util`; `docs/`; `screenshots/`; `data/`

## Data
Saved in `data/students.dat`, `courses.dat`, `enrollments.dat`, created on first save.

## Screenshots
Add images to `screenshots/`.

## Upload to GitHub
Create an empty repository named `student-management-system` on github.com, then:

    git init
    git add .
    git commit -m "Student Management System"
    git branch -M main
    git remote add origin https://github.com/YOUR_USERNAME/student-management-system.git
    git push -u origin main
