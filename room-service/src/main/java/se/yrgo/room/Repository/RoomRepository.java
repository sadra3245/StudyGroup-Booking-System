package se.yrgo.room.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.yrgo.room.Domain.Room;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    boolean existsByBuildingId(Long id);
    boolean existsByEquipment_Id(Long id);
    List<Room> findAllByOrderByIdAsc();
}
