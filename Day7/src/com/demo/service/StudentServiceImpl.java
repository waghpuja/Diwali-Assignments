package com.demo.service;

import java.util.*;
import com.demo.beans.Student;
import com.demo.dao.StudentDao;
import com.demo.dao.StudentDaoImpl;
import com.demo.exception.LowAttendanceException;

public class StudentServiceImpl implements StudentService {
    private StudentDao studentDao = new StudentDaoImpl();

    @Override
    public List<Student> createStudents() throws LowAttendanceException {
        List<Student> students = new ArrayList<>();

        // Example data 
        students.add(new Student(1, "Amit", "DAC", 92, 88));
        students.add(new Student(2, "Riya", "DAC", 75, 80));
        students.add(new Student(3, "Karan", "DAC", 58, 76)); // low attendance
        students.add(new Student(4, "Neha", "DAC", 84, 69));
        students.add(new Student(5, "Rahul", "DAC", 97, 91));
        students.add(new Student(6, "Sneha", "DAC", 63, 72));
        students.add(new Student(7, "Manish", "DAC", 50, 45)); // low attendance
        students.add(new Student(8, "Priya", "DAC", 90, 95));
        students.add(new Student(9, "Deepak", "DAC", 87, 78));
        students.add(new Student(10, "Kavya", "DAC", 65, 54));

        // Check for attendance and calculate grade
        for (Student s : students) {
            if (s.getAttendancePercentage() < 60) {
                throw new LowAttendanceException(
                    "⚠️ Student " + s.getSname() + " has attendance below 60%."
                );
            }
            s.calculateGrade();
        }

        // Sort in decreasing order of attendance
        students.sort((a, b) -> Double.compare(b.getAttendancePercentage(), a.getAttendancePercentage()));
        return students;
    }

    @Override
    public void saveStudents(List<Student> students) {
        studentDao.saveAllStudents(students);
    }
}
