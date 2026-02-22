/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.percabangan;

/**
 *
 * @author Lenovo
 * 
 * Buatlah algoritma dalam bahasa Java, yang menerima tiga buah angka masukan dan
menampilkan nilai yang paling besar dari ketiga masukan.
 */
import java.util.Scanner;

public class Tugas2_no2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner myObj = new Scanner(System.in); 
        // TODO code application logic here
        
        //input
        System.out.println("masukkan bilangan 1: ");
        int bil1 = myObj.nextInt();
        System.out.println("masukkan bilangan 2: ");
        int bil2 = myObj.nextInt();
        System.out.println("mauskkan bilangan 3: ");
        int bil3 = myObj.nextInt();
        
        //lihat bilangan paling besar
        int max = bil1;
        if(bil2 >= max){
            max = bil2;
        }
        
        if(max <= bil3){
            max = bil3;
        }
        
        //output
        System.out.println("Bilangan terbesar: " + max);
        
        myObj.close();
    }
    
}
