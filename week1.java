/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication1;

/**
 *
 * @author OS
 */
public class JavaApplication1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.out.println("Hello World");
        String name = "Minh";
        int age = 20;
        String major = "CS";
        
        double weight = 79.99;
        boolean isStudent = true;
        if(isStudent){
            System.out.println("You're a student");
            
        }
        else{
            System.out.println("You're not a student");
        }
        
        System.out.println(name + " " + age + "" + major + " " + weight);
        
    }
    
}
