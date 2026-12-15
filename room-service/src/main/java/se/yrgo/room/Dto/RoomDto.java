package se.yrgo.room.Dto;

import java.util.List;

public record RoomDto(Long id, String name, int capacity, NamedItem building, List<NamedItem> equipment) {
    public record NamedItem(Long id, String name) {}
}
