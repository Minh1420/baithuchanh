/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package week2;
import java.util.Scanner;
/**
 *
 * @author OS
 */
public class Week2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        /*
        double gpa = sc.nextDouble();
        switch (gpa){
            case -4.0:
                System.out.println("Loi nhap lie");
            break;
            default: System.out.print(" Yeu");
        }
        */
        
        /*
        menu:
        1. Bai xep loai hoc luc
        2. In bang cuu chuong
        3. Tinh tong so nguyen duong
        */
        /*
        System.out.println("====================Menu====================");
        System.out.print("Hay chon loai chuong trinh: ");
        System.out.println("1. Bai xep loai hoc luc");
        System.out.println("2. In bang cuu chuong");
        System.out.println("3. Tinh tong so nguyen duong");
        System.out.println("4. Tinh tong cua 100 so dau");
        System.out.println("5. Tinh tong cua so le trong 100 so dau");
        System.out.println("=============================================");
        int choice = sc.nextInt();
        
        switch (choice){
            case 1:
                System.out.println("Ban da chon chuong trinh xep loai hoc luc");
                System.out.println("Enter your GPA: ");
                double gpa = sc.nextDouble();
        
                if (gpa < 0 || gpa > 10.0){
                    System.out.println("Diem khong hop le");
                }
                else if (gpa >= 9.0){
                    System.out.println("Xuat");
                }
                else if(gpa > 8.0 && gpa < 9.0){
                    System.out.println("Gioi");
                }
                else if(gpa > 6.5 && gpa < 8.5){
                    System.out.println("Kha");
                }
                else if(gpa > 5.0 && gpa < 6.5){
                    System.out.println("Trung binh");
                }
                else{
                    System.out.println("Yeu");
                }
                break;
            case 2:
                System.out.println("Ban da chon chuong trinh in bang cuu chuong");
                System.out.println("Hay chon bang cuu chuong(1-9): ");
                int number = sc.nextInt();
                for(int i = 0; i < 11 ; i++){
                    System.out.printf("%d x %d = %d \n", number, i, number * i);
                }
                
                break;
            case 3:
                System.out.println("Ban da chon chuong trinh tinh tong so nguyen duong");
                System.out.println("Chon 1 so n: ");
                int n = sc.nextInt();
                
                int s = 0;
                int i = 1;
                
                while(i <= n){
                    s += i;
                    i++;
                }
                System.out.printf("Tong so nguyen duong den n: %d", s);
                break;
            case 4:
                System.out.println("Ban da chon chuong trinh tinh tong cua 100 so dau");
                System.out.println("Tong so chan cua 100 so dau");
                int a4 = 0;
                int s4 = 0;
                while(a4<101){
                    s4 += a4;
                    a4++;
                }
                System.out.println(s4);
                break;
            case 5:
                System.out.println("Ban da chon chuong trinh tinh tong cua so le trong 100");
                int a5 = 0;
                int s5 = 0;
                while(a5< 101){
                    if (a5%2 == 0){
                        a5++;
                        continue;
                    }
                    s5 += a5;
                    a5++;
                    if(a5>101){
                        break;
                    }
                }
                System.out.print("Tong so chan cua so le trong 100 so dau: ");
                System.out.println(s5);
                break;
            case 0:
                System.out.println("Thoat chuong trinh");
                break;
            default:
                System.out.println("Yeu cau khong hop le");
        }
        */
        
        /* Switch case GPA*/
        
        
        
        /*
        System.out.println("Enter your GPA: ");
        double gpa = sc.nextDouble();
        
        if (gpa < 0 || gpa > 10.0){
            System.out.println("Diem khong hop le");
        }
        else if (gpa >= 9.0){
            System.out.println("Xuat");
        }
        else if(gpa > 8.0 && gpa < 9.0){
            System.out.println("Gioi");
        }
        else if(gpa > 6.5 && gpa < 8.5){
            System.out.println("Kha");
        }
        else if(gpa > 5.0 && gpa < 6.5){
            System.out.println("Trung binh");
        }
        
        else{
            System.out.println("Yeu");
            }
        */
        sc.close();
    }
}

/*
gpa >= 9.0 xuat
gpa 8->9.0 gioi
gpa 6.5 -> 8.5 kha
gpa 5.0 -> 6.5 trung binh
gpa < 5.0 yeu
*/