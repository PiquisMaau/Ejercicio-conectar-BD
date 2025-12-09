/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repaso.conexion.bd;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Sebas
 */
public class Conexion {

    public static final String URL = "jdbc:mysql://localhost:3306/estudio_prueba";
    public static final String user = "root";
    public static final String password = "";

    public static Connection conectar() {
             Connection con = null;   
        try {
                 try {
                     Class.forName("com.mysql.cj.jdbc.Driver");
                 } catch (ClassNotFoundException ex) {
                     System.out.println("Driver not ENCONTRADO" + ex);
                 }
             con = DriverManager.getConnection(URL, user, password);
            System.out.println("Conexi[on EXITOSA!");
        } catch (SQLException e) {
            System.out.println("Conexion FALLIDA" + e.getMessage());
        }
        return con;

    }

    }


