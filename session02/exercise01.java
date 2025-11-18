import java.util.Scanner;

public class exercise01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Nhập một số nguyên ");
        int n = input.nextInt();

        if (n == 0) {
            System.out.println("Số không phải chẵn cũng không phải lẻ.");
        }else if (n % 2 == 0) {
            System.out.printf("Số %d là số chẵn.",n);
        }else {
            System.out.printf("Số %d là số lẻ.",n);
        }
    }
}
