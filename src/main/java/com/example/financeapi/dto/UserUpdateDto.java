package com.example.financeapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserUpdateDto {

    @Size(min = 2, max = 255, message = "Ism 2 dan 255 belgigacha bo'lishi kerak")
    private String fullName;

    @Email(message = "Email formati noto'g'ri")
    private String email;
}