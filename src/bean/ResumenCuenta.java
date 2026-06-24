/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bean;

/**
 *
 * @author Lenovo
 */
public class ResumenCuenta {
    private double saldoCorriente;
    private double saldoAhorro;
    private double saldoCDT;

    public double getTotal() {
        return saldoCorriente + saldoAhorro + saldoCDT;
    }

    // getters y setters

    public double getSaldoCorriente() {
        return saldoCorriente;
    }

    public void setSaldoCorriente(double saldoCorriente) {
        this.saldoCorriente = saldoCorriente;
    }

    public double getSaldoAhorro() {
        return saldoAhorro;
    }

    public void setSaldoAhorro(double saldoAhorro) {
        this.saldoAhorro = saldoAhorro;
    }

    public double getSaldoCDT() {
        return saldoCDT;
    }

    public void setSaldoCDT(double saldoCDT) {
        this.saldoCDT = saldoCDT;
    }
    
    
}