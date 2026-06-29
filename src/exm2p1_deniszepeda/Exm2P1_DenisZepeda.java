/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exm2p1_deniszepeda;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author MARY
 */
public class Exm2P1_DenisZepeda {

    /**
     * @param args the command line arguments
     */
    public static Random random = new Random();
    public static Scanner entry = new Scanner(System.in);

    public static void main(String[] args) {
        menu();
    }//fin de main

    public static void menu() {
        System.out.println("---------- [ MENU ] ----------");
        System.out.println("4) Salir");
        System.out.println("1) Ahorcado en Java");
        System.out.println("2) Suma de ZN: Versión Malvada ");
        System.out.println("3) Salir");
        System.out.println("Ingrese la opcion que desea seleccionar");
        int opc = entry.nextInt();
        switch (opc) {
            case 1:
                ahorcados();
                break;
            case 2:
                sumazn();
                break;
            case 3:
                System.out.println("Saliendo del Codigo");
                break;
            case 4:
                System.out.println("Saliendo del Codigo");
                break;

            default:
                System.out.println("Error Ingrese un numero que este dentro del rango establecido [1-2], 3 y 4 son para salir del codigo");
                menu();
                break;
        }//fin del switch
    }//fin del menu

    public static void ahorcados() {
        int level;

        String[] palabrasFacil = {"hangman", "scanner", "validar", "ceviche", "strings", "3arrays", "algebra", "program",
            "calculo", "chatgpt", "pokemon", "strokes", "11yonce", "adriana", "bonjovi", "gongoli"};
        String[] palabrasDificil = {"abc123bac321", "crabominable", "siguatepeque", "cadenascon12", "hollowknight",
            "thebattlecat", "ventiladores", "programacion", "eloteconatol", "alvaritodiaz", "reinapepiada"};
        String word;

        do {
            System.out.print("Ingrese la dificultad del juego (1. Facil. 2. Dificil) ");
            level = entry.nextInt();
            entry.nextLine();
            System.out.println("");
        } while (level != 1 && level != 2); //fin de while
        int vidasjugador;
        if (level == 1) {
            word = palabrasFacil[random.nextInt(palabrasFacil.length)];
            vidasjugador = 8;
        } else {
            word = palabrasDificil[random.nextInt(palabrasDificil.length)];
            vidasjugador = 10;
        }//fin de if

        char[] progresojug = new char[word.length()];
        for (int i = 0; i < progresojug.length; i++) {
            progresojug[i] = '_';
        }
        while (vidasjugador > 0 && !gano(progresojug)) {
            System.out.print("Vidas: " + vidasjugador);
            System.out.println("");
            System.out.println("Progreso");
            imprimirarregloprogreso(progresojug);
            System.out.println("Ingrese un caracter: ");
            String entryuser = entry.nextLine().toLowerCase();
            while (entryuser.length() != 1) {
                System.out.println("Error ingrese solamente un caracter");
                entryuser = entry.nextLine().toLowerCase();
            }
            char caracter = entryuser.charAt(0);
            boolean caracterencontrado = false;
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == caracter) {
                    progresojug[i] = caracter;
                    caracterencontrado = true;
                }//fin del if
            }//fin del for
            if (!caracterencontrado) {
                vidasjugador--;
                System.out.println("Letra incorrecta");
            } else {
                System.out.println("letra correcta");
            }

        }//fin del while 
        if (gano(progresojug)) {
            System.out.println("Felicidades, ganaste esta ronda en modo " + level + "la cadena era: " + word);
        } else {
            System.out.println("Perdiste, la palabra era: " + word);
        }

    }//fin de metodo de ahorcados

    public static void imprimirarregloprogreso(char[] progresojug) {
        for (int i = 0; i < progresojug.length; i++) {
            System.out.print(progresojug[i] + " ");
        }
    }

    public static boolean gano(char[] progresojug) {
        for (int i = 0; i < progresojug.length; i++) {
            if (progresojug[i] == '_') {
                return false;
            }
        }
        return true;
    }

    public static void sumazn() {
        int tamn;
        do {
            System.out.println("Ingrese un numero a la mtriz, que sea mayor o igual que 3 [1-3]");
            tamn = entry.nextInt();
        } while (tamn < 3);

        int[][] matriz = new int[tamn][tamn];
        llenarMatriz(matriz, 0, 0);
        int sumZ = sumar(matriz, 0, 0);
        int suman = SumarN(matriz, 0, 0);
        int sumaNinvertidaa = sumarNInvertidamatriz(matriz, 0, 0);
        int sumatablero = sumarTablero(matriz, 0, 0);
        System.out.println("Suma Z"+sumZ);
        System.out.println("Suma Z Invertida"+suman);
        System.out.println("Suma N Invertida"+sumaNinvertidaa);
        System.out.println("Suma Tablero"+sumatablero);
    }//fin de metodo de sumazn

    public static void llenarMatriz(int[][] matriz, int fila, int columna) {
        if (fila == matriz.length) {
            return;
        }
        matriz[fila][columna] = random.nextInt(10);
        if (columna == matriz.length-1) {
            llenarMatriz(matriz, fila + 1, 0);
        } else {
            llenarMatriz(matriz, columna + 1, 0);
        }
    }

    public static int sumar(int[][] matriz, int fila, int columna) {
        if (fila == matriz.length) {
            return 0;
        }
        int tamn = matriz.length;
        int suma = 0;

        if (fila == 1 || fila == tamn - 1 || columna == tamn - 1 - fila) {
            suma = matriz[fila][columna];

        }
        if (columna == tamn - 1) {
            return suma + sumarInvertida(matriz, fila + 1, 0);
        }
        return suma + sumarInvertida(matriz, fila, columna + 1);
    }

    public static int sumarInvertida(int[][] matriz, int fila, int columna) {
        if (fila == matriz.length) {
            return 0;
        }
        int tamn = matriz.length;
        int suma = 0;

        if (fila == 1 || fila == tamn - 1 || fila == columna) {
            suma = matriz[fila][columna];

        }
        if (columna == tamn - 1) {
            return suma + sumarInvertida(matriz, fila + 1, 0);
        }
        return suma + sumarInvertida(matriz, fila, columna + 1);
    }

    public static int SumarN(int[][] matriz, int fila, int columna) {
        if (fila == matriz.length) {
            return 0;
        }
        int tamn = matriz.length;
        int suma = 0;

        if (columna == 0 || columna == tamn - 1 || columna == fila) {
            suma = matriz[fila][columna];
        }
        if (columna == tamn - 1) {
            return suma + SumarN(matriz, fila + 1, 0);
        }
        return suma + SumarN(matriz, fila, columna + 1);
    }

    public static int sumarNmatriz(int[][] matriz, int fila, int columna) {
        if (fila == matriz.length) {
            return 0;
        }
        int tamn = matriz.length;
        int suma = 0;

        if (columna == 0 || columna == tamn - 1 || columna == tamn - 1 - fila) {
            suma = matriz[fila][columna];

        }
        if (columna == tamn - 1) {
            return suma + sumarNmatriz(matriz, fila + 1, 0);
        }
        return suma + sumarNmatriz(matriz, fila, columna + 1);
    }

    public static int sumarNInvertidamatriz(int[][] matriz, int fila, int columna) {
        if (fila == matriz.length) {
            return 0;
        }
        int tamn = matriz.length;
        int suma = 0;

        if (columna == 0 || columna == tamn - 1 || columna == tamn - 1 - fila) {
            suma = matriz[fila][columna];

        }
        if (columna == tamn - 1) {
            return suma + sumarNInvertidamatriz(matriz, fila + 1, 0);
        }
        return suma + sumarNInvertidamatriz(matriz, fila, columna + 1);
    }

    public static int sumarTablero(int[][] matriz, int fila, int columna) {
        if (fila == matriz.length) {
            return 0;
        }
        int tamn = matriz.length;
        int suma = 0;
        if ((fila + columna) % 2 == 0) {
            suma = matriz[fila][columna];
        }
        if (columna == tamn - 1) {
            return suma + sumarTablero(matriz, fila + 1, 0);
        }
        return suma + sumarTablero(matriz, fila, columna + 1);
    }
    
    
}
