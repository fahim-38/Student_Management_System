# Video script (about 8 minutes)
Say it in your own words. Start with an empty data folder.

1. **Intro:** "This is my Student Management System, made with Java Swing. It saves data using object serialization, without a database."
2. **Dashboard:** "These cards show total students, courses, enrollments and active students. The menu bar opens each form."
3. **Students:** Add, search, select, update. "Gender uses radio buttons. Status uses a combo box. Both become Java enum values. Dates come from this calendar and are stored as LocalDate. Records appear in the JTable."
4. **Courses:** Add, search, update. Try credit -1 to show validation.
5. **Enrollments:** Add, update. Try a duplicate. Try deleting the enrolled student. "The system protects the relationship."
6. **Persistence:** Show the three files in `data`, close the app, reopen it. "My records are still here."
7. **Delete:** Delete the enrollment, then the student and course.
8. **ERD:** "Enrollment is the link entity. It has two foreign keys, so students and courses are many-to-many."
9. **UML:** "These three classes have private fields, constructors, getters and setters. Enrollment is associated with one Student and one Course."
10. **Code:** Show `Student` (encapsulation, serialVersionUID), `CrudForm` (inheritance), `Service.add` (validate, then save) and `SerializationManager` (load and save).
11. **End:** "Thank you for watching."

## Upload to YouTube
Sign in, choose Create, then Upload videos, select the recording, add a title, set Visibility to **Unlisted**, save, and copy the link.
