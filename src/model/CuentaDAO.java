package model;

import bean.ResumenCuenta;
import java.sql.*;
import Coneccion.Conector;
public class CuentaDAO {

    public ResumenCuenta obtenerResumen(int idCliente) {

        ResumenCuenta r = new ResumenCuenta();

        try (Connection cn = Conector.getConexion()) {

            // AHORRO
            String sql1 = "SELECT NVL(SUM(saldo_actual),0) FROM CUENTA WHERE id_cliente=? AND tipo_cuenta='AHORRO'";
            PreparedStatement ps1 = cn.prepareStatement(sql1);
            ps1.setInt(1, idCliente);
            ResultSet rs1 = ps1.executeQuery();
            if (rs1.next()) r.setSaldoAhorro(rs1.getDouble(1));

            // CORRIENTE
            String sql2 = "SELECT NVL(SUM(saldo_actual),0) FROM CUENTA WHERE id_cliente=? AND tipo_cuenta='CORRIENTE'";
            PreparedStatement ps2 = cn.prepareStatement(sql2);
            ps2.setInt(1, idCliente);
            ResultSet rs2 = ps2.executeQuery();
            if (rs2.next()) r.setSaldoCorriente(rs2.getDouble(1));

            // CDT
            String sql3 = "SELECT NVL(SUM(monto_invertido),0) FROM PLAN_INVERSION WHERE id_cliente=?";
            PreparedStatement ps3 = cn.prepareStatement(sql3);
            ps3.setInt(1, idCliente);
            ResultSet rs3 = ps3.executeQuery();
            if (rs3.next()) r.setSaldoCDT(rs3.getDouble(1));

        } catch (Exception e) {
            e.printStackTrace();
        }

        return r;
    }
}