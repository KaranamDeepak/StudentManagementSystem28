package view;

import controller.StudentController;
import model.Student;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentManagementUI extends JFrame {
    JTextField regField, nameField, ageField, dobField, phoneField, gmailField, addressField;
    JButton addButton, showButton, clearButton;
    JTable studentTable;
    DefaultTableModel tableModel;
    StudentController controller = new StudentController();

    public StudentManagementUI() {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ignored) {}

        setTitle("🎓 Student Management System");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(new Color(245, 245, 245));

        Font font = new Font("Segoe UI", Font.PLAIN, 16);

        // ===== Header Panel =====
        JPanel headerPanel = new JPanel();
        JLabel title = new JLabel("Student Management System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(33, 150, 243));
        headerPanel.add(title);
        headerPanel.setBackground(new Color(240, 240, 240));
        add(headerPanel, BorderLayout.NORTH);

        // ===== Input Panel =====
        JPanel inputPanel = new JPanel(new GridLayout(7, 2, 12, 12));
        inputPanel.setBorder(new TitledBorder("Enter Student Details"));
        inputPanel.setBackground(Color.WHITE);

        regField = createField(inputPanel, "Reg No (9 digits):", font);
        nameField = createField(inputPanel, "Name:", font);
        ageField = createField(inputPanel, "Age:", font);
        dobField = createField(inputPanel, "DOB (dd/mm/yyyy):", font);
        phoneField = createField(inputPanel, "Phone (10 digits):", font);
        gmailField = createField(inputPanel, "Gmail:", font);
        addressField = createField(inputPanel, "Address:", font);

        add(inputPanel, BorderLayout.WEST);

        // ===== Buttons Panel =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        addButton = new JButton("➕ Add Student");
        showButton = new JButton("📋 Show Students");
        clearButton = new JButton("🧹 Clear Table");

        styleButton(addButton, font, new Color(76, 175, 80));
        styleButton(showButton, font, new Color(33, 150, 243));
        styleButton(clearButton, font, new Color(244, 67, 54));

        buttonPanel.add(addButton);
        buttonPanel.add(showButton);
        buttonPanel.add(clearButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // ===== Table for Display =====
        String[] columns = {"Reg No", "Name", "Age", "DOB", "Phone", "Gmail", "Address"};
        tableModel = new DefaultTableModel(columns, 0);
        studentTable = new JTable(tableModel);
        studentTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        studentTable.setRowHeight(24);
        studentTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        studentTable.getTableHeader().setBackground(new Color(220, 220, 220));

        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBorder(new TitledBorder("Student Records"));
        add(scrollPane, BorderLayout.CENTER);

        // ===== Enter Key Navigation =====
        moveOnEnter(regField, nameField);
        moveOnEnter(nameField, ageField);
        moveOnEnter(ageField, dobField);
        moveOnEnter(dobField, phoneField);
        moveOnEnter(phoneField, gmailField);
        moveOnEnter(gmailField, addressField);
        addressField.addActionListener(e -> addButton.doClick());

        // ===== Button Actions =====
        addButton.addActionListener(e -> addStudent());
        showButton.addActionListener(e -> showStudents());
        clearButton.addActionListener(e -> tableModel.setRowCount(0));
    }

    private JTextField createField(JPanel panel, String label, Font font) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(font);
        JTextField field = new JTextField();
        field.setFont(font);
        panel.add(lbl);
        panel.add(field);
        return field;
    }

    private void styleButton(JButton button, Font font, Color bg) {
        button.setFont(font);
        button.setBackground(bg);
        button.setForeground(Color.white);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
    }

    private void moveOnEnter(JTextField current, JTextField next) {
        current.addActionListener(e -> next.requestFocus());
    }

    private void addStudent() {
        try {
            int regNo = Integer.parseInt(regField.getText().trim());
            if (String.valueOf(regNo).length() != 9) throw new Exception("Reg No must be 9 digits");
            String name = nameField.getText().trim();
            if (name.isEmpty()) throw new Exception("Name cannot be empty");
            int age = Integer.parseInt(ageField.getText().trim());
            if (age <= 0) throw new Exception("Age must be positive");
            String dob = dobField.getText().trim();
            if (!dob.matches("\\d{2}/\\d{2}/\\d{4}")) throw new Exception("DOB must be in dd/mm/yyyy format");
            String phone = phoneField.getText().trim();
            if (!phone.matches("\\d{10}")) throw new Exception("Phone must be 10 digits");
            String gmail = gmailField.getText().trim();
            if (!gmail.endsWith("@gmail.com")) throw new Exception("Email must be a Gmail address");
            String address = addressField.getText().trim();
            if (address.isEmpty()) throw new Exception("Address cannot be empty");

            Student s = new Student(regNo, name, age, dob, phone, gmail, address);
            controller.addStudent(s);

            JOptionPane.showMessageDialog(this, "✅ Student Added Successfully!");
            clearInputs();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
private void showStudents() {
    tableModel.setRowCount(0);
    for (Student s : controller.getAllStudents()) {
        tableModel.addRow(new Object[]{
                s.getRegNo(), s.getName(), s.getAge(), s.getDob(),
                s.getPhone(), s.getGmail(), s.getAddress()
        });
    }
}



    private void clearInputs() {
        regField.setText(""); nameField.setText(""); ageField.setText("");
        dobField.setText(""); phoneField.setText(""); gmailField.setText(""); addressField.setText("");
        regField.requestFocus();
    }
}
