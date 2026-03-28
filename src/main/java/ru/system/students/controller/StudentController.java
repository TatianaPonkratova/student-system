package ru.system.students.controller;

import ru.system.students.dto.DeleteStudentDTO;
import ru.system.students.dto.GetStudentDTO;
import ru.system.students.dto.SaveStudentDTO;
import ru.system.students.model.Faculty;
import ru.system.students.service.StudentService;
import ru.system.students.service.impl.StudentServiceImpl;

import static ru.system.students.database.Database.FACULTIES;
import static ru.system.students.validation.StudentValidation.validateSeriesAndNumber;

public class StudentController {
    
    StudentService studentService = new StudentServiceImpl();
    public String getStudent(GetStudentDTO studentDTO){
      String validMessage = validateSeriesAndNumber(studentDTO.getNumber(), studentDTO.getSeries());
      if (validMessage == null) {
          return studentService.getStudent(studentDTO.getSeries(), studentDTO.getNumber());
      } else {
          return validMessage;
      }
    };
    
    public boolean deleteStudent(DeleteStudentDTO studentDTO){
        if (studentDTO.getSeries().length() !=4){
            return false;
        }
        if (studentDTO.getNumber().length() !=6){
            return false;
        }
        return studentService.deleteStudent(studentDTO.getSeries(), studentDTO.getNumber());
    };
    
    public boolean saveStudent(SaveStudentDTO saveStudentDTO){
        Faculty faculty = FACULTIES.stream()
                .filter(facValue -> facValue.getName().equals(saveStudentDTO.getFacultyName()))
                .findFirst()
                .orElse(null);
        if (faculty != null){
        return studentService.saveStudent(saveStudentDTO.getName(), saveStudentDTO.getLastName(),
                saveStudentDTO.getSeries(), saveStudentDTO.getNumber(), saveStudentDTO.getBirthDate(),
                saveStudentDTO.getBirthPlace(), faculty, saveStudentDTO.getPhoneNumber(),
                saveStudentDTO.getEMail(), saveStudentDTO.getAddress());
    } else
        return false;
    }
}
