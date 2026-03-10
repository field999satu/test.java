import java.util.Scanner;
import java.time.LocalDateTime;

public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LocalDateTime now = LocalDateTime.now();
        int year = now.getYear();
        // ชื่อ
        System.out.print("ใส่ชื่อของคุณ");
        String name = sc.nextLine();
        // เพศ
        System.out.print("ใส่เพศ");
        String sex = sc.nextLine();
        // ปีเกิด
        System.out.print("ใส่ปีเกิดของคุณ");
        int PegerD = sc.nextInt();

        int RU = year - PegerD;

        System.out.println("youname " + name);
        System.out.println("your gender " + sex);
        System.out.println("you PegerD " + PegerD);
        System.out.println("you RU " + RU);
        if (RU > 18) {
            System.out.print("you can vote");
        } else {
            System.out.print("you cannot vote");
        }
    }
}