package se.yrgo.web.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClientException;
import se.yrgo.web.client.RoomApiClient;

@Controller
public class RoomPageController {
    private final RoomApiClient roomApiClient;

    public RoomPageController(RoomApiClient roomApiClient) {
        this.roomApiClient = roomApiClient;
    }

    @GetMapping("/rooms")
    public String rooms(@RequestParam(required = false) Integer minCapacity,
                        @RequestParam(required = false) Long equipmentId, Model model) {
        model.addAttribute("minCapacity", minCapacity);
        model.addAttribute("equipmentId", equipmentId);
        try {
            model.addAttribute("rooms", roomApiClient.getRooms(minCapacity, equipmentId));
            model.addAttribute("equipmentOptions", roomApiClient.getEquipment());
        } catch (RestClientException e) {
            model.addAttribute("roomError", "Could not load rooms. Make sure room-service is running.");
        }
        return "rooms";
    }
}
