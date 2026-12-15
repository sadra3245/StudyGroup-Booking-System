package se.yrgo.room.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.yrgo.room.Domain.Equipment;


public interface EquipmentRepository extends JpaRepository<Equipment, Long> {}
