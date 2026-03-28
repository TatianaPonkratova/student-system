package ru.system.students.service.impl;

import ru.system.students.model.Faculty;
import ru.system.students.model.Passport;
import ru.system.students.model.Student;
import ru.system.students.service.StudentService;

import java.time.LocalDate;

import static ru.system.students.database.Database.FACULTIES;
import static ru.system.students.database.Database.STUDENTS;

public class StudentServiceImpl implements StudentService {
    @Override
    public String getStudent(String series, String number) {

        Passport passport = STUDENTS.keySet()
                .stream()
                .filter(student -> student.getSeries().equals(series) && student.getNumber().equals(number))
                .findFirst()
                .orElse(null);
        if (passport == null) {
            return "Студента с этими паспортными данными в системе нет!";
        }
        return STUDENTS.get(passport).toString();
    }


    @Override
    public boolean deleteStudent(String series, String number) {
        Passport passport = STUDENTS.keySet()
                .stream()
                .filter(student-> student.getSeries().equals(series)&&student.getNumber().equals(number))
                .findFirst()
                .orElse(null);
        if (passport == null){
            return  false;
        } else {
            STUDENTS.remove(passport);
            return true;
        }
    }

    @Override
    public boolean saveStudent(String name, String lastName, String series, String number, LocalDate birthDate,
                               String birthPlace, Faculty faculty, String phoneNumber, String eMail, String address) {

        Passport passport = new Passport(name, lastName, birthDate, birthPlace, series, number);

        Student student = new Student(phoneNumber, eMail, address, faculty);
        STUDENTS.put(passport, student);
        return true;
    }
}
