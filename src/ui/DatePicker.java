package ui;
import util.Date;
import javax.swing.*;
import java.awt.*;
import java.time.*;

/** Calendar popup; the date cannot be typed. */
public class DatePicker extends JButton {
    private LocalDate date;
    public DatePicker() { setFocusPainted(false); setDate(LocalDate.now()); addActionListener(e -> open(YearMonth.from(date))); }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate d) { date = d; setText(Date.format(d)); }

    private void open(YearMonth month) {
        JPopupMenu popup = new JPopupMenu();
        JPanel top = new JPanel(), days = new JPanel(new GridLayout(0, 7));
        int[] steps = {-12, -1, 1, 12};
        String[] names = {"<<", "<", ">", ">>"};
        for (int i = 0; i < 4; i++) {
            int step = steps[i];
            JButton b = new JButton(names[i]);
            b.addActionListener(e -> { popup.setVisible(false); open(month.plusMonths(step)); });
            top.add(b);
            if (i == 1) top.add(new JLabel(month.getMonth() + " " + month.getYear()));
        }
        for (String d : "Mo Tu We Th Fr Sa Su".split(" ")) days.add(new JLabel(d, SwingConstants.CENTER));
        for (int i = 1; i < month.atDay(1).getDayOfWeek().getValue(); i++) days.add(new JLabel());
        for (int d = 1; d <= month.lengthOfMonth(); d++) {
            LocalDate value = month.atDay(d);
            JButton b = new JButton(String.valueOf(d));
            b.setMargin(new Insets(2, 2, 2, 2));
            b.addActionListener(e -> { setDate(value); popup.setVisible(false); });
            days.add(b);
        }
        popup.setLayout(new BorderLayout());
        popup.add(top, BorderLayout.NORTH);
        popup.add(days);
        popup.show(this, 0, getHeight());
    }
}
