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
public class Bai2TamGiac {
    public static void main(String[] args) {
        //Bài 2: In tam giác vuông sao
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap chieu cao h: ");
        int h = sc.nextInt();

        if (h <= 0) {
            System.out.println("Chieu cao khong hop le.");
            return;
        }

        for (int i = 1; i <= h; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        sc.close();
        
    }
    
}
