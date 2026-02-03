package com.example.RESTAPIs.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import jakarta.validation.constraints.Email;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddStudentRequestDto {

    @NotBlank(message = "Name is Required")
    @Size(min = 3, max = 40, message = "Name should be length of 3 to 40 characters")
    private String name;

    @Email
    @NotBlank(message = "Email is Required")
    private String email;
}
