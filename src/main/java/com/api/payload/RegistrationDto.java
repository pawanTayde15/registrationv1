package com.api.payload;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonPropertyOrder({"id", "name", "email", "mobile"})
public class RegistrationDto {

    @NotEmpty
    @Size(min=2, message = "minimum should be 2 letters")
    private String name;
    @Email
    private String email;

    @Size(min = 10, max = 10, message = "should be 10 digits")
    private String mobile;



}