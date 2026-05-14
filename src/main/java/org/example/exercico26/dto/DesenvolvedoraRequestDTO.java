package org.example.exercico26.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DesenvolvedoraRequestDTO(
 @NotBlank(message = "Preencha o nome")
 String nome,
 @NotBlank(message = "Preencha o pais da desenvolvedora")
 String pais,
 @NotNull
 Integer anoFundacao
) {
}
