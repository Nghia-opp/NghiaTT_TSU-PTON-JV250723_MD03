import java.util.Scanner;

public class Exercise01 {
    public static void main(String[] args) {
        // khai báo biến
        String customerName;
        String productName;
        double productPrice;
        int quantity;
        boolean hasMemberShipCard;
        final double VAT_RATE = 0.08;
        final double DISCOUNT_RATE = 0.10;

        Scanner scan = new Scanner(System.in);
        System.out.println("Nhap vao ten khach hang: ");
        customerName = scan.nextLine();
        System.out.println("Nhap vao ten san pham: ");
        productName = scan.nextLine();
        System.out.println("Nhap vao gia san pham: ");
        productPrice = scan.nextDouble();
        System.out.println("Nhap vao so luong san pham: ");
        quantity = scan.nextInt();
        System.out.println("Nhap vao has membership card (true/false): ");
        hasMemberShipCard = scan.nextBoolean();

        double totalPrice = productPrice * quantity;
        double vatAmount = VAT_RATE * totalPrice;

        double discountedPrice = hasMemberShipCard ? totalPrice * DISCOUNT_RATE : 0;
//        double discountedPrice = 0;
//        if (hasMemberShipCard) {
//            discountedPrice = totalPrice * DISCOUNT_RATE;
//        }
        double payment = (totalPrice - discountedPrice) + vatAmount;
        System.out.println("Khach hang " + customerName);
        System.out.println("Ten san pham "  + productName);
        System.out.println("Gia san pham "  + productPrice);
        System.out.println("So luong san pham "  + quantity);
        System.out.println("Thanh tien " + totalPrice);
        System.out.println("Giam gia " + discountedPrice);
        System.out.println("Gia VAT " + vatAmount);
        System.out.println("Tong thanh toan " + payment);

    }
}