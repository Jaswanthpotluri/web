package com.example.web;

public class Data {
    private String name;
    private int id;
    private int code;

    // Required by Jackson to convert incoming JSON into a Java object
    public Data() {}

    public Data(String name, int id, int code) {
        this.name = name;
        this.id = id;
        this.code = code;
    }

    // Getters & Setters required by Jackson to read/write JSON fields
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCode() { return code; }
    public void setCode(int code) { this.code = code; }
}