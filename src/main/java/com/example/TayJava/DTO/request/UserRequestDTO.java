package com.example.TayJava.DTO.request;

import com.example.TayJava.util.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import static com.example.TayJava.util.Gender.*;

public class UserRequestDTO implements Serializable {
    @NotBlank(message = "Name not blank")
    private String firstName;
    private String lastName;
//    @Pattern(regexp = "^\\d{10}$", message = "phone invalid format")
    @PhoneNumber
    private String phone;
    private String email;
    @NotNull(message = "dateOfBirth must be not null")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "MM/dd/yyyy")
    private Date dateOfBirth;
    @NotEmpty
    private List<String>permission;
    @EnumPattern(name = "status",regexp = "ACTIVE|INACTIVE|NONE")
    private UserStatus status;
    @GenderSubset(anyOf = {MALE,FEMALE,OTHER})
    private Gender gender;
    public UserRequestDTO(String firstName, String lastName, String phone, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.email = email;

    }
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public Gender getGender() {
        return gender;
    }

    public String getEmail() {
        return email;
    }
    public String toString()
    {
        return this.firstName + " " + this.lastName + " " + this.phone + " " + this.email + " " + this.dateOfBirth + " " + this.permission;
    }

    public List<String> getPermission() {
        return permission;
    }

    public UserStatus getStatus() {
        return status;
    }
}
