package com.sandeep.bank_management.dto;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Employeedto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
}
