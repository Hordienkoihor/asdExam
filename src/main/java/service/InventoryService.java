package service;

import domain.Batch;
import domain.WarehouseItem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import repository.Repository;

import java.util.List;

public class InventoryService {
    private final Repository<WarehouseItem> repo;
    private final Logger logger = LoggerFactory.getLogger(InventoryService.class);

    public InventoryService(Repository<WarehouseItem> repo) {
        this.repo = repo;
        logger.info("InventoryService instantiated");
    }

    public void addBatch(Batch<WarehouseItem> batch) {
        if (batch == null) {
            logger.error("batch is null");
            return;
        }

        batch.items().forEach(repo::save);
    }

    public void add(WarehouseItem item) {
        if (item == null) {
            logger.error("Cannot add null WarehouseItem");
            return;
        }

        repo.save(item);
    }


    public List<WarehouseItem> getWarehouseItems() {
        return repo.findAll();
    }


}
