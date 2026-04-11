package view;

import controller.StudentController;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import model.Student;

public class StudentManagementUI extends JFrame {
    private JTextField regField, nameField, ageField, dobField, phoneField, gmailField, addressField;
    private JTextField searchField;
    private JComboBox<String> searchCombo;
    private JButton addButton, showButton, clearButton, editButton, deleteButton, searchButton, showAllButton;
    private JTable studentTable;
    private DefaultTableModel tableModel;
    private final StudentController controller = new StudentController();

    public StudentManagementUI() {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ignored) {}

        setTitle("🎓 Student Management System");
        setSize(950, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(new Color(245, 245, 245));

        Font font = new Font("Segoe UI", Font.PLAIN, 16);

        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel title = new JLabel("Student Management System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(33, 150, 243));
        headerPanel.add(title);
        headerPanel.setBackground(new Color(245, 245, 245));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 10));
        searchPanel.setBorder(new TitledBorder("Search Students"));
        searchPanel.setBackground(new Color(245, 245, 245));

        searchCombo = new JComboBox<>(new String[]{"Name", "Reg No"});
        searchCombo.setFont(font);
        searchField = new JTextField(18);
        searchField.setFont(font);
        searchButton = new JButton("Search");
        showAllButton = new JButton("Show All");
        styleButton(searchButton, font, new Color(33, 150, 243));
        styleButton(showAllButton, font, new Color(96, 125, 139));

        searchPanel.add(new JLabel("Search by:"));
        searchPanel.add(searchCombo);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(245, 245, 245));
        topPanel.add(headerPanel, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.SOUTH);
        add(topPanel, BorderLayout.NORTH);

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

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        addButton = new JButton("➕ Add Student");
        showButton = new JButton("📋 Show Students");
        editButton = new JButton("✏️ Edit Marks");
        deleteButton = new JButton("🗑️ Delete Student");
        clearButton = new JButton("🧹 Clear Table");

        styleButton(addButton, font, new Color(76, 175, 80));
        styleButton(showButton, font, new Color(33, 150, 243));
        styleButton(editButton, font, new Color(255, 152, 0));
        styleButton(deleteButton, font, new Color(211, 47, 47));
        styleButton(clearButton, font, new Color(244, 67, 54));

        buttonPanel.add(addButton);
        buttonPanel.add(showButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        add(buttonPanel, BorderLayout.SOUTH);

        String[] columns = {"Reg No", "Name", "Age", "DOB", "Phone", "Gmail", "Address"};
        tableModel = new DefaultTableModel(columns, 0);
        studentTable = new JTable(tableModel);
        studentTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        studentTable.setRowHeight(24);
        studentTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        studentTable.getTableHeader().setBackground(new Color(220, 220, 220));
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBorder(new TitledBorder("Student Records"));
        add(scrollPane, BorderLayout.CENTER);

        moveOnEnter(regField, nameField);
        moveOnEnter(nameField, ageField);
        moveOnEnter(ageField, dobField);
        moveOnEnter(dobField, phoneField);
        moveOnEnter(phoneField, gmailField);
        moveOnEnter(gmailField, addressField);
        addressField.addActionListener(e -> addButton.doClick());
        searchField.addActionListener(e -> searchButton.doClick());

        addButton.addActionListener(e -> addStudent());
        showButton.addActionListener(e -> showStudents());
        editButton.addActionListener(e -> showSelectedStudentDetails());
        deleteButton.addActionListener(e -> deleteSelectedStudent());
        clearButton.addActionListener(e -> tableModel.setRowCount(0));
        searchButton.addActionListener(e -> searchStudents());
        showAllButton.addActionListener(e -> showStudents());

        studentTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    showSelectedStudentDetails();
                }
            }
        });

        showStudents();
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
            addStudentToTable(s);

            JOptionPane.showMessageDialog(this, "✅ Student Added Successfully!");
            clearInputs();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addStudentToTable(Student s) {
        tableModel.addRow(new Object[]{
                s.getRegNo(), s.getName(), s.getAge(), s.getDob(),
                s.getPhone(), s.getGmail(), s.getAddress()
        });
    }

    private void showStudents() {
        populateTable(controller.getAllStudents());
    }

    private void populateTable(List<Student> students) {
        tableModel.setRowCount(0);
        for (Student s : students) {
            addStudentToTable(s);
        }
    }

    private void searchStudents() {
        String query = searchField.getText().trim();
        if (searchCombo.getSelectedItem().equals("Reg No")) {
            try {
                int regNo = Integer.parseInt(query);
                populateTable(controller.searchById(regNo));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "❌ Enter a valid 9-digit registration number.", "Search Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            populateTable(controller.searchByName(query));
        }
    }

    private void showSelectedStudentDetails() {
        int row = studentTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a student row first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int regNo = Integer.parseInt(studentTable.getValueAt(row, 0).toString());
        Student selected = controller.getStudentByRegNo(regNo);
        if (selected != null) {
            showStudentDetailsDialog(selected);
        }
    }

    private void showStudentDetailsDialog(Student student) {
        StudentDetailDialog dialog = new StudentDetailDialog(this, student, controller);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            showStudents();
        }
    }

    private void clearInputs() {
        regField.setText("");
        nameField.setText("");
        ageField.setText("");
        dobField.setText("");
        phoneField.setText("");
        gmailField.setText("");
        addressField.setText("");
        regField.requestFocus();
    }

    private void deleteSelectedStudent() {
        int row = studentTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a student row first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int regNo = Integer.parseInt(studentTable.getValueAt(row, 0).toString());
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to remove this student?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            boolean removed = controller.removeStudent(regNo);
            if (removed) {
                showStudents();
                JOptionPane.showMessageDialog(this, "✅ Student removed successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "❌ Could not remove the selected student.", "Delete Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
