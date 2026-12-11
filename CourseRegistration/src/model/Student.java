package model;

public class Student {
    private int id;
    private String name;
    private String email;
    private String phone;
    private String major;

    public Student(int id, String name, String email, String phone, String major) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.major = major;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getMajor() { return major; }
        @Override
    public String toString() {
        return id + " - " + name;
    }
}