package ejersistemaseguridad.interfaz;

import ejersistemaseguridad.sistema.Sistema;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        String nombreSistema;
        int opc;
        Sistema sistemas[] = new Sistema[1];
        int indice = 0;
        Scanner sc = new Scanner(System.in);
        do {
            menu();
            opc = Integer.parseInt(sc.nextLine());
            switch (opc) {
                case 1: {
                    if (indice < sistemas.length) {
                        System.out.println("Ingrese el nombre del sistema");
                        nombreSistema = sc.nextLine();
                        sistemas[indice] = new Sistema(nombreSistema);
                        indice++;
                        System.out.println("Sistema registrado");
                    } else {
                        System.out.println("No existe espacio disponible");
                    }
                }
                break;
                case 2: {
                    if (indice > 0) {
                        System.out.println(" Registro Intentos fallidos ");
                        for (int i = 0; i < sistemas.length; i++) {
                            if (sistemas[i] != null) {
                                sistemas[i].registarIntentoFallido();
                            }
                        }
                    } else {
                        System.out.println("No existen sistemas registrados");
                    }
                }
                break;
                case 3: {
                    if (indice > 0) {
                        System.out.println(" Reiniciar contador ");
                        for (int i = 0; i < sistemas.length; i++) {
                            if (sistemas[i] != null) {
                                sistemas[i].reiniciarContador();
                            }
                        }
                    } else {
                        System.out.println("No existen sistemas registrados");
                    }
                }
                break;
                case 4: {
                    if (indice > 0) {
                        System.out.println(" Estado de sistemas ");
                        for (int i = 0; i < sistemas.length; i++) {
                            if (sistemas[i] != null) {
                                System.out.println("Sistema "+sistemas[i].getNombreSistema());
                                sistemas[i].mostrarEstado();
                                System.out.println("-------------------");
                            }
                        }
                    } else {
                        System.out.println("No existen sistemas registrados");
                    }
                }
                break;
                case 5: {
                    System.out.println("Fin del programa");
                }
                break;
                default:
                    System.out.println("Opcion incorrecta");
            }
        } while (opc != 5);
    }
    public static void menu() {
        System.out.println("Seleccione una opcion: ");
        System.out.println("******** MENU ********");
        System.out.println("1. Registrar sistema");
        System.out.println("2. Registrar intento fallido");
        System.out.println("3. Reiniciar contador");
        System.out.println("4. Mostrar estado");
        System.out.println("5. Salir");

    }
}