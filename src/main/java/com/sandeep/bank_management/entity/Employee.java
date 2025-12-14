package com.sandeep.bank_management.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "Employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    private Long id;

    @Column(name="First_Name")
    private String firstName;

    @Column(name="last_Name")
    private String lastName;

    @Column(name="Email_Id", nullable = false, unique = true)
    private String email;

}
