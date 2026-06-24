package model;

import java.sql.*;
import Coneccion.Conector;

public class InversionDAO {

   public void abrirCDT(int idProducto, double monto, int meses, int idCliente) {

    try (Connection cn = Conector.getConexion()) {

        String sql = "INSERT INTO PLAN_INVERSION "
        + "(ID_PLAN, MONTO_INVERTIDO, PLAZOS_MESES, TASA_INTERES, FECHA_VENCIMIENTO, ID_PRODUCTO, ID_CLIENTE) "
        + "VALUES (SEQ_PLAN.NEXTVAL, ?, ?, ?, ADD_MONTHS(SYSDATE, ?), ?, ?)";

        PreparedStatement ps = cn.prepareStatement(sql);

        ps.setDouble(1, monto);     // MONTO_INVERTIDO
        ps.setInt(2, meses);        // PLAZOS_MESES
        ps.setDouble(3, 5.5);       // TASA_INTERES
        ps.setInt(4, meses);        // para ADD_MONTHS
        ps.setInt(5, idProducto);   // ID_PRODUCTO
        ps.setInt(6, idCliente);    // ID_CLIENTE

        ps.executeUpdate();

        System.out.println("CDT INSERTADO CORRECTAMENTE");

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    public void cerrarCDT(int idPlan) {

        try (Connection cn = Conector.getConexion()) {

            String sql = "DELETE FROM PLAN_INVERSION WHERE id_plan=?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, idPlan);
            ps.executeUpdate();

        } catch (Exception e) {
    javax.swing.JOptionPane.showMessageDialog(null, e.toString());
    e.printStackTrace();
}
    }
}