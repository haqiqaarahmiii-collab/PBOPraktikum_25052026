/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum25052026;

/**
 *
 * @author USER
 */
public abstract class AlatMusik {
    protected String nama;
    protected String Jenis;

    public AlatMusik(String nama, String Jenis) {
        this.nama = nama;
        this.Jenis = Jenis;
    }

    public String getJenis() {
        return Jenis;
    }

    public String getNama() {
        return nama;
    }

    public void setJenis(String Jenis) {
        this.Jenis = Jenis;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public void info(){
        System.out.println("Alat Musik "+nama+"Jenis : "+Jenis);
    }
    
    public abstract void mainkan();
    public abstract void stem();
    
}