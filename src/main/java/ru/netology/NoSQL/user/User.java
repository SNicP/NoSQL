package ru.netology.NoSQL.user;

import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "users")
public class User {
    @Id
    private String id;

    @NotBlank(message = "Указание имени обязательно!")
    @Size(min = 2, max = 50, message = "Имя должно содержать от 2 до 50 символов!")
    private String name;

    @NotBlank(message = "Указание адреса электронной почты обязательно!")
    @Email(message = "Укажите корректный адрес электронной почты!")
    private String email;

    @Min(value = 0, message = "Возраст не может быть меньше нуля!")
    @Max(value = 150, message = "Возраст не может быть больше 150 лет!")
    private int age;
}
