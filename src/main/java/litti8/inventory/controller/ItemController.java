package litti8.inventory.controller;

import litti8.inventory.exception.ResourceNotFoundException;
import litti8.inventory.model.Item;
import litti8.inventory.service.ItemService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("inventory-app") // Base path for all endpoints in this controller
@CrossOrigin(value = "http://localhost:4200") // Allow CORS for Angular app running on localhost:4200
public class ItemController {

    private static final Logger logger = LoggerFactory.
            getLogger(ItemController.class);

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping("/items") // http://localhost:8080/inventory-app/items
    public List<Item> getAllItems() {
        List<Item> items = itemService.getAllItems();
        logger.info("Fetching all items from inventory");
        items.forEach((item) -> logger.info(item.toString()));
        return items;
    }

    @PostMapping("/items")
    public Item addItem(@RequestBody Item item) {
        logger.info("Adding new item: {}", item);
        return this.itemService.saveItem(item);
    }

    @GetMapping("/items/{id}")
    public ResponseEntity<Item> getItemById(@PathVariable int id) {
        Item item = itemService.getItemById(id);
        if (item != null) {
            logger.info("Item found: {}", item);
            return ResponseEntity.ok(item);
        } else {
            throw new ResourceNotFoundException("Item with id " + id + " not found");
        }
    }

    @PutMapping("/items/{id}")
    public ResponseEntity<Item> updateItem(
            @PathVariable int id,
            @RequestBody Item itemDetails) {
        Item updatedItem = this.itemService.getItemById(id);
        if (updatedItem != null) {
            updatedItem.setName(itemDetails.getName());
            updatedItem.setDescription(itemDetails.getDescription());
            updatedItem.setPrice(itemDetails.getPrice());
            updatedItem.setStock(itemDetails.getStock());

            // Save the updated item
            this.itemService.saveItem(updatedItem);

            logger.info("Item updated: {}", updatedItem);
            return ResponseEntity.ok(updatedItem);
        } else {
            throw new ResourceNotFoundException("Item with id " + id + " not found");
        }
    }

    @DeleteMapping("/items/{id}")
    public ResponseEntity<Map<String, Boolean>> deleteItem(@PathVariable int id) {
        Item itemToDelete = this.itemService.getItemById(id);
        if(itemToDelete == null){
            throw new ResourceNotFoundException("Item with id " + id + " not found");
        }

        this.itemService.deleteItem(itemToDelete);
        Map<String, Boolean> response = new HashMap<>();
        response.put("deleted", Boolean.TRUE);
        logger.info("Item with id {} deleted", id);
        return ResponseEntity.ok(response);

    }
}
