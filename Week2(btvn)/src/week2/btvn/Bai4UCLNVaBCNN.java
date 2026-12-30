/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week2.btvn;
import java.util.Scanner;
/**
 *
 * @author OS
 */
public class Bai4UCLNVaBCNN {
    public static void main(String[] args) {
        //Bài 4: Tìm UCLN và BCNN
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap so a: ");
        int a = sc.nextInt();

        System.out.println("Nhap so b: ");
        int b = sc.nextInt();

        if (a <= 0 || b <= 0) {
            System.out.println("a va b phai la so nguyen duong.");
            return;
        }

        int x = a;
        int y = b;
        while (y != 0) {
            int r = x % y;
            x = y;
            y = r;
        }

        long bcnn = (long) a * b / x;
        System.out.println("UCLN = " + x);
        System.out.println("BCNN = " + bcnn);

        sc.close();
    }
    
}
