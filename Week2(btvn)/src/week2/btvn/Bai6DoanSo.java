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
public class Bai6DoanSo {
     public static void main(String[] args) {
        //Bài 6: Trò chơi đoán số
        Scanner sc = new Scanner(System.in);

        int target = (int)(Math.random() * 100) + 1;
        int guess;
        int count = 0;

        do {
            System.out.println("Nhap so ban doan (1-100): ");
            guess = sc.nextInt();
            count++;

            if (guess > target) {
                System.out.println("Số bạn đoán LỚN HƠN số bí mật!");
            } else if (guess < target) {
                System.out.println("Số bạn đoán NHỎ HƠN số bí mật!");
            }
        } while (guess != target);

        System.out.println("Chinh xac! So lan thu: " + count);

        sc.close();
    }
}
