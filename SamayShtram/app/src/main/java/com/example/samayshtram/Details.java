package com.example.samayshtram;
public class Details {
    String name;
    String activity;
    String date;
    String time;
    public Details()
    {

    }
    public Details(String name, String activity, String date, String time) {
        this.name = name;
        this.activity = activity;
        this.date = date;
        this.time = time;
    }

    public String getName() {
        return name;
    }

    public String getActivity() {
        return activity;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }
}
