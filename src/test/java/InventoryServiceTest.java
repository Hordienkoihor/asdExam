import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import service.InventoryService;

@DisplayName("Inventory Service Testing")
public class InventoryServiceTest {
    private final InventoryService inventoryService;

    public InventoryServiceTest() {
        inventoryService = null;
    }

    @BeforeEach
    void setUp() {
    }
}
