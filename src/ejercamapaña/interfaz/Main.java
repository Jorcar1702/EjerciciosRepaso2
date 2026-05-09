package ejercamapaña.interfaz;

import ejercamapaña.digitales.CampañaDigital;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        String nombre;
        int clics, conversiones;
        int indice = 0;
        final int Max = 2;
        int opc;
        int posicion;
        boolean encontro;

        CampañaDigital campanas[] = new CampañaDigital[Max];
        Scanner sc = new Scanner(System.in);
        do {

            menu();
            opc = Integer.parseInt(sc.nextLine());
            switch (opc) {
                case 1: {
                    if (indice < Max) {
                        System.out.println("Ingrese el nombre de campaña");
                        nombre = sc.nextLine();
                        System.out.println("Ingrese la cantidad de clics");
                        clics = Integer.parseInt(sc.nextLine());
                        System.out.println("Ingrese la cantidad de conversiones");
                        conversiones = Integer.parseInt(sc.nextLine());
                        campanas[indice] = new CampañaDigital(nombre, clics, conversiones);
                        indice++;
                    } else {
                        System.out.println("No existe memoria suficiente");
                    }
                }
                break;

                case 2: {
                    if (indice > 0) {
                        System.out.println("Ingrese el indice a consultar ");
                        posicion = Integer.parseInt(sc.nextLine());
                        encontro = false;

                        for (int i = 0; i < indice; i++) {
                            if (i == posicion) {
                                System.out.println("Campaña: " + campanas[i].getNombreCampana());
                                System.out.println("Clics: " + campanas[i].getClics());
                                System.out.println("Conversiones: " + campanas[i].getConversiones());
                                System.out.printf("Tasa conversion: %.2f\n" , campanas[i].tasaconvencional() );
                                encontro = true;
                                break;
                            }
                        }
                        if (!encontro) {
                            System.out.println("Indice incorrecto");
                        }
                    } else {
                        System.out.println("No existen campañas registradas");
                    }
                }
                break;
                case 3: {
                    System.out.println("Fin del programa");
                }
                break;
                default:
                    System.out.println("Opcion incorrecta");
            }
        } while (opc != 3);
    }

    public static void menu() {

        System.out.println("********MENU*******");
        System.out.println("1. Crear Campaña digital");
        System.out.println("2. Mostrar reportes");
        System.out.println("3. Salir");
        System.out.println("Seleccione una opcion");
    }
}