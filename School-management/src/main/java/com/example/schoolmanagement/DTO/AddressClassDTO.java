package com.example.schoolmanagement.DTO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
public class AddressClassDTO {


    private Integer teacherId;

    @NotEmpty(message = "area cannot be empty")
    @Size(min = 2, max = 50, message = "area must be between 2 and 50 characters")
    private String area;

    @NotEmpty(message = "street cannot be empty")
    @Size(min = 2, max = 50, message = "street must be between 2 and 50 characters")
    private String street;

    @NotNull(message = "buildingNumber cannot be null")
    @Positive(message = "buildingNumber must be a positive number")
    private  Integer buildingNumber;

}
