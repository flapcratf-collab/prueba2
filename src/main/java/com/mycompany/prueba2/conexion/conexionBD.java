package com.mycompany.prueba2.conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class conexionBD {

    private Connection con;

    public Connection conectar() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/prueba2",
                "root",
                "root"
            );

            System.out.println("Conexion exitosa");

        } catch (Exception e) {

            System.out.println("Error de conexion: " + e.getMessage());
        }

        return con;
    }
}