package model;

public class CourseStat {
    private String code;
    private String title;
    private int capacity;
    private int registered;

    public CourseStat(String code, String title, int capacity, int registered) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.registered = registered;
    }

    public String getCode() { return code; }
    public String getTitle() { return title; }
    public int getCapacity() { return capacity; }
    public int getRegistered() { return registered; }
    public int getAvailable() { return capacity - registered; }
}