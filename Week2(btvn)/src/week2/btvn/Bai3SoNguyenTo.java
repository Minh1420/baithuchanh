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
public class Bai3SoNguyenTo {
     public static void main(String[] args) {
        //Bài 3: Số nguyên tố
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap so nguyen duong N: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("N khong hop le.");
            return;
        }

        boolean isPrime = n >= 2;
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }
        System.out.println(n + (isPrime ? " la so nguyen to" : " khong phai so nguyen to"));

        System.out.print("Cac so nguyen to <= " + n + " la: ");
        for (int i = 2; i <= n; i++) {
            boolean check = true;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    check = false;
                    break;
                }
            }
            if (check) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        sc.close();
    }
}
