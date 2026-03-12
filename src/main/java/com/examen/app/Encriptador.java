/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.examen.app;

/**
 *
 * @author Alexander
 */
import java.util.Map;

public class Encriptador {

    public String encriptar(String texto, Map<Character, Character> mapa) {

        String resultado = "";

        for (char c : texto.toCharArray()) {

            if (mapa.containsKey(c)) {

                resultado += mapa.get(c);

            } else {

                resultado += c;
            }
        }

        return resultado;
    }

    public String desencriptar(String texto, Map<Character, Character> mapa) {

        String resultado = "";

        for (char c : texto.toCharArray()) {

            boolean encontrado = false;

            for (Map.Entry<Character, Character> entry : mapa.entrySet()) {

                if (entry.getValue() == c) {

                    resultado += entry.getKey();
                    encontrado = true;
                    break;
                }
            }

            if (!encontrado) {

                resultado += c;
            }
        }

        return resultado;
    }
}