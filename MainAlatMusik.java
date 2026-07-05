/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum25052026;

/**
 *
 * @author USER
 */
public class MainAlatMusik {
    
    public static void main(String[]args){
        
        Gitar gitar = new Gitar("Klasik","Petik",6);
        Keyboard keyboard = new Keyboard("Yamaha","Eletronik",true);
        
        System.out.println("\n Alat Musik Gitar ");
        gitar.info();
        gitar.mainkan();
        gitar.stem();
        
        System.out.println("\n info Alat Musik Keyboard ");
        keyboard.info();
        keyboard.mainkan();
        keyboard.matikan();
        keyboard.nyalakan();
    }
    
}
