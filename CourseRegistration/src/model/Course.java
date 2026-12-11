package model;

public class Course {
    private int id;
    private String code;
    private String title;
    private int creditHours;
    private String instructor;
    private int capacity;

    public Course(int id, String code, String title, int creditHours, String instructor, int capacity) {
        this.id = id;
        this.code = code;
        this.title = title;
        this.creditHours = creditHours;
        this.instructor = instructor;
        this.capacity = capacity;
    }

    public int getId() { return id; }
    public String getCode() { return code; }
    public String getTitle() { return title; }
    public int getCreditHours() { return creditHours; }
    public String getInstructor() { return instructor; }
    public int getCapacity() { return capacity; }

    @Override
    public String toString() {
        return code + " - " + title;
    }
}