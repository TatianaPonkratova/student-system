package ru.system.students.service;

import ru.system.students.model.Faculty;
import ru.system.students.model.Student;

import java.time.LocalDate;

public interface StudentService {
    String getStudent (String series, String number);
    boolean deleteStudent (String series, String number);
    boolean saveStudent(String name, String lastName, String series, String number, LocalDate birthDate,
                        String birthPlace, Faculty facultyName, String phoneNumber, String eMail, String address);

}
