package repository;

import domain.WarehouseItem;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WarehouseItemRepository implements Repository<WarehouseItem> {
    private final Map<Integer,WarehouseItem> items;

    public WarehouseItemRepository() {
        this.items = new HashMap<>();
    }


    @Override
    public List<WarehouseItem> findAll() {
        return List.copyOf(items.values());
    }

    @Override
    public void save(WarehouseItem item) {
        items.put(item.getId(), item);
    }

    @Override
    public void delete(WarehouseItem item) {
        this.items.remove(item.getId());
    }

    @Override
    public void deleteById(int id) {
        this.items.remove(id);
    }

    @Override
    public void getItemById(int id) {
        this.items.get(id);
    }
}
