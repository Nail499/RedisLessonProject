package com.ltc.redislessonproject.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StudentRequestDTO {
    @NotBlank(message = "mutleq daxil edilmelidir.")
    String name;

    @Positive(message = "daxil olunan reqem musbet olmalidir")
    Double score;
}
