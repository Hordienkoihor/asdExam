import domain.WarehouseItem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import repository.WarehouseItemRepository;
import service.InventoryService;

@DisplayName("Inventory Service Testing")
public class InventoryServiceTest {
    private final InventoryService inventoryService;

    public InventoryServiceTest() {
        this.inventoryService = new InventoryService(new WarehouseItemRepository());
    }

    @DisplayName("Positive addition test")
    @Test
    public void addItem() {
        WarehouseItem item = new WarehouseItem("Milo", 1, 100, 2);


        org.junit.jupiter.api.Assertions.assertTrue(inventoryService.add(item));
    }

    @DisplayName("Nedative addition test")
    @Test
    public void addItemNegative() {
        WarehouseItem item =null;

        org.junit.jupiter.api.Assertions.assertFalse(inventoryService.add(item));
    }

    @DisplayName("Positive Remove item test")
    @Test
    public void removeItem() {
        WarehouseItem item = new WarehouseItem("Milo2", 12, 1002, 22);
        inventoryService.add(item);
        org.junit.jupiter.api.Assertions.assertTrue(inventoryService.add(item));
    }

    @DisplayName("Negative Remove item test")
    @Test
    public void removeItemNegative() {
        WarehouseItem item = null;
        org.junit.jupiter.api.Assertions.assertFalse(inventoryService.add(item));
    }



}
