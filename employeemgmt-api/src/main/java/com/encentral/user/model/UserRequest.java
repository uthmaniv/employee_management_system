package com.encentral.user.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {
    @NotNull
    @Email(message = "Enter valid email")
    public String email;
    @NotNull
    public String firstName;
    @NotNull
    public String lastName;

}
