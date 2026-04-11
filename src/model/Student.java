package model;

public class Student {
    private int regNo;
    private String name;
    private int age;
    private String dob;
    private String phone;
    private String gmail;
    private String address;
    private int math;
    private int science;
    private int english;
    private int history;
    private int art;

    public Student(int regNo, String name, int age, String dob, String phone, String gmail, String address) {
        this(regNo, name, age, dob, phone, gmail, address, 0, 0, 0, 0, 0);
    }

    public Student(int regNo, String name, int age, String dob, String phone, String gmail, String address,
                   int math, int science, int english, int history, int art) {
        this.regNo = regNo;
        this.name = name;
        this.age = age;
        this.dob = dob;
        this.phone = phone;
        this.gmail = gmail;
        this.address = address;
        this.math = math;
        this.science = science;
        this.english = english;
        this.history = history;
        this.art = art;
    }

    public int getRegNo() {
        return regNo;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getDob() {
        return dob;
    }

    public String getPhone() {
        return phone;
    }

    public String getGmail() {
        return gmail;
    }

    public String getAddress() {
        return address;
    }

    public int getMath() {
        return math;
    }

    public void setMath(int math) {
        this.math = math;
    }

    public int getScience() {
        return science;
    }

    public void setScience(int science) {
        this.science = science;
    }

    public int getEnglish() {
        return english;
    }

    public void setEnglish(int english) {
        this.english = english;
    }

    public int getHistory() {
        return history;
    }

    public void setHistory(int history) {
        this.history = history;
    }

    public int getArt() {
        return art;
    }

    public void setArt(int art) {
        this.art = art;
    }

    public int getTotal() {
        return math + science + english + history + art;
    }

    public double getAverage() {
        return getTotal() / 5.0;
    }

    public String getGrade() {
        double average = getAverage();
        if (average >= 90) {
            return "A+";
        }
        if (average >= 80) {
            return "A";
        }
        if (average >= 70) {
            return "B";
        }
        if (average >= 60) {
            return "C";
        }
        if (average >= 50) {
            return "D";
        }
        return "F";
    }
}
