package se.yrgo.room.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.yrgo.room.Domain.Building;


public interface BuildingRepository extends JpaRepository<Building, Long> {}
