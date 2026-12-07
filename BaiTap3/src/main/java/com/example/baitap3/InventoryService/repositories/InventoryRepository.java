package com.example.baitap3.InventoryService.repositories;

import com.example.baitap3.InventoryService.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
}
