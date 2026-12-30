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
public class Bai5Palindrome {
      public static void main(String[] args) {
        //Bài 5: Tổng chữ số và số Palindrome
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap so nguyen duong N: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("N khong hop le.");
            return;
        }

        int temp = n;
        int sum = 0;
        long reverse = 0;
        while (temp > 0) {
            int digit = temp % 10;
            sum += digit;
            reverse = reverse * 10 + digit;
            temp = temp / 10;
        }

        System.out.println("Tong cac chu so: " + sum);
        System.out.println("So dao nguoc: " + reverse);
        System.out.println(n + (reverse == n ? " la so Palindrome" : " khong phai so Palindrome"));

        sc.close();
    }
}
