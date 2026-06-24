package model;

import bean.Cliente;
import java.sql.*;
import Coneccion.Conector;
public class ClienteDAO {

   public Cliente buscarPorDni(String dni) {

    Cliente c = null;

    try (Connection cn = Conector.getConexion()) {

        String sql = "SELECT id_cliente, nombre, dni, mes_actual FROM CLIENTE WHERE dni=?";
        PreparedStatement ps = cn.prepareStatement(sql);
        ps.setString(1, dni);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            c = new Cliente();
            c.setIdCliente(rs.getInt("id_cliente"));
            c.setNombre(rs.getString("nombre"));
            c.setDni(rs.getString("dni")); // 🔥 IMPORTANTE
            c.setMesActual(rs.getInt("mes_actual"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return c;
}
   
  // En tu ClienteDAO.java
public boolean registrarNuevoUsuario(String nombre, String dni, String email, String pass) {
    Connection cn = null;
    
    
    try {
        
        
        cn = Conector.getConexion();
        cn.setAutoCommit(false); // Iniciamos transacción manual

        // 1. Insertar Cliente (Usando secuencia para el ID)
        String sqlCli = "INSERT INTO CLIENTE (id_cliente, nombre, DNI, email, fecharegistro, mes_actual, password) "
                      + "VALUES (SEQ_CLIENTE.NEXTVAL, ?, ?, ?, SYSDATE, 1, ?)";
        
        PreparedStatement psCli = cn.prepareStatement(sqlCli, new String[]{"id_cliente"});
        psCli.setString(1, nombre);
        psCli.setString(2, dni);
        psCli.setString(3, email);
        psCli.setString(4, pass);
        psCli.executeUpdate();

        // Recuperamos el ID generado para el cliente
       int idGenerado = 0;

String sqlId = "SELECT SEQ_CLIENTE.CURRVAL FROM dual";
PreparedStatement psId = cn.prepareStatement(sqlId);
ResultSet rsId = psId.executeQuery();

if (rsId.next()) {
    idGenerado = rsId.getInt(1);
}
        // 2. Crear Cuenta de Ahorros inicial (Producto 1)
        String sqlCta = "INSERT INTO CUENTA (id_cuenta, saldo_actual, tasa_interes, tipo_cuenta, id_cliente, id_producto) "
                      + "VALUES (SEQ_CUENTA.NEXTVAL, 0, 2.5, 'AHORRO', ?, 1)";
        PreparedStatement psCta = cn.prepareStatement(sqlCta);
        psCta.setInt(1, idGenerado);
        psCta.executeUpdate();

        String sqlCta2 = "INSERT INTO CUENTA (id_cuenta, saldo_actual, tasa_interes, tipo_cuenta, id_cliente, id_producto) "
               + "VALUES (SEQ_CUENTA.NEXTVAL, 0, 1.5, 'CORRIENTE', ?, 2)";

// ESTA ES LA LÍNEA QUE TE FALTA (Declarar y preparar):
        PreparedStatement psCta2 = cn.prepareStatement(sqlCta2);
        psCta2.setInt(1, idGenerado);
        psCta2.executeUpdate();

        cn.commit(); // ¡EL COMMIT ES VITAL!
        return true;
    }catch (Exception e) {
    try { 
        if (cn != null) cn.rollback(); 
    } catch (Exception ex) {}

    e.printStackTrace(); // 🔥 AQUÍ

    return false;
}
    
}



public int registrarCliente(String dni, String nombre) {
    int idGenerado = 0;

    try (Connection cn = Conector.getConexion()) {

        String sql = "INSERT INTO CLIENTE (ID_CLIENTE, DNI, NOMBRE) " +
                     "VALUES (SEQ_CLIENTE.NEXTVAL, ?, ?) " +
                     "RETURNING ID_CLIENTE INTO ?";

        CallableStatement cs = cn.prepareCall(sql);

        cs.setString(1, dni);
        cs.setString(2, nombre);
        cs.registerOutParameter(3, java.sql.Types.INTEGER);

        cs.execute();

        idGenerado = cs.getInt(3);

    } catch (Exception e) {
        e.printStackTrace();
    }

    return idGenerado;
}


}