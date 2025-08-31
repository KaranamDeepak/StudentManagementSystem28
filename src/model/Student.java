package model;

public class Student {
    private int regNo;
    private String name;
    private int age;
    private String dob;
    private String phone;
    private String gmail;
    private String address;

    public Student(int regNo, String name, int age, String dob, String phone, String gmail, String address) {
        this.regNo = regNo;
        this.name = name;
        this.age = age;
        this.dob = dob;
        this.phone = phone;
        this.gmail = gmail;
        this.address = address;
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
}
