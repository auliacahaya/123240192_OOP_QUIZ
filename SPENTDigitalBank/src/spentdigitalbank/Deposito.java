/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package spentdigitalbank;

/**
 *
 * @author Lab Informatika
 */
public class Deposito extends AkunRekening {
    
    public Deposito(String saving, String investment, String FX) {
        super(saving,investment,FX);
    }
    
    public void cekDeposito() {
        System.out.println("NEW FX Account successfully created! Your account number is.....");
        
    }
}
