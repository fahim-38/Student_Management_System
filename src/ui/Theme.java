package ui;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

/** Colours, fonts and reusable styled components. */
public final class Theme {
    static final Color NAVY = new Color(0x1E1B4B), BG = new Color(0xF1F5F9), TEXT = new Color(0x1E293B),
            LINE = new Color(0xCBD5E1), INDIGO = new Color(0x4F46E5), TEAL = new Color(0x0F766E),
            ORANGE = new Color(0xC2410C), PINK = new Color(0xBE185D), GREEN = new Color(0x15803D),
            RED = new Color(0xDC2626), SLATE = new Color(0x475569);

    static Font font(int style, float size) { return new Font("Segoe UI", style, (int) size); }

    static JButton button(String text, Color color) {
        JButton b = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? color.brighter() : color);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setContentAreaFilled(false);
        b.setForeground(Color.WHITE);
        b.setFont(font(Font.BOLD, 13));
        b.setBorder(new EmptyBorder(9, 18, 9, 18));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    static void input(JComponent c) {
        c.setFont(font(Font.PLAIN, 13));
        c.setForeground(TEXT);
        c.setBackground(Color.WHITE);
        if (c instanceof JTextField)
            c.setBorder(new CompoundBorder(new LineBorder(LINE, 1, true), new EmptyBorder(5, 8, 5, 8)));
        for (Component child : c.getComponents())
            if (child instanceof JRadioButton) input((JComponent) child);
    }

    /** Coloured gradient banner used at the top of each page. */
    static JPanel banner(String title, String subtitle, Color color) {
        JPanel p = new JPanel(new GridLayout(0, 1)) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setPaint(new GradientPaint(0, 0, color, getWidth(), 0, color.brighter()));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);
                g2.dispose();
            }
        };
        p.setOpaque(false);
        p.setBorder(new EmptyBorder(14, 22, 14, 22));
        JLabel t = new JLabel(title), s = new JLabel(subtitle);
        t.setFont(font(Font.BOLD, 24));
        s.setFont(font(Font.PLAIN, 13));
        t.setForeground(Color.WHITE);
        s.setForeground(Color.WHITE);
        p.add(t);
        p.add(s);
        return p;
    }
}
