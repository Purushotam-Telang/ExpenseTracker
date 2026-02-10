package com.purushotam.ExpenseTracker.Entities;

import com.purushotam.ExpenseTracker.Annotations.UserPasswordValidation;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Builder
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "user")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @SequenceGenerator(name = "users_seq_gen",sequenceName = "user_seq", initialValue = 1,allocationSize = 1)
    Long userId;

    String userName;

    @Email
    String userEmail;

    @UserPasswordValidation
    String userPassword;

    @CreationTimestamp
    LocalDateTime userCreatedDate;

    @Builder.Default
    Boolean userIsActive = true;

    @PrePersist
    public void setDefaultValues() {
        if (userIsActive == null) {
            userIsActive = true;
        }
    }

}
