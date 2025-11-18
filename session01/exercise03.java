import java.util.Scanner;

public class exercise03 {
    public static void main(String[] args) {
        Scanner r = new Scanner(System.in);
        System.out.println("Nhập bán kính của một hình tròn: ");
        double banKinh = r.nextDouble();

        double dienTich = Math.PI * banKinh * banKinh;
        System.out.println("Diện tích hình tròn  : " + dienTich);
    }
}
