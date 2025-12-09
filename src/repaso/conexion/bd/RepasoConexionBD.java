/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repaso.conexion.bd;

/**
 *
 * @author Sebas
 */
public class RepasoConexionBD {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Estudiante e = new Estudiante();
        e.setNombre("Sebastian");
        e.setApellido("Pico");
        e.setCedula("1234567890");
        e.setEdad(2100);
        EstudianteSQL est = new EstudianteSQL();
        est.insertarEstudiante(e);
    }
    
}
