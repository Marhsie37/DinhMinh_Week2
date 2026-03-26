import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap thong tin san pham thu nhat:");
        System.out.print("Ten san pham: ");
        String name1 = scanner.nextLine();
        
        System.out.print("Gia san pham: ");
        double price1 = scanner.nextDouble();
        
        System.out.print("So luong ton kho: ");
        int quantity1 = scanner.nextInt();
        System.out.print("Muc giam gia: ");
        double discount1 = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Nhap thong tin san pham thu 2:");
        System.out.print("Ten san pham: ");
        String name2 = scanner.nextLine();
        
        System.out.print("Gia san pham: ");
        double price2 = scanner.nextDouble();
        
        System.out.print("So luong ton kho: ");
        int quantity2 = scanner.nextInt();
        
        System.out.print("Muc giam gia: ");
        double discount2 = scanner.nextDouble();

        Product p1 = new Product(name1, price1, quantity1, discount1);
        Product p2 = new Product(name2, price2, quantity2, discount2);
        p1.displayInfo();
        p2.displayInfo();
        System.out.println("Thuc hien giao dich mua hang:");
        
        System.out.print("So luong " + p1.getName() + " muon mua: ");
        int buyAmount1 = scanner.nextInt();
        p1.sell(buyAmount1);
        System.out.print("So luong " + p2.getName() + " muon mua: ");
        int buyAmount2 = scanner.nextInt();
        p2.sell(buyAmount2);

        System.out.println("Gia cuoi sau thue 10% :");
        System.out.println("  " + p1.getName() + ": $" + p1.calculateFinalPrice());
        System.out.println("  " + p2.getName() + ": $" + p2.calculateFinalPrice());

        System.out.println("Thay doi toan bo thue he thong xuong 8%:");
        Product.updateTaxRate(0.08);
        System.out.println("  " + p1.getName() + ": $" + p1.calculateFinalPrice());
        System.out.println("  " + p2.getName() + ": $" + p2.calculateFinalPrice());

        System.out.println("Thay doi gia cua  " + p1.getName() + ":");
        p1.updateDiscount(10.0);
        System.out.println("Gia cuoi sau khi giam gia rieng:");
        System.out.println("  " + p1.getName() + ": $" + p1.calculateFinalPrice());
        System.out.println("  " + p2.getName() + ": $" + p2.calculateFinalPrice());
        System.out.println("  Total revenue: $" + Product.getTotalRevenue());
        
        scanner.close();
    }
}
