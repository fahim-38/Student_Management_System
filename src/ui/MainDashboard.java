package ui;
import enums.StudentStatus;
import service.*;
import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {
    private final CardLayout cards = new CardLayout();
    private final JPanel body = new JPanel(cards), home = new JPanel(new BorderLayout(0, 18));
    private final StudentService students = new StudentService();
    private final CourseService courses = new CourseService();
    private final EnrollmentService enrollments = new EnrollmentService(students, courses);
    private final StudentForm studentForm;
    private final CourseForm courseForm;
    private final EnrollmentForm enrollmentForm;

    public MainDashboard() {
        super("Student Management System");
        students.link(enrollments);
        courses.link(enrollments);
        studentForm = new StudentForm(students);
        courseForm = new CourseForm(courses);
        enrollmentForm = new EnrollmentForm(enrollments, students, courses);
        home.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        body.add(home, "Dashboard");
        body.add(studentForm, "Student");
        body.add(courseForm, "Course");
        body.add(enrollmentForm, "Enrollment");

        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File"), manage = new JMenu("Manage"), view = new JMenu("View"), help = new JMenu("Help");
        item(file, "Dashboard", () -> open("Dashboard"));
        item(file, "Exit", this::dispose);
        for (String n : new String[]{"Student", "Course", "Enrollment"}) {
            item(manage, n + " Management", () -> open(n));
            item(view, n + " Records", () -> open(n));
        }
        item(help, "About Project", () -> message("Student Management System\nJava Swing + Object Serialization"));
        item(help, "User Guide", () -> message("Add students and courses, then enroll.\nSelect a row to update or delete it."));
        for (JMenu m : new JMenu[]{file, manage, view, help}) bar.add(m);
        setJMenuBar(bar);
        home.setBackground(Theme.BG);
        add(body);
        add(sidebar(), BorderLayout.WEST);
        open("Dashboard");
        setSize(1280, 780);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    private void item(JMenu menu, String text, Runnable action) {
        JMenuItem i = new JMenuItem(text);
        i.addActionListener(e -> action.run());
        menu.add(i);
    }
    private void message(String text) { JOptionPane.showMessageDialog(this, text); }

    private void open(String name) {
        studentForm.refresh(); courseForm.refresh(); enrollmentForm.refresh();
        home.removeAll();
        JPanel grid = new JPanel(new GridLayout(2, 2, 18, 18));
        grid.setOpaque(false);
        card(grid, "Total students", students.getAll().size(), Theme.TEAL);
        card(grid, "Total courses", courses.getAll().size(), Theme.ORANGE);
        card(grid, "Total enrollments", enrollments.getAll().size(), Theme.PINK);
        card(grid, "Active students", students.getAll().stream()
                .filter(s -> s.getStudentStatus() == StudentStatus.ACTIVE).count(), Theme.GREEN);
        home.add(Theme.banner("Dashboard", "Overview of students, courses and enrollments", Theme.INDIGO), BorderLayout.NORTH);
        home.add(grid);
        home.revalidate();
        cards.show(body, name);
    }
    private void card(JPanel grid, String title, long value, Color color) {
        grid.add(Theme.banner(String.valueOf(value), title, color));
    }
    private JPanel sidebar() {
        JPanel side = new JPanel(new BorderLayout());
        side.setBackground(Theme.NAVY);
        side.setBorder(BorderFactory.createEmptyBorder(22, 14, 22, 14));
        JPanel nav = new JPanel(new GridLayout(0, 1, 0, 12));
        nav.setOpaque(false);
        JLabel logo = new JLabel("Student Portal", SwingConstants.CENTER);
        logo.setFont(Theme.font(Font.BOLD, 20));
        logo.setForeground(Color.WHITE);
        nav.add(logo);
        String[] pages = {"Dashboard", "Student", "Course", "Enrollment"};
        Color[] colors = {Theme.INDIGO, Theme.TEAL, Theme.ORANGE, Theme.PINK};
        for (int i = 0; i < pages.length; i++) {
            String page = pages[i];
            JButton b = Theme.button(page, colors[i]);
            b.addActionListener(e -> open(page));
            nav.add(b);
        }
        side.add(nav, BorderLayout.NORTH);
        side.setPreferredSize(new Dimension(190, 0));
        return side;
    }
}
