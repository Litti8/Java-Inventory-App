package litti8.inventory.controller;

import litti8.inventory.model.Item;
import litti8.inventory.service.ItemService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
}
