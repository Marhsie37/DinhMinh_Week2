public class Main {
    public static void main(String[] args){
        Product[] arr  = new Product[2];
        arr[0] = new Product("P001", "Laptop Dell", 1000);
        arr[1] = new Product("P002", "Logictech Keyboard", 50);
        System.out.println("Original list");
        for (Product p : arr) {
            System.out.println("  " + p);
        }

        Inventory warehouse = new Inventory(arr);
        System.out.println("Sau khi nhap kho:");
        warehouse.printInventory();

        System.out.println("Nha cung cap sua gia:");
        arr[0].setPrice(5000);
        System.out.println("Da sua gia laptop len 5000$");

        warehouse.printInventory();
        
    }
}
