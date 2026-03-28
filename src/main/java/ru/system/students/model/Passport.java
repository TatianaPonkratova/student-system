package ru.system.students.model;

import lombok.*;

import java.time.LocalDate;
import java.util.Objects;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Passport {
    private String name;
    private String lastName;
    private LocalDate birthDate;
    private String birthPlace;
    private String series;
    private String number;


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Passport passport = (Passport) o;
        return Objects.equals(getName(), passport.getName()) && Objects.equals(getLastName(), passport.getLastName())
                && Objects.equals(getBirthDate(), passport.getBirthDate()) && Objects.equals(getBirthPlace(),
                passport.getBirthPlace()) && Objects.equals(getSeries(), passport.getSeries())
                && Objects.equals(getNumber(), passport.getNumber());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getLastName(), getBirthDate(), getBirthPlace(), getSeries(), getNumber());
    }
}
