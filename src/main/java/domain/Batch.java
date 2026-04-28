package domain;

import java.util.List;

public record Batch<T>(List<T> items, Supplier supplier) {

}
