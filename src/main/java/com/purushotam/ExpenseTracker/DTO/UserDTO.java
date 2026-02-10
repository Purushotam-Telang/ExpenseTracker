package com.purushotam.ExpenseTracker.DTO;

import com.purushotam.ExpenseTracker.Annotations.UserPasswordValidation;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;


import java.time.LocalDateTime;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserDTO {

    Long userId;

    @NotBlank
    @Size(min = 3,max = 20)
    String userName;

    @NotBlank
    @Email
    @Column(unique = true)
    String userEmail;

    @UserPasswordValidation
    String userPassword;

    @Builder.Default
    Boolean userIsActive = true;


    LocalDateTime userCreatedDate;
}
