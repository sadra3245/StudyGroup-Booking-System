package se.yrgo.web.View;

import java.util.List;

public record RoomView(Long id, String name, int capacity, NamedItem building, List<NamedItem> equipment) {
    public record NamedItem(Long id, String name) {}
}
