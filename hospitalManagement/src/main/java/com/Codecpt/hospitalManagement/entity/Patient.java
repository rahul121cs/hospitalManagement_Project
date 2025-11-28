package com.Codecpt.hospitalManagement.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Entity
//@ToString  // this is 2nd way to create ToString method
@Getter
@Setter
@Table(
    name ="patient_tbl",  // change table name
    uniqueConstraints={
            @UniqueConstraint(name="unique_patient_email",columnNames = {"email"}),
    @UniqueConstraint(name = "unique_patient_name_birthdate",columnNames = {"name","birthdate"})

    },
        indexes = {
            @Index(name = "idx_patient_birth_date",columnList = "birthdate , email")
        }
            )
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;

    @ToString.Exclude  // this is not show in output birthdate
    private LocalDate birthdate;
    private String email;
    private String gender;


    // ist way to create ToString method
    public String toString(){
        return "Patient{"+
                "id="  + id +
                "name=" + name+
                "birthdate= "+birthdate+
                "email= "+email+
                "gender= "+gender
                +'}';
    }

}
