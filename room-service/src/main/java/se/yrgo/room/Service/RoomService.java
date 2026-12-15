package se.yrgo.room.Service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import se.yrgo.room.Domain.*;
import se.yrgo.room.Dto.*;
import se.yrgo.room.Repository.*;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class RoomService {
    private final RoomRepository rooms;
    private final BuildingRepository buildings;
    private final EquipmentRepository equipment;

    public RoomService(RoomRepository rooms, BuildingRepository buildings, EquipmentRepository equipment) {
        this.rooms = rooms;
        this.buildings = buildings;
        this.equipment = equipment;
    }

    public List<RoomDto> listRooms(Integer minCapacity, Long equipmentId) {
        return rooms.findAllByOrderByIdAsc().stream()
                .filter(room -> minCapacity == null || room.getCapacity() >= minCapacity)
                .filter(room -> equipmentId == null || room.getEquipment().stream()
                        .anyMatch(item -> item.getId().equals(equipmentId)))
                .map(this::toDto)
                .toList();
    }

    public RoomDto getRoom(Long id) {
        return toDto(findRoom(id));
    }

    public RoomDto saveRoom(Long id, RoomRequest request) {
        Room room = id == null ? new Room() : findRoom(id);
        // Hämtar byggnad och utrustning innan vi sparar
        Building building = getBuilding(request.buildingId());
        Set<Equipment> items = new HashSet<>();
        if (request.equipmentIds() != null) {
            for (Long equipmentId : request.equipmentIds()) {
                items.add(getEquipment(equipmentId));
            }
        }
        room.setName(request.name().trim());
        room.setCapacity(request.capacity());
        room.setBuilding(building);
        room.setEquipment(items);
        return toDto(rooms.save(room));
    }

    public void deleteRoom(Long id) { rooms.delete(findRoom(id)); }

    private Room findRoom(Long id) {
        return rooms.findById(id).orElseThrow(() -> notFound("Rummet"));
    }

    // Skickar bara de uppgifter om rummet användaren behöver
    private RoomDto toDto(Room room) {
        Building building = room.getBuilding();
        List<RoomDto.NamedItem> items = room.getEquipment().stream()
                .sorted(Comparator.comparing(Equipment::getId))
                .map(item -> new RoomDto.NamedItem(item.getId(), item.getName())).toList();
        return new RoomDto(room.getId(), room.getName(), room.getCapacity(),
                new RoomDto.NamedItem(building.getId(), building.getName()), items);
    }

    public List<Building> listBuildings() { return buildings.findAll(); }

    public Building getBuilding(Long id) {
        return buildings.findById(id).orElseThrow(() -> notFound("Byggnaden"));
    }

    public Building saveBuilding(Long id, String name) {
        Building building = id == null ? new Building(name.trim()) : getBuilding(id);
        building.setName(name.trim());
        return buildings.save(building);
    }

    public void deleteBuilding(Long id) {
        Building building = getBuilding(id);
        if (rooms.existsByBuildingId(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Byggnaden har fortfarande rum");
        }
        buildings.delete(building);
    }

    public List<Equipment> listEquipment() { return equipment.findAll(); }

    public Equipment getEquipment(Long id) {
        return equipment.findById(id).orElseThrow(() -> notFound("Utrustningen"));
    }

    public Equipment saveEquipment(Long id, String name) {
        Equipment item = id == null ? new Equipment(name.trim()) : getEquipment(id);
        item.setName(name.trim());
        return equipment.save(item);
    }

    public void deleteEquipment(Long id) {
        Equipment item = getEquipment(id);
        if (rooms.existsByEquipment_Id(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Utrustningen används fortfarande i ett rum");
        }
        equipment.delete(item);
    }

    private ResponseStatusException notFound(String type) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, type + " finns inte");
    }
}
