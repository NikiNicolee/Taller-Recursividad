package Recursividad;

public class MetodosRecursivos {

    // 1. Factorial
    public int factorial(int n) {
        if (n <= 1)
            return 1;
        return n * factorial(n - 1);
    }

    // 2. Invertir número
    public void invertirNumero(int n) {
        if (n < 10) {
            System.out.print(n);
        } else {
            System.out.print(n % 10);
            invertirNumero(n / 10);
        }
    }

    // 3. Sumatoria armónica
    public double sumatoriaArmonica(int n) {
        if (n == 1)
            return 1.0;
        return (1.0 / n) + sumatoriaArmonica(n - 1);
    }

    // 4. Sumar dígitos
    public int sumarDigitos(int n) {
        if (n == 0)
            return 0;
        return (n % 10) + sumarDigitos(n / 10);
    }

    // 5. Sumatoria
    public int sumatoria(int n) {
        if (n <= 0)
            return 0;
        return n + sumatoria(n - 1);
    }

    // 6. Potencia
    public int potencia(int base, int exp) {
        if (exp == 0)
            return 1;
        return base * potencia(base, exp - 1);
    }

    // 7. M.C.D (Algoritmo de Euclides)
    public int mcd(int m, int n) {
        if (n == 0)
            return m;
        return mcd(n, m % n);
    }

    // 8. Copiar cadena
    public String copiarCadena(String original, int indice) {
        if (indice == original.length())
            return "";
        return original.charAt(indice) + copiarCadena(original, indice + 1);
    }

    // 9. Cociente mediante restas sucesivas
    public int cociente(int a, int b) {
        if (a < b)
            return 0;
        return 1 + cociente(a - b, b);
    }

    // 10. Multiplicación mediante sumas sucesivas
    public int multiplicacion(int a, int b) {
        if (b == 0)
            return 0;
        return a + multiplicacion(a, b - 1);
    }

    // 11. Suma de elementos de un arreglo
    public int sumaArreglo(int[] arr, int n) {
        if (n <= 0)
            return 0;
        return arr[n - 1] + sumaArreglo(arr, n - 1);
    }

    // 12. Suma de elementos de una matriz (m x n)
    public int sumaMatriz(int[][] mat, int fila, int col) {
        if (fila < 0)
            return 0;
        if (col < 0)
            return sumaMatriz(mat, fila - 1, mat[0].length - 1);
        return mat[fila][col] + sumaMatriz(mat, fila, col - 1);
    }

    // 13. Fibonacci hasta un límite
    public int fibonacci(int n) {
        if (n <= 1)
            return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // 14. Función de Ackermann
    public int ackermann(int m, int n) {
        if (m == 0)
            return n + 1;
        if (m > 0 && n == 0)
            return ackermann(m - 1, 1);
        return ackermann(m - 1, ackermann(m, n - 1));
    }
}