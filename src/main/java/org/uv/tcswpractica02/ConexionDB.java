package org.uv.tcswpractica02;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConexionDB {

    private static ConexionDB cx = null;
    private Connection con = null;
    private static final Logger logger = Logger.getLogger(ConexionDB.class.getName());

    private String url;
    private String usr;
    private String pwd;

    private ConexionDB() {
        cargarCredenciales();

        try {
            con = DriverManager.getConnection(url, usr, pwd);
            logger.info("Se conectó correctamente a la base de datos");
        } catch (SQLException ex) {
            logger.log(Level.SEVERE, "Error al conectar a la base de datos", ex);
        }
    }

    private void cargarCredenciales() {
        Properties props = new Properties();

        try (FileInputStream fis = new FileInputStream("config.properties")) {
            props.load(fis);

            url = props.getProperty("db.url");
            usr = props.getProperty("db.user");
            pwd = props.getProperty("db.password");

            if (url == null || usr == null || pwd == null) {
                throw new IllegalStateException(
                        "El archivo config.properties no tiene todas las propiedades requeridas: db.url, db.user, db.password"
                );
            }

        } catch (IOException ex) {
            throw new IllegalStateException("No se pudo cargar configuración de base de datos", ex);
        }
    }

    public ResultSet select(String sql) {
        Statement st = null;
        try {
            st = con.createStatement();
            return st.executeQuery(sql);
        } catch (SQLException ex) {
            Logger.getLogger(ConexionDB.class.getName()).log(Level.SEVERE, null, ex);
            return null;
       } 
//finally {
//            try {
//                if (st != null) {
//                    st.close();
//                }
//            } catch (SQLException ex) {
//                Logger.getLogger(ConexionDB.class.getName()).log(Level.SEVERE, null, ex);
//            }
//        }
    }

    public boolean execute(String sql) {
        Statement st = null;

        try {
            st = con.createStatement();
            st.execute(sql);
            return true;
        } catch (SQLException ex) {
            logger.log(Level.SEVERE, "Error ejecutando SQL", ex);
            return false;
        } finally {
            try {
                if (st != null) {
                    st.close();
                }
            } catch (SQLException ex) {
                logger.log(Level.SEVERE, "Error cerrando Statement", ex);
            }
        }
    }
    
    public boolean execute(TransactionDB t){
        return t.execute(con);
    }

    public static ConexionDB getInstance() {
        if (cx == null) {
            cx = new ConexionDB();
        }
        return cx;
    }

    public Connection getConnection() {
        return con;
    }
}
