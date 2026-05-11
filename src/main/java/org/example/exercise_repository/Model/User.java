package org.example.exercise_repository.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example.exercise_repository.Repository.UserRepository;

@Data
@AllArgsConstructor
@Entity
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "varchar(20) not null")
    @NotEmpty(message = "name must not be empty")
    @Size(min = 5, message = "name length must be more than 4")
    private String name;

    @Column(columnDefinition = "varchar(20) not null")
    @NotEmpty(message = "user name must not be empty")
    @Size(min = 5, message = "user name length must be more than 4")
    private String userName;

    @Column(columnDefinition = "varchar(30) not null")
    @NotEmpty(message = "password must not be empty")
    private String password;

    @Column(columnDefinition = "varchar(30) not null unique")
    @Email(message = "Email is invalid")
    private String email;

    @Column(columnDefinition = "varchar(20) not null")
    @NotEmpty(message = "role must not be empty")
    @Pattern(regexp = "^(user|admin)$", message = "role can only be eather 'admin' or 'user' ")
    private String role;

    @Column(columnDefinition = "int not null")
    @NotNull(message = "age must not be empty")
    @Positive(message = "age length can only be more than 0")
    private Integer age;

}
