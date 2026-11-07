package pract20;

class Matrix<T extends Number> {
    private final double[][] data;
    private final int rows, cols;

    public Matrix(T[][] arr) {
        rows = arr.length;
        cols = arr[0].length;
        data = new double[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                data[i][j] = arr[i][j].doubleValue();
    }
    public void print() {
        for (double[] row : data) {
            for (double val : row) System.out.printf("%5.1f\t", val);
            System.out.println();
        }
    }
    public Matrix<T> add(Matrix<T> o) {
        if (rows != o.rows || cols != o.cols)
            throw new IllegalArgumentException("Размеры не совпадают");
        Double[][] res = new Double[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                res[i][j] = data[i][j] + o.data[i][j];

        return new Matrix<>((T[][]) res);
    }

    public Matrix<Double> multiply(Matrix<T> o) {
        if (cols != o.rows)
            throw new IllegalArgumentException("Невозможно умножить");

        Double[][] res = new Double[rows][o.cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < o.cols; j++) {
                double sum = 0;
                for (int k = 0; k < cols; k++)
                    sum += data[i][k] * o.data[k][j];
                res[i][j] = sum;
            }
        }
        return new Matrix<>(res);
    }
    public Matrix<T> transpose() {
        Double[][] res = new Double[cols][rows];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                res[j][i] = data[i][j];
        return new Matrix<>((T[][]) res);
    }
}