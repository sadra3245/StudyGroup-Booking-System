package se.yrgo.room.Controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import se.yrgo.room.Dto.*;
import se.yrgo.room.Service.RoomService;
import se.yrgo.room.Domain.Building;

import java.util.List;

@RestController
@RequestMapping("/buildings")
public class BuildingController {
    private final RoomService service;

    public BuildingController(RoomService service) {
        this.service = service;
    }

    @GetMapping
    public List<Building> list() {
        return service.listBuildings();
    }

    @GetMapping("/{id}")
    public Building get(@PathVariable Long id) {
        return service.getBuilding(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Building create(@Valid @RequestBody NameRequest request) {
        return service.saveBuilding(null, request.name());
    }

    @PutMapping("/{id}")
    public Building update(@PathVariable Long id, @Valid @RequestBody NameRequest request) {
        return service.saveBuilding(id, request.name());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.deleteBuilding(id);
    }
}
