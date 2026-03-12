/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.examen.app;

/**
 *
 * @author Alexander
 */
import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class ArchivoConfiguracion {

    public Map<Character, Character> cargarConfiguracion(String ruta) {

        Map<Character, Character> mapa = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] partes = linea.split(",");

                char original = partes[0].charAt(0);
                char cifrado = partes[1].charAt(0);

                mapa.put(original, cifrado);
            }

        } catch (Exception e) {

            e.printStackTrace();
    System.out.println("Error leyendo archivo: " + e.getMessage());
        }

        return mapa;
    }
}
