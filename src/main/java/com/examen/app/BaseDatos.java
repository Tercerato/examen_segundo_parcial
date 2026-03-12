/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.examen.app;

/**
 *
 * @author Alexander
 */
import java.sql.*;

public class BaseDatos {

    private static final String URL = "jdbc:sqlite:frases.db";

    public Connection conectar() throws SQLException {

        return DriverManager.getConnection(URL);
    }

    public void crearTablas() {

        String tablaFrases = """
        CREATE TABLE IF NOT EXISTS Frases (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        texto_original TEXT,
        texto_encriptado TEXT,
        fecha DATETIME DEFAULT CURRENT_TIMESTAMP
        );
        """;

        String tablaConfig = """
        CREATE TABLE IF NOT EXISTS ConfiguracionEncriptacion (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        original CHAR,
        cifrado CHAR,
        fecha DATETIME DEFAULT CURRENT_TIMESTAMP
        );
        """;

        try (Connection conn = conectar();
             Statement st = conn.createStatement()) {

            st.execute(tablaFrases);
            st.execute(tablaConfig);

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    public void guardarFrase(String original, String encriptado) {

        String sql = "INSERT INTO Frases(texto_original, texto_encriptado) VALUES(?,?)";

        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, original);
            ps.setString(2, encriptado);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}