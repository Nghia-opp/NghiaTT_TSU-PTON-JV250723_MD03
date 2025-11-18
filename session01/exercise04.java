import java.util.Scanner;

public class exercise04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Nhập số a :");
        int a = input.nextInt();

        System.out.println("Nhập số b :");
        int b = input.nextInt();

        double sum = a + b ;
        double difference = a - b;
        double product = a * b;
        double quotient = a / b;
        double phanDu = a % b;

        System.out.printf("Tổng của a và b bằng % f",sum);
        System.out.printf("\nHiệu của a và b bằng %f ",difference);
        System.out.printf("\nTích của a và b bằng %f ",product);
        System.out.printf("\nThương của a và b bằng %f ",quotient);
        System.out.printf("\nPhần dư khi chia a và b bằng %f ",phanDu);
    }
}
