package StudentManagementSystem.StudentManaagement;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class MainUI extends JFrame {
    private final StudentService service = new StudentService();

    private JTable table;
    private DefaultTableModel tableModel;

    private JTextField tfId = new JTextField();
    private JTextField tfFirst = new JTextField();
    private JTextField tfLast = new JTextField();
    private JTextField tfEmail = new JTextField();
    private JTextField tfCourse = new JTextField();
    private JTextField tfPhone = new JTextField();

    private JButton btnSave = new JButton("Save / Update");
    private JButton btnDelete = new JButton("Delete");
    private JButton btnClear = new JButton("Clear");

    public MainUI() {
        super("Student Management System - Swing + Hibernate");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);

        // soft gradient background for a lighter, modern look
        setContentPane(new GradientPanel());

        initLayout();
        loadTableData();

        setVisible(true);
    }

    private void initLayout() {
        Font boldBlack = new Font("SansSerif", Font.BOLD, 13);

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("Student Signup");
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        title.setForeground(Color.BLACK);
        JLabel logo = new JLabel(UIManager.getIcon("OptionPane.informationIcon"));
        logo.setText(" Student ");
        logo.setFont(new Font("SansSerif", Font.BOLD, 16));
        logo.setForeground(Color.BLACK);
        header.add(logo, BorderLayout.WEST);
        header.add(title, BorderLayout.CENTER);
        header.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        add(header, BorderLayout.NORTH);

        JPanel left = new JPanel(new GridBagLayout());
        left.setOpaque(true);
        left.setBackground(new Color(255, 255, 255, 210));
        left.setBorder(BorderFactory.createTitledBorder("Student Form"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6,6,6,6);
        gbc.gridx = 0; gbc.gridy = 0;
        left.add(createLabel("ID (auto)", boldBlack), gbc);
        gbc.gridx = 1;
        tfId.setEditable(false);
        tfId.setFont(boldBlack);
        tfId.setForeground(Color.BLACK);
        left.add(tfId, gbc);

        gbc.gridx = 0; gbc.gridy++;
        left.add(createLabel("First Name", boldBlack), gbc);
        gbc.gridx = 1;
        styleField(tfFirst, boldBlack);
        left.add(tfFirst, gbc);

        gbc.gridx = 0; gbc.gridy++;
        left.add(createLabel("Last Name", boldBlack), gbc);
        gbc.gridx = 1;
        styleField(tfLast, boldBlack);
        left.add(tfLast, gbc);

        gbc.gridx = 0; gbc.gridy++;
        left.add(createLabel("Email", boldBlack), gbc);
        gbc.gridx = 1;
        styleField(tfEmail, boldBlack);
        left.add(tfEmail, gbc);

        gbc.gridx = 0; gbc.gridy++;
        left.add(createLabel("Course", boldBlack), gbc);
        gbc.gridx = 1;
        styleField(tfCourse, boldBlack);
        left.add(tfCourse, gbc);

        gbc.gridx = 0; gbc.gridy++;
        left.add(createLabel("Phone", boldBlack), gbc);
        gbc.gridx = 1;
        styleField(tfPhone, boldBlack);
        left.add(tfPhone, gbc);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.setOpaque(false);
        styleButton(btnSave, boldBlack);
        styleButton(btnDelete, boldBlack);
        styleButton(btnClear, boldBlack);
        btnPanel.add(btnSave);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);

        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2;
        left.add(btnPanel, gbc);

        // Right: table showing data horizontally across columns
        tableModel = new DefaultTableModel(new String[]{"ID","First","Last","Email","Course","Phone"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        table.setFont(boldBlack);
        table.setForeground(Color.BLACK);
        table.setRowHeight(24);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        table.getTableHeader().setForeground(Color.BLACK);
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createTitledBorder("Students"));
        tableScroll.getViewport().setBackground(new Color(255, 255, 255, 210));

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, tableScroll);
        split.setDividerLocation(330);
        split.setOpaque(false);
        add(split, BorderLayout.CENTER);

        // actions
        btnSave.addActionListener(this::onSave);
        btnDelete.addActionListener(this::onDelete);
        btnClear.addActionListener(e -> clearForm());

        table.getSelectionModel().addListSelectionListener(this::onTableSelect);
    }

    private void loadTableData() {
        tableModel.setRowCount(0);
        List<Student> list = service.getAll();
        for (Student s : list) {
            tableModel.addRow(new Object[]{
                    s.getId(), s.getFirstName(), s.getLastName(), s.getEmail(), s.getCourse(), s.getPhone()
            });
        }
    }

    private void onSave(ActionEvent e) {
        try {
            String idText = tfId.getText().trim();
            Integer id = idText.isEmpty() ? null : Integer.parseInt(idText);
            String first = tfFirst.getText().trim();
            String last = tfLast.getText().trim();
            String email = tfEmail.getText().trim();

            if (first.isEmpty() || last.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "First name, Last name and Email are required.", "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Student s;
            if (id == null) {
                // check duplicate email
                if (service.getByEmail(email) != null) {
                    JOptionPane.showMessageDialog(this, "Email already exists.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                s = new Student(first, last, email, tfCourse.getText().trim(), tfPhone.getText().trim());
            } else {
                s = service.getById(id);
                if (s == null) {
                    JOptionPane.showMessageDialog(this, "Student not found for update.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                s.setFirstName(first);
                s.setLastName(last);
                s.setEmail(email);
                s.setCourse(tfCourse.getText().trim());
                s.setPhone(tfPhone.getText().trim());
            }

            service.addOrUpdate(s);
            JOptionPane.showMessageDialog(this, "Saved.", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearForm();
            loadTableData();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onDelete(ActionEvent e) {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a student row to delete.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        Integer id = (Integer) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Delete student with ID " + id + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            service.deleteById(id);
            loadTableData();
            clearForm();
        }
    }

    private void onTableSelect(ListSelectionEvent ev) {
        if (!ev.getValueIsAdjusting()) {
            int row = table.getSelectedRow();
            if (row >= 0) {
                tfId.setText(String.valueOf(tableModel.getValueAt(row, 0)));
                tfFirst.setText(String.valueOf(tableModel.getValueAt(row, 1)));
                tfLast.setText(String.valueOf(tableModel.getValueAt(row, 2)));
                tfEmail.setText(String.valueOf(tableModel.getValueAt(row, 3)));
                tfCourse.setText(String.valueOf(tableModel.getValueAt(row, 4)));
                tfPhone.setText(String.valueOf(tableModel.getValueAt(row, 5)));
            }
        }
    }

    private void clearForm() {
        tfId.setText("");
        tfFirst.setText("");
        tfLast.setText("");
        tfEmail.setText("");
        tfCourse.setText("");
        tfPhone.setText("");
        table.clearSelection();
    }

    private JLabel createLabel(String text, Font font) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(font);
        lbl.setForeground(Color.BLACK);
        return lbl;
    }

    private void styleField(JTextField field, Font font) {
        field.setFont(font);
        field.setForeground(Color.BLACK);
    }

    private void styleButton(JButton button, Font font) {
        button.setFont(font);
        button.setForeground(Color.BLACK);
    }

    private static class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            int w = getWidth();
            int h = getHeight();
            Color start = new Color(235, 245, 255); // light blue tint
            Color end = new Color(250, 240, 255);   // light pink tint
            GradientPaint gp = new GradientPaint(0, 0, start, w, h, end);
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, w, h);
        }
    }

    public static void main(String[] args) {
        // set system look and feel if possible
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
        SwingUtilities.invokeLater(MainUI::new);
    }
}