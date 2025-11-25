import java.util.Scanner;

public class Exercise03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int totalStaff = 0;
        double totalSalary = 0;
        double maxSalary = Double.MIN_VALUE;
        double minSalary = Double.MAX_VALUE;

        double bonusRate;
        do {
            System.out.println("***************MENU NHẬP LƯƠNG***************");
            System.out.println("1.  \tNhập lương nhân viên");
            System.out.println("2.  \tHiển thị thống kê");
            System.out.println("3.  \tTính tổng số tiền thưởng cho nhân viên");
            System.out.println("4.  \tThoát");
            System.out.println("Mời nhập lựa chọn của bạn 1 - 4");

            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    boolean choice1 = true;
                    System.out.println("Mời nhập lương nhân viên : ");
                    do {
                        double salary = scanner.nextDouble();
                        if (salary == -1) {
                            choice1 = false;
                        }
                        else {
                            if (salary >= 0 && salary <= 500000000) {
                                if (salary < 5000000){
                                    System.out.println("Thu nhập thấp");
                                }else if (salary < 15000000){
                                    System.out.println("Thu nhập trung bình");
                                }else if (salary < 50000000){
                                    System.out.println("Thu nhập khá");
                                }else {
                                    System.out.println("Thu nhập cao");
                                }


                                // tinh tong nhan vien
                                totalStaff ++;
                                // tinh tong luong
                                totalSalary += salary;
                                // tinh luong cao nhat
                                if (maxSalary < salary){
                                    maxSalary = salary;
                                }
                                // tinh luong thap nhat
                                if (minSalary > salary){
                                    minSalary = salary;
                                }
                            }else {
                                System.out.println("Lương không hợp lệ. Nhập lại");
                            }
                        }
                    }while (choice1);
                    break;
                    case 2:
                        if (totalStaff == 0){
                            System.out.println("Chưa có dữ liệu");
                        }else {
                            System.out.println("Tổng số nhân viên : " +totalStaff);
                            System.out.println("Lương trung bình : "+(totalSalary/totalStaff));
                            System.out.println("Lương cao nhất : " +maxSalary);
                            System.out.println("Lương thấp nhất : " +minSalary);
                            System.out.println("Tổng tiền lương : " +totalSalary);
                        }
                    break;
                    case 3:
                        double salary = scanner.nextDouble();
                        if (totalStaff == 0){
                            System.out.println("Chưa có dữ liệu");
                        }else {
                            double totalBonus = 0;
                            if (salary < 5000000) {
                                bonusRate = 0.05;
                            } else if (salary < 15000000) {
                                bonusRate = 0.10;
                            } else if (salary < 50000000) {
                                bonusRate = 0.15;
                            } else if (salary < 100000000) {
                                bonusRate = 0.20;
                            } else {
                                bonusRate = 0.25;
                            }

                            // tinh tien thuong
                            double bonus = salary * bonusRate;
                            totalBonus ++;
                            System.out.println("Tổng số tiền thưởng cho nhân viên : " + bonus);
                        }
                        break;
                        case 4:
                            System.exit(0);
                            break;
                            default:
                                System.out.println("Kết thúc chương trình");
            }
        }while (true);
    }
}
