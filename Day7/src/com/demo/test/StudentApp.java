package com.demo.test;

import java.util.List;
import com.demo.beans.Student;
import com.demo.exception.LowAttendanceException;
import com.demo.service.StudentService;
import com.demo.service.StudentServiceImpl;

public class StudentApp {
    public static void main(String[] args) {
        StudentService service = new StudentServiceImpl();

        try {
            List<Student> students = service.createStudents();

            System.out.println("---- Students in decreasing order of Attendance ----");
            for (Student s : students) {
                System.out.println(s);
            }

            // Save to file
            service.saveStudents(students);

        } catch (LowAttendanceException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
