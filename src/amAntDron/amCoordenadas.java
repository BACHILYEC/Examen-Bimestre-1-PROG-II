package amAntDron;

import java.io.IOException;
import java.util.ArrayList;

import Utility.Tools;

public class amCoordenadas {
    private String amNombre;
    private String amcedula;
    Tools tools = new Tools();
    amHHerbivora h = new amHHerbivora();

    public String getAmNombre() {
        return amNombre;
    }

    public void setAmNombre(String amNombre) {
        this.amNombre = amNombre;
    }

    public String getAmcedula() {
        return amcedula;
    }

    public void setAmcedula(String amcedula) {
        this.amcedula = amcedula;
    }

    public void amPresentar() throws IOException, InterruptedException {
        setAmNombre("Muñoz Adrian");
        setAmcedula("1750712950");
        System.out
                .println("[x] INFORMACION\n\n" + "Nombre: " + getAmNombre() + "\nCedula: " + getAmcedula() + "\n");
        System.out.println(("[x] COORDENADAS UCRANIANAS \n"));
        tools.read();

    }

    public boolean amCreateH() {
        String alimento = h.amSelectFood();
        if (h.amComer(alimento)) {
            System.out.println("La hormiga vive");
            return true;
        } else {
            System.out.println("La hormiga murio");
            return false;

        }
    }

    public boolean amCreateB(boolean H) {
        if (H) {
            System.out.println("Bombardero creado con exito");
            return true;
        } else {
            System.out.println("No hay hormiga para la bomba");
            return false;
        }
    }

    public void amDestruir() throws IOException, InterruptedException {
        boolean amCreateB = amCreateB(amCreateH());
        if (amCreateB) {

            amHHerbivora hormiga = new amHHerbivora();
            ArrayList<String> lineas = tools.readFile("src/amAntDron/coordenadas.csv");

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

            for (int i = 0; i < filas.size(); i++) {

                String[] fila = filas.get(i);

                for (int j = 0; j < columnas; j++) {
                    System.out.print(tools.padRight(fila[j].trim(), max[j] + 2) + "| ");
                }

                if (i == 0) {
                    System.out.print("ACCION"); // encabezado
                } else {
                    String TA = fila[6].trim(); // columna 7
                    boolean accion = hormiga.amBuscar(TA);
                    System.out.print(accion ? "TRUE" : "FALSE");
                }

                System.out.println();
            }

        } else {
            System.out.println("No se puede destruir sin bomba");
        }
    }

}
