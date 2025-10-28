package com.demo.beans;

import java.io.Serializable;

public class Student implements Serializable {
    private int rollno;
    private String sname;
    private String course;
    private double attendancePercentage;
    private double score;
    private String grade;

    public Student() {}

    public Student(int rollno, String sname, String course, double attendancePercentage, double score) {
        this.rollno = rollno;
        this.sname = sname;
        this.course = course;
        this.attendancePercentage = attendancePercentage;
        this.score = score;
    }

    public int getRollno() { return rollno; }
    public String getSname() { return sname; }
    public String getCourse() { return course; }
    public double getAttendancePercentage() { return attendancePercentage; }
    public double getScore() { return score; }
    public String getGrade() { return grade; }

    public void calculateGrade() {
        if (attendancePercentage < 60) {
            grade = "Not Eligible (Low Attendance)";
        } else if (score >= 85) {
            grade = "A";
        } else if (score >= 70) {
            grade = "B";
        } else if (score >= 50) {
            grade = "C";
        } else {
            grade = "Fail";
        }
    }

    @Override
    public String toString() {
        return "Student [RollNo=" + rollno + ", Name=" + sname + ", Course=" + course +
                ", Attendance=" + attendancePercentage + "%, Score=" + score + ", Grade=" + grade + "]";
    }
}
