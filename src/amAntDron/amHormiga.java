package amAntDron;

import java.util.Scanner;

public abstract class amHormiga implements IamHormiga {
    private String amalimento;
    private boolean amestado;

    public String getamalimento() {
        return amalimento;
    }

    public void setamalimento(String amalimento) {
        this.amalimento = amalimento;
    }

    public boolean getsamestado() {
        return amestado;
    }

    public void setamestado(boolean amestado) {
        this.amestado = amestado;
    }

    Scanner sc = new Scanner(System.in);

    public boolean amComer(String alimento) {
        System.out.println("[x] La hormiga esta comiendo: " + alimento);
        if (alimento.equals("Vegetales")) {
            setamestado(true);
            return getsamestado();
        } else {
            setamestado(false);
            return getsamestado();
        }
    }

    public String amSelectFood() {
        System.out.println("[x] Escoge la comida: ");
        System.out.println("1. Vegetales\n2. Carne\n3. Ambos");

        int opcion = sc.nextInt();
        switch (opcion) {
            case 1: {
                amalimento = "Vegetales";
                setamalimento(amalimento);
                break;
            }
            case 2: {
                amalimento = "Carne";
                setamalimento(amalimento);
                break;
            }
            case 3: {
                amalimento = "Ambos";
                setamalimento(amalimento);
                break;
            }
            default:
                break;
        }
        return getamalimento();
    }
}
