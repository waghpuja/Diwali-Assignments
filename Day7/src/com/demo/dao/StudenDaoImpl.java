package com.demo.dao;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.List;
import com.demo.beans.Student;

public class StudentDaoImpl implements StudentDao {

    @Override
    public void saveAllStudents(List<Student> students) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("students.dat"))) {
            oos.writeObject(students);
            System.out.println("Students saved successfully to file 'students.dat'");
        } catch (Exception e) {
            System.out.println("Error saving students: " + e.getMessage());
        }
    }
}
