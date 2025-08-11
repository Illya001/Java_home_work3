package java_hw_7_1;

public class Main {
    public static void main(String[] args) {
        Warehouse<String> stringWarehouse = new Warehouse<>();

        stringWarehouse.addItem("Box 1");
        stringWarehouse.addItem("Box 2");
        stringWarehouse.addItem("Box 3");

        System.out.println("Items in warehouse: " + stringWarehouse.viewItems());

        System.out.println("Number of items: " + stringWarehouse.getItemCount());

        System.out.println("Is warehouse empty? " + stringWarehouse.isEmpty());

        System.out.println("Retrieved items: " + stringWarehouse.retrieveAll());

        System.out.println("Is warehouse empty after retrieval? " + stringWarehouse.isEmpty());

        stringWarehouse.addItem("Box 4");
        stringWarehouse.addItem("Box 5");
        System.out.println("Before clearing: " + stringWarehouse.viewItems());
        stringWarehouse.clear();
        System.out.println("Is warehouse empty after clearing? " + stringWarehouse.isEmpty());
    }
}
