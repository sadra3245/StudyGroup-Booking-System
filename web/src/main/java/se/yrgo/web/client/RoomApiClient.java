package se.yrgo.web.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import se.yrgo.web.View.RoomView;

import java.util.List;

@Service
public class RoomApiClient {
    private final RestClient restClient;

    public RoomApiClient(@Value("${services.room.url:http://localhost:8082}") String roomUrl) {
        this.restClient = RestClient.create(roomUrl);
    }

    public List<RoomView> getRooms(Integer minCapacity, Long equipmentId) {
        return restClient.get().uri(uri -> {
            uri.path("/rooms");
            if (minCapacity != null) {
                uri.queryParam("minCapacity", minCapacity);
            }
            if (equipmentId != null) {
                uri.queryParam("equipmentId", equipmentId);
            }
            return uri.build();
        }).retrieve().body(new ParameterizedTypeReference<List<RoomView>>() {});
    }

    public List<RoomView.NamedItem> getEquipment() {
        return restClient.get().uri("/equipment").retrieve()
                .body(new ParameterizedTypeReference<List<RoomView.NamedItem>>() {});
    }


}
