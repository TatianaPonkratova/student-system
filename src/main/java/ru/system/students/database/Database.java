package ru.system.students.database;

import ru.system.students.model.Faculty;
import ru.system.students.model.Passport;
import ru.system.students.model.Student;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Database {
    public final static  Map<Passport, Student> STUDENTS =  new HashMap<>();
    public final static List<Faculty> FACULTIES =
            List.of(new Faculty("Математический", "+74912363649", "math@mail.ru"),
                    new Faculty( "Физический", "+74912830549", "fiz@mail.ru"),
                    new Faculty( "Экономический", "+74912838503", "economy@mail.ru"));

}
