/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package spentdigitalbank;

/**
 *
 * @author Lab Informatika
 */
public abstract class AkunRekening {
    public String name;
    public String NIK;
    public String age;
    
public AkunRekening(String name, String NIK, String age){
    this.name = name;
    this.NIK = NIK;
    this.age = age;
}

public String getNIK() {
   return NIK. substring(0,3) + "*****";
}

public String getage() {
   return NIK. substring(0,3) + "**";
}

public void cekNEWACCOUNT() {
    System.out.println("Create Account Success!");
}
}