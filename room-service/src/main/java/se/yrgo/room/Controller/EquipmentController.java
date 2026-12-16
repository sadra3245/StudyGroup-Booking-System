package se.yrgo.room.Controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import se.yrgo.room.Dto.*;
import se.yrgo.room.Service.RoomService;
import se.yrgo.room.Domain.Equipment;

import java.util.List;

@RestController
@RequestMapping("/equipment")
public class EquipmentController {
    private final RoomService service;

    public EquipmentController(RoomService service) {
        this.service = service;
    }

    @GetMapping
    public List<Equipment> list() {
        return service.listEquipment();
    }

    @GetMapping("/{id}")
    public Equipment get(@PathVariable Long id) {
        return service.getEquipment(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Equipment create(@Valid @RequestBody NameRequest request) {
        return service.saveEquipment(null, request.name());
    }

    @PutMapping("/{id}")
    public Equipment update(@PathVariable Long id, @Valid @RequestBody NameRequest request) {
        return service.saveEquipment(id, request.name());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.deleteEquipment(id);
    }
}
