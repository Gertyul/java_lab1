package org.example;
import java.util.Arrays;

public class MatrixOperations {

    /**
     * Виконує матричний добуток C = A * B та обчислює суму найбільших елементів кожного рядка матриці C.
     * @param args Аргументи командного рядка (не використовуються).
     */
    public static void main(String[] args) {
        // Оголошення та ініціалізація матриць A та B (тип double)
        double[][] matrixA = {
                {1.0, 2.5},
                {3.0, 4.0},
                {5.5, 6.0}
        };

        double[][] matrixB = {
                {7.0, 8.0, 9.5},
                {10.0, 11.5, 12.0}
        };

        double[][] matrixC = null;
        double sumOfMaxRowElements = 0.0;

        // Виведення вихідних матриць
        System.out.println("Матриця A:");
        printMatrix(matrixA);
        System.out.println("Матриця B:");
        printMatrix(matrixB);
        System.out.println("---");


        // 1. Дія з матрицями: Обчислення C = A * B (Матричний добуток)
        try {
            matrixC = multiplyMatrices(matrixA, matrixB);
            System.out.println("1. Результат матричного добутку C = A * B:");
            printMatrix(matrixC);

            // 2. Дія з результуючою матрицею C: Обчислити суму найбільших елементів кожного рядка
            sumOfMaxRowElements = calculateSumOfMaxRowElements(matrixC);
            System.out.println("2. Сума найбільших елементів кожного рядка матриці C: " + sumOfMaxRowElements);

        } catch (IllegalArgumentException e) {
            System.err.println("Помилка під час виконання матричного добутку: " + e.getMessage());
            System.out.println("Матриця C не була обчислена.");
        } catch (NullPointerException e) {
            System.err.println("Помилка: Спроба доступу до неініціалізованої матриці C.");
        } catch (Exception e) {
            System.err.println("Невідома помилка: " + e.getMessage());
        }
    }

    /**
     * Обчислює матричний добуток двох матриць.
     * @param A Перша матриця.
     * @param B Друга матриця.
     * @return Результуюча матриця C = A * B.
     * @throws IllegalArgumentException Якщо кількість стовпців A не дорівнює кількості рядків B.
     */
    public static double[][] multiplyMatrices(double[][] A, double[][] B) {
        if (A == null || B == null || A.length == 0 || B.length == 0 || A[0].length == 0 || B[0].length == 0) {
            throw new IllegalArgumentException("Матриці не можуть бути порожніми або null.");
        }

        int rowsA = A.length;
        int colsA = A[0].length;
        int rowsB = B.length;
        int colsB = B[0].length;

        if (colsA != rowsB) {
            throw new IllegalArgumentException(
                    "Кількість стовпців першої матриці (" + colsA +
                            ") повинна дорівнювати кількості рядків другої матриці (" + rowsB +
                            ") для виконання добутку."
            );
        }

        double[][] C = new double[rowsA][colsB];

        // Алгоритм матричного добутку
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) { // Або rowsB
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        return C;
    }

    /**
     * Обчислює суму найбільших елементів кожного рядка матриці.
     * @param matrix Матриця C.
     * @return Сума найбільших елементів рядків.
     * @throws IllegalArgumentException Якщо матриця порожня або має рядки нульової довжини.
     */
    public static double calculateSumOfMaxRowElements(double[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            throw new IllegalArgumentException("Матриця не може бути null або порожньою.");
        }

        double totalSum = 0.0;

        for (int i = 0; i < matrix.length; i++) {
            if (matrix[i] == null || matrix[i].length == 0) {
                // Хоча для прямокутних матриць це не має статися після множення,
                // обробляємо як потенційний виняток.
                throw new IllegalArgumentException("Рядок " + i + " є порожнім або null.");
            }

            double maxInRow = matrix[i][0]; // Ініціалізуємо максимальний елемент першим елементом рядка

            // Пошук найбільшого елемента в поточному рядку
            for (int j = 1; j < matrix[i].length; j++) {
                if (matrix[i][j] > maxInRow) {
                    maxInRow = matrix[i][j];
                }
            }

            totalSum += maxInRow;
        }

        return totalSum;
    }

    /**
     * Допоміжний метод для виведення матриці на екран.
     * @param matrix Матриця для виведення.
     */
    public static void printMatrix(double[][] matrix) {
        if (matrix == null) {
            System.out.println("Матриця: null");
            return;
        }
        for (double[] row : matrix) {

            System.out.println(Arrays.toString(row));
        }
    }
}