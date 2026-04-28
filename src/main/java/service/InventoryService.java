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

    public boolean addBatch(Batch<WarehouseItem> batch) {
        if (batch == null) {
            logger.error("batch is null");
            return false;
        }

        if (batch.items().size() > 100) {
            logger.error("batch is too many items");
            return false;
        }

        batch.items().forEach(repo::save);
        logger.info("batch saved");
        return true;
    }

    public boolean add(WarehouseItem item) {
        if (item == null) {
            logger.error("Cannot add null WarehouseItem");
            return false;
        }

        repo.save(item);
        logger.info("WarehouseItem with id: {} added", item.getId());
        return true;
    }

    public boolean delete(WarehouseItem item) {
        if (item == null) {
            logger.error("Cannot delete null WarehouseItem");
            return false;
        }

        repo.delete(item);
        logger.info("WarehouseItem with id: {} deleted", item.getId());
        return true;
    }


    public List<WarehouseItem> getWarehouseItems() {
        return repo.findAll();
    }


}
