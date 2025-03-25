package com.abc.inventory.service;

import com.abc.inventory.dto.InventoryDTO;
import com.abc.inventory.model.Inventory;
import com.abc.inventory.repo.InventoryRepo;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class InventoryService {

    @Autowired
    private InventoryRepo inventoryRepo;

    @Autowired
    private ModelMapper modelMapper;

    public List<InventoryDTO> getAllInventories() {
        List<Inventory> inventoryList = inventoryRepo.findAll();
        return modelMapper.map(inventoryList, new TypeToken<List<InventoryDTO>>(){}.getType());
    }

    public InventoryDTO saveInventory(InventoryDTO inventoryDTO) {
        inventoryRepo.save(modelMapper.map(inventoryDTO, Inventory.class));
        return inventoryDTO;
    }

    public InventoryDTO updateInventory(InventoryDTO inventoryDTO) {
        inventoryRepo.save(modelMapper.map(inventoryDTO, Inventory.class));
        return inventoryDTO;
    }

    public String deleteInventory(Integer id) {
//        inventoryRepo.delete(modelMapper.map(inventoryDTO, Inventory.class));
        inventoryRepo.deleteById(id);
        return "Item has been deleted";
    }

    public InventoryDTO getItemById(Integer id) {
        Inventory inventory = inventoryRepo.getItemById(id);
        return modelMapper.map(inventory, InventoryDTO.class);
    }

}
