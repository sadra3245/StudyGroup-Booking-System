package se.yrgo.room.Dto;

import jakarta.validation.constraints.*;
import java.util.Set;

public record RoomRequest(
        @NotBlank(message = "Skriv ett rumsnamn") @Size(max = 255, message = "Namnet får ha högst 255 tecken") String name,
        @Positive(message = "Rummet måste ha minst en plats") int capacity,
        @NotNull(message = "Välj en byggnad") @Positive Long buildingId,
        Set<@NotNull @Positive Long> equipmentIds) {}
