/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repaso.conexion.bd;

/**
 *
 * @author Sebas
 */
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class EstudianteSQL {

    public void insertarEstudiante(Estudiante e) {
        try {
            String insert = "INSERT INTO estudiantes (nombre, apellido, cedula, edad) VALUES (?, ?, ?, ?)";
            Connection con = Conexion.conectar();
            PreparedStatement pre = con.prepareStatement(insert);
            pre.setString(1, e.getNombre());
            pre.setString(2, e.getApellido());
            pre.setString(3, e.getCedula());
            pre.setInt(4, e.getEdad());

            int filas = pre.executeUpdate();

            if (filas > 0) {
                System.out.println("ESTUDIANTE agregado exitosamente");
            }

        } catch (SQLException ex) {
            System.out.println("ESTUDIANTE no agregado" + ex.getMessage());
        }
    }

}
