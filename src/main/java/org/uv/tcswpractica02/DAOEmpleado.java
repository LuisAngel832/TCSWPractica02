package org.uv.tcswpractica02;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DAOEmpleado implements IDAOGeneral<PojoEmpleado, Long> {
    @Override
    public boolean guardar(PojoEmpleado pojo) {
        ConexionDB con = ConexionDB.getInstance();
        TransactionDB t = new TransactionDB<PojoEmpleado, Long>(pojo) {
            @Override
            public boolean execute(Connection con) {
                try {
                    String sql = "insert into empleados2 (clave, nombre, direccion, telefono) "
                            + "values (?,?,?,?)";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setLong(1, pojoDB.getClave());
                    pst.setString(2, pojoDB.getNombre());
                    pst.setString(3, pojoDB.getDireccion());
                    pst.setString(4, pojoDB.getTelefono());
                    pst.execute();
                    return true;
                } catch (SQLException ex) {
                    Logger.getLogger(DAOEmpleado.class.getName()).log(Level.SEVERE, null, ex);
                    return false;
                }
            }

        };
        return con.execute(t);

    }

    @Override
    public PojoEmpleado eliminar(Long id) {
        try {
            PojoEmpleado encontrado = findByID(id);
            if (encontrado == null) {
                return null;
            }
            String sql = "delete from empleados2 where clave='" + id + "'";
            ConexionDB con = ConexionDB.getInstance();
            boolean res = con.execute(sql);
            if (res) {
                return encontrado;
            } else {
                return null;
            }
        } catch (Exception ex) {
            Logger.getLogger(DAOEmpleado.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Override
    public PojoEmpleado modificar(PojoEmpleado pojo, Long id) {
        try {
            String sql = "update empleados2 set nombre='" + pojo.getNombre()
                    + "', direccion='" + pojo.getDireccion()
                    + "', telefono='" + pojo.getTelefono()
                    + "' where clave='" + id + "'";
            ConexionDB con = ConexionDB.getInstance();
            boolean res = con.execute(sql);
            if (res) {
                return findByID(id);
            } else {
                return null;
            }
        } catch (Exception ex) {
            Logger.getLogger(DAOEmpleado.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Override
    public PojoEmpleado findByID(Long id) {
        try {
            String sql = "Select * from empleados2 where clave='" + id + "'";
            ConexionDB con = ConexionDB.getInstance();
            ResultSet res = con.select(sql);
            if (res.next()) {
                PojoEmpleado pojo = new PojoEmpleado();
                pojo.setClave(res.getLong(1));
                pojo.setNombre(res.getString(2));
                pojo.setDireccion(res.getString(3));
                pojo.setTelefono(res.getString(4));
                return pojo;
            } else {
                return null;
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOEmpleado.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Override
    public List<PojoEmpleado> findAll() {
        List<PojoEmpleado> lista = new ArrayList<>();
        try {
            String sql = "select * from empleados2";
            ConexionDB con = ConexionDB.getInstance();
            ResultSet res = con.select(sql);
            while (res.next()) {
                PojoEmpleado pojo = new PojoEmpleado();
                pojo.setClave(res.getLong(1));
                pojo.setNombre(res.getString(2));
                pojo.setDireccion(res.getString(3));
                pojo.setTelefono(res.getString(4));
                lista.add(pojo);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAOEmpleado.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }
}
