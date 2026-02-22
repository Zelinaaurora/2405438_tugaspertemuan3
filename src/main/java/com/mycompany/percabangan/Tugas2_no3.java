/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.percabangan;

/**
 *
 * @author Lenovo
 */
import java.util.Scanner;

public class Tugas2_no3 {

    public static void main(String[] args) {

        Scanner myObj = new Scanner(System.in);
        
        //input
        System.out.print("Jam masuk: ");
        int jamMasuk = myObj.nextInt();
        System.out.print("Jam keluar: ");
        int jamKeluar = myObj.nextInt();
        
        //perhitungan selisih jam=
        int selisih;
        if (jamMasuk < jamKeluar) {
            selisih = jamKeluar - jamMasuk;
        } else {
            selisih = (12 - jamMasuk) + jamKeluar;
        }
        
        //perhitungan tarif
        int tarif;
        if (selisih <= 2) {
            tarif = 1500;
        } else {
            tarif = 1500 + (selisih - 2) * 1000;
        }
        
        //output
        System.out.println("jam masuk: " + jamMasuk);
        System.out.println("jam keluar: " + jamKeluar);
        System.out.println("Lama parkir: " + selisih + " jam");
        System.out.println("Tarif: " + tarif);

        myObj.close();
    }
}
