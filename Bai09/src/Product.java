public class Product{
    private String name;
    private double price;
    private int quantity;
    private double discount;

    private static double taxRate = 0.1;
    private static double totalRevenue = 0.0;

    public Product(String name, double price, int quantity, double discount){
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.discount = discount;

    }
    public static void updateTaxRate(double newRate){
        taxRate = newRate;
        System.out.println("Da update tax:" + (newRate*100) + "%");
    }
    public double calculateFinalPrice() {
        double priceAfterDiscount = price - discount;
        double finalPrice = priceAfterDiscount * (1 + taxRate);
        return finalPrice;
    }
    public void updateDiscount(double newDiscount) {
        this.discount = newDiscount;
        System.out.println("Da cap nhat giam gia cho" + name + "thanh" + newDiscount);
    }
    public void sell(int amount){
        if (amount <= quantity){
            quantity -= amount;
            double finalPrice = calculateFinalPrice();
            double revenue = amount * finalPrice;
            totalRevenue += revenue;
            System.out.println("Da ban " + amount + " " + name + ", thu duoc: $" + revenue);
        }
        else{
            System.err.println("Khong du hang trong kho, chi con:" + quantity);
        }

    }
     public String getName() {
        return name;
    }
    
    public static double getTotalRevenue() {
        return totalRevenue;
    }
    public void displayInfo() {
        System.out.println(name +  " Gia goc: $" + price + " Discount: $" + discount + " in stock: " + quantity + " Final Price: $" + calculateFinalPrice());
    }
}