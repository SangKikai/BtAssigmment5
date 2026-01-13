package BT_Assigment;

import java.util.Random;
import java.util.Scanner;

public class BT5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        int random = rd.nextInt(10) + 1;
        int dem = 0;
        int nhap;

        do {
            System.out.print("Nhap so (1-10): ");
            nhap = sc.nextInt();
            dem++;
        } while (nhap != random);

        System.out.println("So ngau nhien la: " + random);
        System.out.println("So lan nhap: " + dem);
    }
}
