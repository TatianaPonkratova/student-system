package ru.system.students.validation;

public class StudentValidation {
    public static String validateSeriesAndNumber (String series, String number) {
        if (series.length() != 4) {
            return "Введите корректную серию паспорта!";
        }
        if (number.length() != 6) {
            return "Введите корректный номер паспорта!";
        }
        return null;
    }
}
