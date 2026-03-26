public class Inventory{
    private Product[] items;

    public Inventory(Product[] initialItems){
        this.items = initialItems;
    }

    public void printInventory(){
        System.out.println("Items available:");
        for (Product p : items){
            System.out.println(" " + p);
        }
    }
}





















/*public class Inventory {
    private Product[] items;
    
    public Inventory(Product[] initialItems) {
        this.items = new Product[initialItems.length];
        for (int i = 0; i < initialItems.length; i++) {
            Product original = initialItems[i];
            this.items[i] = new Product(original.getId(),original.getName(),original.getPrice());
        }
    }
    
    public void printInventory() {
        System.out.println("Hàng trong kho:");
        for (Product p : items) {
            System.out.println("  " + p);
        }
    }
} */