/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package week2.btvn;
import java.util.Scanner;

/**
 *
 * @author OS
 */
public class Bai1TienDien {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap so kWh tieu thu: ");
        int kwh = sc.nextInt();
        
        int tien;
        if (kwh < 0) {
            System.out.println("So kWh khong hop le.");
            return;
        } else if (kwh <= 50) {
            tien = kwh * 1806;
        } else if (kwh <= 100) {
            tien = 50 * 1806 + (kwh - 50) * 1866;
        } else if (kwh <= 200) {
            tien = 50 * 1806 + 50 * 1866 + (kwh - 100) * 2167;
        } else {
            tien = 50 * 1806 + 50 * 1866 + 100 * 2167 + (kwh - 200) * 2729;
        }
        System.out.println("Tong tien dien la " + tien + " VND.");

        sc.close();
        }
        
    }
