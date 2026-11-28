/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.smartpos.poryectojavadb;

/**
 *
 * @author Mario Ramos
 */


import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class PoryectoJavaDB {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("=== CONEXION A SQL SERVER ===");

        Connection cn = ConexionDB.getConexion();

        if (cn == null) {
            System.out.println("Error al conectar con la base de datos");
            return;
        }

        System.out.println("Estado: Conectado y listo para trabajar");

        int opcion;

        do {
            System.out.println("\n================================");
            System.out.println("       MENU PRINCIPAL CRUD");
            System.out.println("================================");
            System.out.println("1. Insertar alumno");
            System.out.println("2. Consultar alumnos");
            System.out.println("3. Actualizar alumno");
            System.out.println("4. Eliminar alumno");
            System.out.println("5. Salir");
            System.out.println("================================");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {

                    case 1:
                        insertarAlumno(cn);
                        break;

                    case 2:
                        consultarAlumnos(cn);
                        break;

                    case 3:
                        actualizarAlumno(cn);
                        break;

                    case 4:
                        eliminarAlumno(cn);
                        break;

                    case 5:
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opcion no valida");
                }

            } catch (NumberFormatException e) {
                opcion = 0;
                System.out.println("Debe ingresar un numero valido");
            }

        } while (opcion != 5);

        ConexionDB.cerrarConexion();
        sc.close();
    }

    // ====================================
    // 1. INSERTAR ALUMNO
    // ====================================

    public static void insertarAlumno(Connection cn) {

        try {
            System.out.println("\n=== INSERTAR NUEVO ALUMNO ===");

            System.out.print("Ingrese el nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Ingrese el correo: ");
            String correo = sc.nextLine();

            String sql = "INSERT INTO Alumnos(nombre, correo) VALUES(?, ?)";

            try (PreparedStatement ps = cn.prepareStatement(sql)) {

                ps.setString(1, nombre);
                ps.setString(2, correo);

                int filas = ps.executeUpdate();

                if (filas > 0) {
                    System.out.println("\nAlumno ingresado exitosamente");
                }
            }

            // Mostrar alumnos de forma secuencial
            consultarAlumnos(cn);

        } catch (SQLException e) {
            System.err.println("Error al insertar: " + e.getMessage());
        }
    }

    // ====================================
    // 2. CONSULTAR ALUMNOS
    // ====================================

    public static void consultarAlumnos(Connection cn) {

        String sql = "SELECT id, nombre, correo FROM Alumnos ORDER BY id ASC";

        try (PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== LISTA DE ALUMNOS ==========");
            System.out.printf("%-10s %-25s %-30s%n",
                    "ID", "NOMBRE", "CORREO");

            System.out.println("----------------------------------------------------------");

            while (rs.next()) {

                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String correo = rs.getString("correo");

                System.out.printf("%-10d %-25s %-30s%n",
                        id, nombre, correo);
            }

            System.out.println("======================================");

        } catch (SQLException e) {
            System.err.println("Error al consultar: " + e.getMessage());
        }
    }

    // ====================================
    // 3. ACTUALIZAR ALUMNO
    // ====================================

    public static void actualizarAlumno(Connection cn) {

        try {
            System.out.println("\n=== ACTUALIZAR ALUMNO ===");

            System.out.print("Ingrese el ID del alumno: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Ingrese el nuevo nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Ingrese el nuevo correo: ");
            String correo = sc.nextLine();

            String sql = "UPDATE Alumnos SET nombre = ?, correo = ? WHERE id = ?";

            try (PreparedStatement ps = cn.prepareStatement(sql)) {

                ps.setString(1, nombre);
                ps.setString(2, correo);
                ps.setInt(3, id);

                int filas = ps.executeUpdate();

                if (filas > 0) {
                    System.out.println("Alumno actualizado exitosamente");
                } else {
                    System.out.println("No se encontro el alumno");
                }
            }

            consultarAlumnos(cn);

        } catch (NumberFormatException e) {
            System.out.println("El ID debe ser un numero");

        } catch (SQLException e) {
            System.err.println("Error al actualizar: " + e.getMessage());
        }
    }

    // ====================================
    // 4. ELIMINAR ALUMNO
    // ====================================

    public static void eliminarAlumno(Connection cn) {

        try {
            System.out.println("\n=== ELIMINAR ALUMNO ===");

            System.out.print("Ingrese el ID del alumno: ");
            int id = Integer.parseInt(sc.nextLine());

            String sql = "DELETE FROM Alumnos WHERE id = ?";

            try (PreparedStatement ps = cn.prepareStatement(sql)) {

                ps.setInt(1, id);

                int filas = ps.executeUpdate();

                if (filas > 0) {
                    System.out.println("Alumno eliminado exitosamente");
                } else {
                    System.out.println("No se encontro el alumno");
                }
            }

            consultarAlumnos(cn);

        } catch (NumberFormatException e) {
            System.out.println("El ID debe ser un numero");

        } catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
        }
    }
}
