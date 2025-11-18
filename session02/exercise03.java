import java.util.Scanner;

public class exercise03 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Nhập một số nguyên dương N: ");
        int N = input.nextInt();

        if (N <= 0) {
            System.out.print("Số nhập vào không hợp lệ");
        }else {
            int sum = 0;
            for (int i = 1; i <= N; i++) {
                sum += i;
            }
            System.out.printf("Tổng các số từ 1 đến %d là: %d%n", N, sum);
        }
        input.close();
    }
}
