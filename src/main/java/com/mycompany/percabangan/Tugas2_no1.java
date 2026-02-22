/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percabangan;

/**
 *
 * @author Lenovo
 * 
 * Buatlah algoritma dalam bahasa Java, yang menerima masukan berupa 3 buah integer,
periksa apakah masukan adalah ribuan.
 */

import java.util.Scanner;

public class Tugas2_no1 {

    public static void main(String[] args) {
        Scanner myObj = new Scanner(System.in);
        
        //input
        System.out.println("masukkan angka1: ");
        int angka1 = myObj.nextInt();
        System.out.println("masukkan angka2: ");
        int angka2 = myObj.nextInt();
        System.out.println("masukkan angka3: ");
        int angka3 = myObj.nextInt();
        
        //cek angka ribuan
        if(angka1 >= 1000 && angka1 <= 9999){
            System.out.println(angka1 + " adalah angka ribuan");
        }else{
            System.out.println(angka1 + " bukan angka ribuan");
        }
        
        if(angka2 >= 1000 && angka2 <= 9999){
            System.out.println(angka2 + " adalah angka ribuan");
        }else{
            System.out.println(angka2 + " bukan angka ribuan");
        }
        
        if(angka3 >= 1000 && angka3 <= 9999){
            System.out.println(angka3 + " adalah angka ribuan");
        }else{
            System.out.println(angka3 + " bukan angka ribuan");
        }
        
        myObj.close();    
    }
    
}
