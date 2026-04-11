package view;

import controller.StudentController;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import model.Student;

public class StudentDetailDialog extends JDialog {
    private final JTextField mathField;
    private final JTextField scienceField;
    private final JTextField englishField;
    private final JTextField historyField;
    private final JTextField artField;
    private final JLabel totalLabel;
    private final JLabel averageLabel;
    private final JLabel gradeLabel;
    private boolean saved;
    private final Student student;
    private final StudentController controller;

    public StudentDetailDialog(JFrame parent, Student student, StudentController controller) {
        super(parent, "Student Details", true);
        this.student = student;
        this.controller = controller;
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
        setSize(700, 520);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 245, 245));

        Font headerFont = new Font("Segoe UI", Font.BOLD, 22);
        Font subtitleFont = new Font("Segoe UI", Font.PLAIN, 14);
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 15);
        Font valueFont = new Font("Segoe UI", Font.PLAIN, 15);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(245, 245, 245));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(16, 16, 8, 16));

        JLabel header = new JLabel("Student Full Details");
        header.setFont(headerFont);
        header.setForeground(new Color(33, 150, 243));
        headerPanel.add(header, BorderLayout.NORTH);

        JLabel subtitle = new JLabel("Review the student profile and update marks below.");
        subtitle.setFont(subtitleFont);
        subtitle.setForeground(new Color(97, 97, 97));
        headerPanel.add(subtitle, BorderLayout.SOUTH);

        add(headerPanel, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 18, 0));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(0, 16, 16, 16));
        mainPanel.setBackground(new Color(245, 245, 245));
        add(mainPanel, BorderLayout.CENTER);

        JPanel infoPanel = new JPanel(new GridBagLayout());
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setBorder(new TitledBorder(new LineBorder(new Color(200, 200, 200), 1), "Student Profile", TitledBorder.LEFT, TitledBorder.TOP, labelFont, new Color(33, 33, 33)));
        mainPanel.add(infoPanel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 12, 8, 12);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 0.3;

        addInfoRow(infoPanel, gbc, 0, "Reg No:", String.valueOf(student.getRegNo()), labelFont, valueFont);
        addInfoRow(infoPanel, gbc, 1, "Name:", student.getName(), labelFont, valueFont);
        addInfoRow(infoPanel, gbc, 2, "Age:", String.valueOf(student.getAge()), labelFont, valueFont);
        addInfoRow(infoPanel, gbc, 3, "DOB:", student.getDob(), labelFont, valueFont);
        addInfoRow(infoPanel, gbc, 4, "Phone:", student.getPhone(), labelFont, valueFont);
        addInfoRow(infoPanel, gbc, 5, "Gmail:", student.getGmail(), labelFont, valueFont);
        addInfoRow(infoPanel, gbc, 6, "Address:", student.getAddress(), labelFont, valueFont);

        JPanel marksPanel = new JPanel(new GridBagLayout());
        marksPanel.setBackground(Color.WHITE);
        marksPanel.setBorder(new TitledBorder(new LineBorder(new Color(200, 200, 200), 1), "Marks & Summary", TitledBorder.LEFT, TitledBorder.TOP, labelFont, new Color(33, 33, 33)));
        mainPanel.add(marksPanel);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.2;
        gbc.fill = GridBagConstraints.NONE;

        JLabel mathLabel = createLabel("Math", labelFont);
        marksPanel.add(mathLabel, gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mathField = createField(String.valueOf(student.getMath()), valueFont);
        marksPanel.add(mathField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.NONE;
        JLabel scienceLabel = createLabel("Science", labelFont);
        marksPanel.add(scienceLabel, gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        scienceField = createField(String.valueOf(student.getScience()), valueFont);
        marksPanel.add(scienceField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.NONE;
        JLabel englishLabel = createLabel("English", labelFont);
        marksPanel.add(englishLabel, gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        englishField = createField(String.valueOf(student.getEnglish()), valueFont);
        marksPanel.add(englishField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.NONE;
        JLabel historyLabel = createLabel("History", labelFont);
        marksPanel.add(historyLabel, gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        historyField = createField(String.valueOf(student.getHistory()), valueFont);
        marksPanel.add(historyField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.NONE;
        JLabel artLabel = createLabel("Art", labelFont);
        marksPanel.add(artLabel, gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        artField = createField(String.valueOf(student.getArt()), valueFont);
        marksPanel.add(artField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(24, 12, 8, 12);
        JLabel summaryTitle = new JLabel("Summary");
        summaryTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        summaryTitle.setForeground(new Color(33, 33, 33));
        marksPanel.add(summaryTitle, gbc);

        gbc.insets = new Insets(10, 12, 8, 12);
        gbc.gridy++;
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.NONE;
        marksPanel.add(createLabel("Total:", labelFont), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        totalLabel = createValueLabel(String.valueOf(student.getTotal()), valueFont);
        marksPanel.add(totalLabel, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.NONE;
        marksPanel.add(createLabel("Average:", labelFont), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        averageLabel = createValueLabel(String.format("%.1f", student.getAverage()), valueFont);
        marksPanel.add(averageLabel, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.NONE;
        marksPanel.add(createLabel("Grade:", labelFont), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gradeLabel = createValueLabel(student.getGrade(), valueFont);
        marksPanel.add(gradeLabel, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 16, 12));
        buttonPanel.setBackground(new Color(245, 245, 245));
        add(buttonPanel, BorderLayout.SOUTH);

        JButton saveButton = new JButton("💾 Save Marks");
        JButton closeButton = new JButton("Close");
        styleButton(saveButton, labelFont, new Color(76, 175, 80));
        styleButton(closeButton, labelFont, new Color(117, 117, 117));

        saveButton.addActionListener(e -> saveStudentDetails());
        closeButton.addActionListener(e -> dispose());

        buttonPanel.add(saveButton);
        buttonPanel.add(closeButton);
    }

    private void addInfoRow(JPanel panel, GridBagConstraints gbc, int row, String label, String value, Font labelFont, Font valueFont) {
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(createLabel(label, labelFont), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(createValueLabel(value, valueFont), gbc);
    }

    private JLabel createLabel(String text, Font font) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(font);
        return lbl;
    }

    private JLabel createValueLabel(String value, Font font) {
        JLabel lbl = new JLabel(value);
        lbl.setFont(font);
        lbl.setOpaque(true);
        lbl.setBackground(new Color(245, 245, 245));
        lbl.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
        return lbl;
    }

    private JTextField createField(String value, Font font) {
        JTextField field = new JTextField(value);
        field.setFont(font);
        field.setBorder(new LineBorder(new Color(200, 200, 200), 1));
        return field;
    }

    private void styleButton(JButton button, Font font, Color background) {
        button.setFont(font);
        button.setBackground(background);
        button.setForeground(Color.white);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
    }

    private void saveStudentDetails() {
        try {
            int math = parseMark(mathField.getText().trim(), "Math");
            int science = parseMark(scienceField.getText().trim(), "Science");
            int english = parseMark(englishField.getText().trim(), "English");
            int history = parseMark(historyField.getText().trim(), "History");
            int art = parseMark(artField.getText().trim(), "Art");

            student.setMath(math);
            student.setScience(science);
            student.setEnglish(english);
            student.setHistory(history);
            student.setArt(art);
            controller.updateStudent(student);

            totalLabel.setText(String.valueOf(student.getTotal()));
            averageLabel.setText(String.format("%.1f", student.getAverage()));
            gradeLabel.setText(student.getGrade());
            saved = true;
            JOptionPane.showMessageDialog(this, "✅ Student marks updated successfully.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private int parseMark(String value, String subject) throws Exception {
        if (value.isEmpty()) {
            return 0;
        }
        int mark;
        try {
            mark = Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new Exception(subject + " must be a number.");
        }
        if (mark < 0 || mark > 100) {
            throw new Exception(subject + " must be between 0 and 100.");
        }
        return mark;
    }

    public boolean isSaved() {
        return saved;
    }
}
