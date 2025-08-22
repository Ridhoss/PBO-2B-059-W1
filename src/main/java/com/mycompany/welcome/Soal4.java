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
public class Soal4 {
      public static String toPascalCase(String text) {
        String[] words = text.toLowerCase().split("[\\s_-]+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)))
                      .append(word.substring(1));
            }
        }
        return result.toString();
    }
        
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukan kata pertama: ");
        String input1 = sc.next();
        System.out.print("Masukan kata kedua: ");
        String input2 = sc.next();
        
        int input1lgt = input1.length();
        int input2lgt = input2.length();
        
        System.out.println(input1lgt + input2lgt);
        
        int result = input1.compareTo(input2);
        
        if (result > 0) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
        
        System.out.println(toPascalCase(input1) + " " + toPascalCase(input2));
        
    }
}
