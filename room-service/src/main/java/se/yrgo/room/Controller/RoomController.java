package se.yrgo.room.Controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import se.yrgo.room.Dto.*;
import se.yrgo.room.Service.RoomService;


import java.util.List;

@RestController
@RequestMapping("/rooms")
public class RoomController {
    private final RoomService service;

    public RoomController(RoomService service) {
        this.service = service;
    }

    @GetMapping
    public List<RoomDto> list(@RequestParam(required = false) Integer minCapacity, @RequestParam(required = false) Long equipmentId) {
        return service.listRooms(minCapacity, equipmentId);
    }

    @GetMapping("/{id}")
    public RoomDto get(@PathVariable Long id) {
        return service.getRoom(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RoomDto create(@Valid @RequestBody RoomRequest request) {
        return service.saveRoom(null, request);
    }

    @PutMapping("/{id}")
    public RoomDto update(@PathVariable Long id, @Valid @RequestBody RoomRequest request) {
        return service.saveRoom(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.deleteRoom(id);
    }
}
