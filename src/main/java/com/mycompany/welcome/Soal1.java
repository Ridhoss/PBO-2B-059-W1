/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.welcome;

import java.util.Scanner;

/**
 *
 * @author RIDHO
 */
public class Soal1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukan Angka: ");
        long input = sc.nextInt();
        
        if (input >= Byte.MIN_VALUE && input <= Byte.MAX_VALUE) {
            System.out.println("* byte");
        }
        if (input >= Short.MIN_VALUE && input <= Short.MAX_VALUE) {
            System.out.println("* short");
        }
        if (input >= Integer.MIN_VALUE && input <= Integer.MAX_VALUE) {
            System.out.println("* int");
        }
        if (input >= Long.MIN_VALUE && input <= Long.MAX_VALUE) {
            System.out.println("* long");
        }
        
        System.out.println(input);
    }
}
