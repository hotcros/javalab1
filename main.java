import java.util.Arrays;

/**
 * Лабораторна робота №1. Варіант: C5=4, C7=2, C11=9.
 * Завдання: Матричний добуток (short) та середнє значення стовпців.
 */
public class main {

    public static void main(String[] args) {
        try {
            // Всі змінні задані у виконавчому методі [cite: 15]
            short[][] matrixA = {
                    {1, 2, 3},
                    {4, 5, 6}
            };
            short[][] matrixB = {
                    {7, 8},
                    {9, 10},
                    {11, 12}
            };

            System.out.println("Матриця A:");
            printMatrix(matrixA);
            System.out.println("Матриця B:");
            printMatrix(matrixB);

            // 1. Дія з матрицями: A * B
            short[][] matrixC = multiplyMatrices(matrixA, matrixB);
            System.out.println("Результуюча матриця C (A x B):");
            printMatrix(matrixC);

            // 2. Дія з матрицею C: Середнє значення стовпців
            double[] averages = calculateColumnAverages(matrixC);
            System.out.println("Середнє значення елементів кожного стовпця матриці C:");
            System.out.println(Arrays.toString(averages));

        } catch (IllegalArgumentException e) {
            System.err.println("Помилка у вхідних даних: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Виникла непередбачувана помилка: " + e.getMessage());
        }
    }

    /**
     * Множення двох матриць типу short.
     */
    public static short[][] multiplyMatrices(short[][] a, short[][] b) {
        if (a[0].length != b.length) {
            throw new IllegalArgumentException("Кількість стовпців A має дорівнювати кількості рядків B.");
        }

        int rowsA = a.length;
        int colsA = a[0].length;
        int colsB = b[0].length;
        short[][] result = new short[rowsA][colsB];

        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                int sum = 0;
                for (int k = 0; k < colsA; k++) {
                    sum += a[i][k] * b[k][j];
                }
                result[i][j] = (short) sum; // Приведення до short за умовою
            }
        }
        return result;
    }

    /**
     * Обчислення середнього значення кожного стовпця.
     */
    public static double[] calculateColumnAverages(short[][] matrix) {
        if (matrix.length == 0) return new double[0];

        int rows = matrix.length;
        int cols = matrix[0].length;
        double[] averages = new double[cols];

        for (int j = 0; j < cols; j++) {
            double sum = 0;
            for (int i = 0; i < rows; i++) {
                sum += matrix[i][j];
            }
            averages[j] = sum / rows;
        }
        return averages;
    }

    private static void printMatrix(short[][] matrix) {
        for (short[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }
}