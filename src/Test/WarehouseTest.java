package Test;

import Main.core.Warehouse;
import Main.model.AbstractProduct;
import Main.model.ElectronicsProduct;
import Main.model.FoodProduct;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class WarehouseTest {
    private Warehouse warehouse;

    @BeforeEach
    public void setUp() {
        warehouse = Warehouse.getInstance();
        warehouse.getAllProducts().clear();
    }

    @Test
    public void testAddAndGetProduct() {
        FoodProduct food = new FoodProduct("F1", "Apple", 50.0, 10, LocalDate.now().plusDays(5));
        warehouse.addProduct(food);

        assertEquals(food, warehouse.getProduct("F1"));
        assertEquals(1, warehouse.getAllProducts().size());
    }

    @Test
    public void testRemoveProduct() {
        ElectronicsProduct tech = new ElectronicsProduct("E1", "Phone", 50000, 5, 12);
        warehouse.addProduct(tech);
        warehouse.removeProduct("E1");

        assertNull(warehouse.getProduct("E1"));
    }

    @Test
    public void testStreamFilterByType() {
        warehouse.addProduct(new FoodProduct("F1", "Bread", 30, 20, LocalDate.now().plusDays(1)));
        warehouse.addProduct(new ElectronicsProduct("E1", "Laptop", 80000, 2, 24));

        List<AbstractProduct> electronics = warehouse.getProductsByType("Electronics");

        assertEquals(1, electronics.size());
        assertEquals("Laptop", electronics.get(0).getName());
    }

    @Test
    public void testStreamFilterByPrice() {
        warehouse.addProduct(new FoodProduct("F1", "Milk", 80, 15, LocalDate.now().plusDays(7)));
        warehouse.addProduct(new ElectronicsProduct("E1", "TV", 40000, 1, 12));
        warehouse.addProduct(new FoodProduct("F2", "Caviar", 5000, 2, LocalDate.now().plusDays(30)));

        List<AbstractProduct> expensive = warehouse.getProductsMoreExpensiveThan(1000);

        assertEquals(2, expensive.size());
        assertEquals("TV", expensive.get(0).getName());
    }

    @Test
    public void testExpiredFoodDetection() {
        FoodProduct expiredFood = new FoodProduct("F3", "Yogurt", 60, 5, LocalDate.now().minusDays(1));
        FoodProduct freshFood = new FoodProduct("F4", "Cheese", 400, 3, LocalDate.now().plusDays(10));

        warehouse.addProduct(expiredFood);
        warehouse.addProduct(freshFood);

        List<FoodProduct> expiredList = warehouse.getExpiredFoodProducts();

        assertEquals(1, expiredList.size());
        assertEquals("Yogurt", expiredList.get(0).getName());
    }
}