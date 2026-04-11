package controller;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.Student;

public class StudentController {
    private static final String CSV_FILE = "students.csv";
    private final List<Student> students = new ArrayList<>();

    public StudentController() {
        loadFromCsv();
    }

    public void addStudent(Student s) {
        students.add(s);
        saveToCsv();
    }

    public void updateStudent(Student student) {
        saveToCsv();
    }

    public boolean removeStudent(int regNo) {
        for (Student s : students) {
            if (s.getRegNo() == regNo) {
                students.remove(s);
                saveToCsv();
                return true;
            }
        }
        return false;
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public Student getStudentByRegNo(int regNo) {
        for (Student s : students) {
            if (s.getRegNo() == regNo) {
                return s;
            }
        }
        return null;
    }

    public List<Student> searchByName(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getAllStudents();
        }
        String lowerQuery = query.trim().toLowerCase();
        List<Student> results = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(lowerQuery)) {
                results.add(s);
            }
        }
        return results;
    }

    public List<Student> searchById(int regNo) {
        Student student = getStudentByRegNo(regNo);
        if (student == null) {
            return Collections.emptyList();
        }
        return Collections.singletonList(student);
    }

    private void loadFromCsv() {
        Path path = Paths.get(CSV_FILE);
        if (!Files.exists(path)) {
            return;
        }

        try {
            List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
            for (int i = 1; i < lines.size(); i++) {
                String line = lines.get(i);
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] fields = parseCsvLine(line);
                if (fields.length < 12) {
                    continue;
                }
                try {
                    int regNo = Integer.parseInt(fields[0]);
                    String name = fields[1];
                    int age = Integer.parseInt(fields[2]);
                    String dob = fields[3];
                    String phone = fields[4];
                    String gmail = fields[5];
                    String address = fields[6];
                    int math = Integer.parseInt(fields[7]);
                    int science = Integer.parseInt(fields[8]);
                    int english = Integer.parseInt(fields[9]);
                    int history = Integer.parseInt(fields[10]);
                    int art = Integer.parseInt(fields[11]);
                    students.add(new Student(regNo, name, age, dob, phone, gmail, address, math, science, english, history, art));
                } catch (NumberFormatException ignored) {
                }
            }
        } catch (IOException ignored) {
        }
    }

    private void saveToCsv() {
        Path path = Paths.get(CSV_FILE);
        List<String> lines = new ArrayList<>();
        lines.add("RegNo,Name,Age,DOB,Phone,Gmail,Address,Math,Science,English,History,Art");
        for (Student s : students) {
            lines.add(String.join(",",
                    escapeCsv(String.valueOf(s.getRegNo())),
                    escapeCsv(s.getName()),
                    escapeCsv(String.valueOf(s.getAge())),
                    escapeCsv(s.getDob()),
                    escapeCsv(s.getPhone()),
                    escapeCsv(s.getGmail()),
                    escapeCsv(s.getAddress()),
                    escapeCsv(String.valueOf(s.getMath())),
                    escapeCsv(String.valueOf(s.getScience())),
                    escapeCsv(String.valueOf(s.getEnglish())),
                    escapeCsv(String.valueOf(s.getHistory())),
                    escapeCsv(String.valueOf(s.getArt()))
            ));
        }

        try {
            Files.write(path, lines, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException ignored) {
        }
    }

    private String escapeCsv(String value) {
        if (value == null) {
            return "";
        }
        String escaped = value.replace("\"", "\"\"");
        if (escaped.contains(",") || escaped.contains("\"") || escaped.contains("\n") || escaped.contains("\r")) {
            return "\"" + escaped + "\"";
        }
        return escaped;
    }

    private String[] parseCsvLine(String line) {
        List<String> values = new ArrayList<>();
        StringBuilder builder = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (inQuotes) {
                if (c == '"') {
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                        builder.append('"');
                        i++;
                    } else {
                        inQuotes = false;
                    }
                } else {
                    builder.append(c);
                }
            } else if (c == '"') {
                inQuotes = true;
            } else if (c == ',') {
                values.add(builder.toString());
                builder.setLength(0);
            } else {
                builder.append(c);
            }
        }
        values.add(builder.toString());
        return values.toArray(new String[0]);
    }
}
