package com.example.schoolmanagement.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class TeacherClass {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    @Column(columnDefinition = "varchar(50) not null")
    private String name;

    @NotNull(message = "Age cannot be null")
    @Positive(message = "Age must be a positive number")
    @Column(columnDefinition = "int not null")
    private Integer age;

    @NotEmpty(message = "Email cannot be empty")
    @Email(message = "Email should be valid")
    @Size(min = 5, max = 100, message = "Email must be between 5 and 100 characters")
    @Column(columnDefinition = "varchar(100) not null unique")
    private String email;

    @NotNull(message = "Salary cannot be null")
    @Positive(message = "Salary must be a positive number")
    @Column(columnDefinition = "double not null")
    private Double salary;


    @OneToOne(cascade = CascadeType.ALL, mappedBy = "teacherClass")
    @PrimaryKeyJoinColumn
    private AddressClass addressClass;
}
