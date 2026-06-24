package model;

import java.sql.*;
import Coneccion.Conector;

public class TransaccionDAO {

    public void consignar(int idCuenta, double monto) {

        try (Connection cn = Conector.getConexion()) {

            cn.setAutoCommit(false);

            // actualizar saldo
            String sql1 = "UPDATE CUENTA SET saldo_actual = saldo_actual + ? WHERE id_cuenta=?";
            PreparedStatement ps1 = cn.prepareStatement(sql1);
            ps1.setDouble(1, monto);
            ps1.setInt(2, idCuenta);
            ps1.executeUpdate();

            // insertar transacción
            String sql2 = "INSERT INTO TRANSACCIONB VALUES (SEQ_TRANS.NEXTVAL,'CONSIGNACION',?,SYSTIMESTAMP,?)";
            PreparedStatement ps2 = cn.prepareStatement(sql2);
            ps2.setDouble(1, monto);
            ps2.setInt(2, idCuenta);
            ps2.executeUpdate();

            cn.commit();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void retirar(int idCuenta, double monto) {

        try (Connection cn = Conector.getConexion()) {

            cn.setAutoCommit(false);

            String sql1 = "UPDATE CUENTA SET saldo_actual = saldo_actual - ? WHERE id_cuenta=?";
            PreparedStatement ps1 = cn.prepareStatement(sql1);
            ps1.setDouble(1, monto);
            ps1.setInt(2, idCuenta);
            ps1.executeUpdate();

            String sql2 = "INSERT INTO TRANSACCIONB VALUES (SEQ_TRANS.NEXTVAL,'RETIRO',?,SYSTIMESTAMP,?)";
            PreparedStatement ps2 = cn.prepareStatement(sql2);
            ps2.setDouble(1, monto);
            ps2.setInt(2, idCuenta);
            ps2.executeUpdate();

            cn.commit();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}