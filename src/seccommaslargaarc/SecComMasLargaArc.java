/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package seccommaslargaarc;
import java.io.*;
import java.util.Random;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class SecComMasLargaArc{

    // Paso 1: Generar archivo aleatorio
    public static void generarArchivo(String nombreArchivo, int longitud) throws IOException {
        Random rand = new Random();
        StringBuilder contenido = new StringBuilder();
        for (int i = 0; i < longitud; i++) {
            char c = (char) ('A' + rand.nextInt(26)); // Letras mayúsculas A-Z
            contenido.append(c);
        }

        try (FileWriter writer = new FileWriter(nombreArchivo)) {
            writer.write(contenido.toString());
        }

        System.out.println("Archivo '" + nombreArchivo + "' generado con " + longitud + " caracteres.");
        System.out.println("Complejidad de generarArchivo: O(n)");
    }

    // Paso 4 y 5: Leer archivo como string
    public static String leerArchivoComoString(String nombreArchivo) throws IOException{ 
        StringBuilder contenido = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                contenido.append(linea);
            }
        }

        System.out.println("Contenido leído de '" + nombreArchivo + "': " + contenido);
        System.out.println("Complejidad de leerArchivoComoString: O(n)");
        return contenido.toString();
    }

    // Paso 6: Subsec. común más larga con Programación Dinámica (LCS) 
    public static String subsecuenciaComunMasLarga(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int[][] dp = new int[m + 1][n + 1];

        // Llenar matriz
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i-1) == s2.charAt(j-1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }

        // Reconstruir LCS
        StringBuilder lcs = new StringBuilder();
        int i = m, j = n;
        while (i > 0 && j > 0) {
            if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                lcs.insert(0, s1.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] >= dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }

        System.out.println("Complejidad de subsecuenciaComunMasLarga: O(n*m)");
        return lcs.toString();
    }

    public static void guardarResultado(String s1, String s2, String lcs) throws IOException {
        try (FileWriter writer = new FileWriter("SecuenciaComun.txt")) {
            writer.write("S1: " + s1 + "\n");
            writer.write("S2: " + s2 + "\n");
            writer.write("Secuencia común más larga: " + lcs + "\n");
            writer.write("Longitud: " + lcs.length() + "\n");
        }

        System.out.println("Resultado guardado en SecuenciaComun.txt");
        System.out.println("Complejidad de guardarResultado: O(n)");
    }

    public static void main(String[] args) {
        try {
            // Paso 1 y 2: generar archivos
            generarArchivo("Base.txt", 10);
            generarArchivo("Argumento.txt", 5);

            // Paso 3, 4, 5: leer archivos y convertir en strings
            String s1 = leerArchivoComoString("Base.txt");
            String s2 = leerArchivoComoString("Argumento.txt");

            // Paso 6: calcular LCS
            String lcs = subsecuenciaComunMasLarga(s1, s2);

            // Paso 7: imprimir resultado
            System.out.println("Secuencia común más larga: " + lcs);
            System.out.println("Longitud: " + lcs.length());

            // Paso 7: guardar en archivo
            guardarResultado(s1, s2, lcs); // guardarResultado
            
            System.out.println("ESA . . .  ");

        } catch (IOException e){ 
            System.err.println("Error de entrada/salida: " + e.getMessage());
        }
    }
}


