package litti8.inventory.service;

import litti8.inventory.model.Item;

import java.util.List;

public interface IItemService {

    List<Item> getAllItems();

    Item getItemById(Integer itemId);

    Item saveItem(Item item);

    void deleteItem(Item item);
}
