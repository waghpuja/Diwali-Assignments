package com.demo.service;

import java.util.List;
import com.demo.beans.Student;
import com.demo.exception.LowAttendanceException;

public interface StudentService {
    List<Student> createStudents() throws LowAttendanceException;
    void saveStudents(List<Student> students);
}
