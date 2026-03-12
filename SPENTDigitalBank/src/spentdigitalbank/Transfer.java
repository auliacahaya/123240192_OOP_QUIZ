/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package spentdigitalbank;

/**
 *
 * @author Lab Informatika
 */
public interface Transfer {
    void transfer(int nominal) throws SaldoTidakCukup;
}
