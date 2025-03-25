package com.abc.inventory.controller;

import com.abc.inventory.dto.InventoryDTO;
import com.abc.inventory.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping(value = "/api/v1/")
public class InventoryController {
    @Autowired
    private InventoryService inventoryService;

    @GetMapping("/getinventories")
    public List<InventoryDTO> getInventories() {
        return inventoryService.getAllInventories();
    }

    @GetMapping("/inventory/{inventoryId}")
    public InventoryDTO getItemById(@PathVariable Integer inventoryId) {
        return inventoryService.getItemById(inventoryId);
    }

    @PostMapping("/addinventory")
    public InventoryDTO saveInventory(@RequestBody InventoryDTO inventoryDTO) {
        return inventoryService.saveInventory(inventoryDTO);
    }

    @PutMapping("/updateinventory")
    public InventoryDTO updateInventory(@RequestBody InventoryDTO inventoryDTO) {
        return inventoryService.updateInventory(inventoryDTO);
    }

    @DeleteMapping("/deleteinventory/{inventoryId}")
    public String deleteInventory(@PathVariable Integer inventoryId) {
        return inventoryService.deleteInventory(inventoryId);
    }
}


