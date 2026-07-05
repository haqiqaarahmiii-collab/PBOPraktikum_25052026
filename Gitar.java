/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum25052026;

/**
 *
 * @author USER
 */
public class Gitar extends AlatMusik{
    
    private int jumlahSenar;

    public Gitar(String nama, String Jenis, int jumlahSenar) {
        super(nama, Jenis);
        this.jumlahSenar = jumlahSenar;
    }

    
    @Override
    public void mainkan(){
        System.out.println(nama+ "dipetik dengan "+jumlahSenar+"senar");
    }
    
    @Override
    public void stem(){
        System.out.println("Menyetem gitar "+nama+"dilakukan manual.");
    }
    
}