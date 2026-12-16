package se.yrgo.room.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record NameRequest(@NotBlank(message = "Skriv ett namn") @Size(max = 255, message = "Namnet får ha högst 255 tecken") String name) {}
