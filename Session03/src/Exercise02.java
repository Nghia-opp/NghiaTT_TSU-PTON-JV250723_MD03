import java.util.Scanner;

public class Exercise02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // khai bao bien
        int totalStudent = 0;
        float totalMarks = 0;
        float maxMark  = Float.MIN_VALUE; // gia tri nho nhat cua du lieu float
        float minMark = Float.MAX_VALUE; // gia tri lon nhat cua du lieu float

        do {
            System.out.println("\n***************MENU NHAP DIEM***************");
            System.out.println("\n1.  \tNhap diem hoc vien");
            System.out.println("\n2.  \tHien thi thong ke");
            System.out.println("\n3.  \tThoat");
            System.out.println("\n Lua chon cua ban 1 - 3 ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    boolean isExit = true;
                    System.out.println("Moi ban nhap diem hoc vien");
                    do {
                        float mark = sc.nextFloat();
                        if (mark == -1) {
                            isExit = false;
                        } else {
                            if (mark >= 0 && mark <= 10) {
                                if (mark < 5) {
                                    System.out.println("Xep loai : YEU");
                                } else if (mark < 7) {
                                    System.out.println("Xep loai : TB");
                                } else if (mark < 8) {
                                    System.out.println("Xep loai : KHA");
                                } else if (mark < 9) {
                                    System.out.println("Xep loai : GIOI");
                                } else {
                                    System.out.println("Xep loai : XUAT SAC");
                                }

                                // tinh tong hs
                                totalStudent++;
                                // tinh tong diem
                                totalMarks += mark;
                                // diem cao nhat
                                if (maxMark < mark) {
                                    maxMark = mark;
                                }
                                // diem thap nhat
                                if (minMark > mark) {
                                    minMark = mark;
                                }
                            }
                            else {
                                System.out.println("Diem phai tu 0 - 10 VUI LONG NHAP LAi ");
                            }
                        }

                    }while (isExit) ;
                        break;
                        case 2:
                            if (totalStudent == 0) {
                                System.out.println("Chua co du lieu");
                            } else {
                                System.out.println("So hoc vien da nhap : " + totalStudent);
                                System.out.println("Diem TB : " + (totalMarks / totalStudent));
                                System.out.println("So cao nhat : " + maxMark);
                                System.out.println("So thap nhat : " + minMark);
                            }
                            break;
                        case 3:
                            System.exit(0);
                            break;
                        default:
                            System.out.println(("Vui long chon 1 - 3"));
                    }

        }while (true);
    }
}
