package Recursividad;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MetodosRecursivos mr = new MetodosRecursivos();
        int opcion;

        do {
            System.out.println("\n--- TALLER DE RECURSIVIDAD ---");
            System.out.println("1. Factorial");
            System.out.println("2. Invertir número");
            System.out.println("3. Sumatoria armónica (1 + 1/2 + ...)");
            System.out.println("4. Sumar dígitos de un número");
            System.out.println("5. Sumatoria hasta N");
            System.out.println("6. Potencia (base^exp)");
            System.out.println("7. Máximo Común Divisor (MCD)");
            System.out.println("8. Copiar cadena");
            System.out.println("9. Cociente (restas sucesivas)");
            System.out.println("10. Multiplicación (sumas sucesivas)");
            System.out.println("11. Suma de arreglo");
            System.out.println("12. Suma de matriz");
            System.out.println("13. Serie Fibonacci");
            System.out.println("14. Función de Ackermann");
            System.out.println("0. Salir");
            System.out.print("Elija una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese número: ");
                    int n1 = sc.nextInt();
                    System.out.println("Factorial: " + mr.factorial(n1));
                    break;

                case 2:
                    System.out.print("Ingrese número: ");
                    int n2 = sc.nextInt();
                    System.out.print("Invertido: ");
                    mr.invertirNumero(n2);
                    System.out.println();
                    break;

                case 3:
                    System.out.print("Ingrese N: ");
                    int n3 = sc.nextInt();
                    System.out.println("Resultado: " + mr.sumatoriaArmonica(n3));
                    break;

                case 4:
                    System.out.print("Ingrese número: ");
                    int n4 = sc.nextInt();
                    System.out.println("Suma de dígitos: " + mr.sumarDigitos(n4));
                    break;

                case 5:
                    System.out.print("Ingrese N: ");
                    int n5 = sc.nextInt();
                    System.out.println("Sumatoria: " + mr.sumatoria(n5));
                    break;

                case 6:
                    System.out.print("Base: ");
                    int b = sc.nextInt();
                    System.out.print("Exponente: ");
                    int e = sc.nextInt();
                    System.out.println("Resultado: " + mr.potencia(b, e));
                    break;

                case 7:
                    System.out.print("Número M: ");
                    int m7 = sc.nextInt();
                    System.out.print("Número N: ");
                    int n7 = sc.nextInt();
                    System.out.println("MCD: " + mr.mcd(m7, n7));
                    break;

                case 8:
                    sc.nextLine(); // Limpiar buffer
                    System.out.print("Ingrese cadena: ");
                    String cad = sc.nextLine();
                    System.out.println("Copia: " + mr.copiarCadena(cad, 0));
                    break;

                case 9:
                    System.out.print("Dividendo: ");
                    int a9 = sc.nextInt();
                    System.out.print("Divisor: ");
                    int b9 = sc.nextInt();
                    System.out.println("Cociente: " + mr.cociente(a9, b9));
                    break;

                case 10:
                    System.out.print("Número A: ");
                    int a10 = sc.nextInt();
                    System.out.print("Número B: ");
                    int b10 = sc.nextInt();
                    System.out.println("Multiplicación: " + mr.multiplicacion(a10, b10));
                    break;

                case 11:
                    System.out.print("Cantidad de elementos: ");
                    int cant = sc.nextInt();
                    int[] arr = new int[cant];
                    for (int i = 0; i < cant; i++) {
                        System.out.print("Elemento [" + i + "]: ");
                        arr[i] = sc.nextInt();
                    }
                    System.out.println("Suma del vector: " + mr.sumaArreglo(arr, cant));
                    break;

                case 12:
                    System.out.print("Filas: ");
                    int f = sc.nextInt();
                    System.out.print("Columnas: ");
                    int c = sc.nextInt();
                    int[][] mat = new int[f][c];
                    for (int i = 0; i < f; i++) {
                        for (int j = 0; j < c; j++) {
                            System.out.print("Matriz[" + i + "][" + j + "]: ");
                            mat[i][j] = sc.nextInt();
                        }
                    }
                    System.out.println("Suma de matriz: " + mr.sumaMatriz(mat, f - 1, c - 1));
                    break;

                case 13:
                    System.out.print("Límite de la serie: ");
                    int lim = sc.nextInt();
                    System.out.println("Serie de Fibonacci:");
                    for (int i = 0; i <= lim; i++) {
                        int fib = mr.fibonacci(i);
                        if (fib > lim)
                            break;
                        System.out.print(fib + " ");
                    }
                    System.out.println();
                    break;

                case 14:
                    System.out.print("Valor m: ");
                    int am = sc.nextInt();
                    System.out.print("Valor n: ");
                    int an = sc.nextInt();
                    System.out.println("Ackermann: " + mr.ackermann(am, an));
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}