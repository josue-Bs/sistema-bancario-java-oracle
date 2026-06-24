/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Coneccion;

import java.sql.Connection;
import java.sql.DriverManager;


/**
 *
 * @author Lenovo
 */
public class Conector {
    public static Connection getConexion(){
    Connection con = null;
    
    try{
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "C##COOPERATIVA";
        String pass = "senati123";

        con = DriverManager.getConnection(url, user, pass);
        System.out.println("Conexión exitosa");

    } catch (Exception e){
        System.out.println("Error de conexión:");
        e.printStackTrace(); 
    }
    return con;
}
    
    public static void main(String[] args) {
    Connection prueba = Conector.getConexion();
    if (prueba != null) {
        System.out.println("¡Listo para trabajar en la Cooperativa!");
        try {
            prueba.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
}
