package com.code.interview.studentmanagementapi.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "student")
@Data
@AllArgsConstructor
@NoArgsConstructor
//@JsonIgnoreProperties("courses")
public class Student {
    private static final String US_PHONE_NUMBER_REGEX = "^(?:\\+?1[-.\\s]?)?\\(?\\d{3}\\)?[-.\\s]?\\d{3}[-.\\s]?\\d{4}$";
    // Columns

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;


    @NotBlank(message = "Name is required")
    @Column(name = "name")
    private String name ;

    @Email(message = "Must be a valid email")
    @NotBlank(message = "Email cannot be empty")
    @Column(name = "email")
    private String email ;

    @Pattern(regexp = US_PHONE_NUMBER_REGEX,message  = "Invalid phone number")
    @Column(name = "phone")
    private String phone ;


}
