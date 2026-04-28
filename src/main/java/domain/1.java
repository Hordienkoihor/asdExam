//package domain;
//
//import java.util.List;
//import java.util.Objects;
//
//public class Batch<T> {
//    private List<T> items;
//
//    public Batch(List<T> items) {
//        this.items = items;
//    }
//
//    public List<T> getItems() {
//        return items;
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (o == null || getClass() != o.getClass()) return false;
//        Batch<?> batch = (Batch<?>) o;
//        return Objects.equals(items, batch.items);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hashCode(items);
//    }
//
//    @Override
//    public String toString() {
//        return "Batch{" +
//                "items=" + items +
//                '}';
//    }
//}
