package domain;

import java.util.Objects;

public class WarehouseItem extends Product {
    private int shelfNumber;

    public WarehouseItem(String name, double id, long cents, int shelfNumber) {
        super(name, id, cents);
        this.shelfNumber = shelfNumber;
    }

    public int getShelfNumber() {
        return shelfNumber;
    }

    public void setShelfNumber(int shelfNumber) {
        this.shelfNumber = shelfNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        WarehouseItem that = (WarehouseItem) o;
        return shelfNumber == that.shelfNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), shelfNumber);
    }

    @Override
    public String toString() {
        return "WarehouseItem{" +
                "shelfNumber=" + shelfNumber +
                "} " + super.toString();
    }
}
