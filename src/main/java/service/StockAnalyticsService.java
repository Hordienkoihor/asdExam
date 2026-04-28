package service;

import domain.WarehouseItem;
import repository.Repository;

import java.util.List;

public class StockAnalyticsService {
    private final Repository<WarehouseItem> repo;

    public StockAnalyticsService(Repository<WarehouseItem> repo) {
        this.repo = repo;
    }

    public long getProductCountById(double id) {
        return repo.findAll().stream()
                .filter(w -> w.getId() == id)
                .count();
    }

    public List<WarehouseItem> getWarehouseItemsShelfNumber(int shelfNumber) {
        return repo.findAll().stream()
                .filter(warehouseItem -> warehouseItem.getShelfNumber() == shelfNumber)
                .toList();
    }
}
