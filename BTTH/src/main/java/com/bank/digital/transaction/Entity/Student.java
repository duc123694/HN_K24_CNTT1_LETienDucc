package com.bank.digital.transaction.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "students")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Student {
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    private String fullName;
    private String email;
    private Double gpa;

}
