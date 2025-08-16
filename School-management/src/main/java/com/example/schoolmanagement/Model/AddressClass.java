package com.example.schoolmanagement.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class AddressClass {

    @Id
    private Integer id;

    @NotEmpty(message = "area cannot be empty")
    @Size(min = 2, max = 50, message = "area must be between 2 and 50 characters")
    @Column(columnDefinition = "varchar(50) not null")
    private String area;

    @NotEmpty(message = "street cannot be empty")
    @Size(min = 2, max = 50, message = "street must be between 2 and 50 characters")
    @Column(columnDefinition = "varchar(50) not null")
    private String street;

    @NotNull(message = "buildingNumber cannot be null")
    @Positive(message = "buildingNumber must be a positive number")
    @Column(columnDefinition = "int not null")
    private  Integer buildingNumber;

    @OneToOne
    @MapsId
    @JsonIgnore
    private TeacherClass teacherClass;
}
