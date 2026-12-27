package ui;
import model.Entity;
import service.Service;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.regex.Pattern;

/** Shared layout and CRUD behaviour for the three forms (inheritance). */
public abstract class CrudForm<T extends Entity> extends JPanel {
    protected final Service<T> service;
    protected final JTextField id = new JTextField(16);
    private final JPanel fields = new JPanel(new GridLayout(0, 4, 10, 8));
    private final DefaultTableModel model;
    private final JTable table;

    protected CrudForm(Service<T> service, String title, String... columns) {
        this.service = service;
        Color accent = title.equals("Student") ? Theme.TEAL : title.equals("Course") ? Theme.ORANGE : Theme.PINK;
        setLayout(new BorderLayout(12, 12));
        setBackground(Theme.BG);
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        model = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(Theme.font(Font.PLAIN, 13));
        table.setShowVerticalLines(false);
        table.setGridColor(Theme.LINE);
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean focus, int r, int col) {
                super.getTableCellRendererComponent(t, v, sel, false, r, col);
                setBackground(sel ? accent : r % 2 == 0 ? Color.WHITE : Theme.BG);
                setForeground(sel ? Color.WHITE : Theme.TEXT);
                String s = String.valueOf(v);
                if (!sel && (s.equals("ACTIVE") || s.equals("COMPLETED"))) setForeground(Theme.GREEN);
                if (!sel && (s.equals("SUSPENDED") || s.equals("DROPPED"))) setForeground(Theme.RED);
                return this;
            }
        });
        DefaultTableCellRenderer head = new DefaultTableCellRenderer();
        head.setBackground(accent);
        head.setForeground(Color.WHITE);
        head.setFont(Theme.font(Font.BOLD, 13));
        head.setPreferredSize(new Dimension(0, 34));
        table.getTableHeader().setDefaultRenderer(head);
        table.setAutoCreateRowSorter(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        field(title + " ID", id);

        JTextField search = new JTextField(20);
        JButton find = Theme.button("Search", accent);
        Theme.input(search);
        find.addActionListener(e -> {
            table.clearSelection();
            ((TableRowSorter<?>) table.getRowSorter()).setRowFilter(
                    RowFilter.regexFilter("(?i)" + Pattern.quote(search.getText())));
        });
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        button(bar, "Add", Theme.GREEN, () -> { service.add(read()); done("Record added."); });
        button(bar, "Update", Theme.INDIGO, () -> { service.update(read()); done("Record updated."); });
        button(bar, "Delete", Theme.RED, () -> {
            if (table.getSelectedRow() < 0) throw new IllegalArgumentException("Select a row first.");
            if (JOptionPane.showConfirmDialog(this, "Delete this record?", "Confirm",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                service.delete(id.getText()); done("Record deleted.");
            }
        });
        button(bar, "Clear", Theme.SLATE, this::reset);
        bar.add(search);
        bar.add(find);

        fields.setBackground(Color.WHITE);
        fields.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(4, 0, 0, 0, accent),
                BorderFactory.createEmptyBorder(14, 14, 14, 14)));
        bar.setOpaque(false);
        JPanel top = new JPanel(new BorderLayout(0, 10));
        top.setOpaque(false);
        top.add(Theme.banner(title + " Management", "Add, search, update and delete records", accent), BorderLayout.NORTH);
        top.add(fields);
        top.add(bar, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);
        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(Color.WHITE);
        add(scroll);
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0 || e.getValueIsAdjusting()) return;
            String key = (String) model.getValueAt(table.convertRowIndexToModel(row), 0);
            service.getAll().stream().filter(x -> x.getId().equals(key)).findFirst().ifPresent(x -> {
                id.setText(x.getId());
                id.setEditable(false);
                show(x);
            });
        });
    }
    protected void field(String label, JComponent input) {
        JLabel text = new JLabel(label);
        text.setFont(Theme.font(Font.BOLD, 13));
        text.setForeground(Theme.TEXT);
        fields.add(text);
        Theme.input(input);
        fields.add(input);
    }
    private void button(JPanel bar, String text, Color color, Runnable action) {
        JButton b = Theme.button(text, color);
        b.addActionListener(e -> {
            try { action.run(); }
            catch (IllegalArgumentException | IllegalStateException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        bar.add(b);
    }
    private void done(String message) {
        reset();
        JOptionPane.showMessageDialog(this, message);
    }
    private void reset() {
        id.setText("");
        id.setEditable(true);
        clear();
        refresh();
    }
    public void refresh() {
        model.setRowCount(0);
        service.getAll().forEach(x -> model.addRow(row(x)));
    }
    protected abstract T read();
    protected abstract void show(T item);
    protected abstract void clear();
    protected abstract Object[] row(T item);
}
