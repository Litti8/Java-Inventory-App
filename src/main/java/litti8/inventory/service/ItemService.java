package litti8.inventory.service;

import litti8.inventory.model.Item;
import litti8.inventory.repository.ItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ItemService implements  IItemService {

    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public List<Item> getAllItems() {
        return this.itemRepository.findAll();
    }

    @Override
    public Item getItemById(Integer itemId) {
        return this.itemRepository.findById(itemId).orElse(null);
    }

    @Override
    @Transactional
    public Item saveItem(Item item) {
        return this.itemRepository.save(item);
    }

    @Override
    @Transactional
    public void deleteItem(Item item) {
        this.itemRepository.delete(item);
    }
}
