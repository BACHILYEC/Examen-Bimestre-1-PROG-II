package Utility;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

public class Tools {
    String verde = "\u001B[32m";
    String amarillo = "\u001B[33m";
    String rojo = "\u001B[31m";
    String azul = "\u001B[34m";
    Random random = new Random();

    public void carga() throws InterruptedException {
        int nrorandom = random.nextInt(0, 20);
        System.out.println("Leyendo Archivo: ");
        String simbolo = "";
        for (int i = 0; i <= nrorandom; i++) {
            int porcentaje = (int) ((i * 100.0) / nrorandom);
            if (i % 2 == 0) {
                simbolo += "-";
                System.out.print(rojo + "\r" + "[" + simbolo + "]" + porcentaje + "%");
                Thread.sleep(400);
            } else {
                simbolo += "+";
                System.out.print(verde + "\r" + "[" + simbolo + "]" + porcentaje + "%");
                Thread.sleep(400);
            }
        }
    }

    public void read() throws IOException {

        ArrayList<String> lineas = readFile("src/amAntDron/coordenadas.csv");

        ArrayList<String[]> filas = new ArrayList<>();
        for (String linea : lineas) {
            filas.add(linea.split(","));
        }

        int columnas = filas.get(0).length;
        int[] max = new int[columnas];

        for (String[] fila : filas) {
            for (int j = 0; j < columnas; j++) {
                int largo = fila[j].trim().length();
                if (largo > max[j]) {
                    max[j] = largo;
                }
            }
        }

        for (String[] fila : filas) {
            for (int j = 0; j < columnas; j++) {
                System.out.print(padRight(fila[j].trim(), max[j] + 2) + "| ");
            }
            System.out.println();
        }
    }

    public String getTA(int lineaIndex) throws IOException {

        ArrayList<String> lineas = readFile("src/amAntDron/coordenadas.csv");

        if (lineaIndex < 0 || lineaIndex >= lineas.size()) {
            return "";
        }

        String linea = lineas.get(lineaIndex);
        String[] partes = linea.split(",");

        if (partes.length >= 7) {
            return partes[6].trim();
        }

        return "";
    }

    public static String padRight(String texto, int n) {
        return String.format("%-" + n + "s", texto);
    }

    public ArrayList<String> readFile(String pathFile) {

        ArrayList<String> lineas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(pathFile))) {
            String texto;
            while ((texto = br.readLine()) != null) {
                lineas.add(texto);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lineas;
    }
}
