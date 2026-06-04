package com.example.babynames;
public class Baby {
    private int year;
    private String gender;
    private String day;
    private String Info;

    public Baby(int year, String gender, String day,String Info) {
        this.year = year;
        this.gender = gender;
        this.day = day;
        this.Info=Info;
    }

    public int getYear() { return year; }
    public String getGender() { return gender; }
    public String getDay() { return day; }
    public String getInfo() { return Info; }
}
