package krs;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Course {
    private String code;
    private String name;
    private int sks;

    public Course(String code, String name, int sks) {
        this.code = code;
        this.name = name;
        this.sks = sks;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public int getSks() { return sks; }
}