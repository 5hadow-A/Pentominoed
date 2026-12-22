package PENTOMINO_V001;

public class matrix {
    public String[][] Matrix() {
        int totalRows = 29;
        int totalCols = 12;

        String[][] matrix = new String[totalRows][totalCols];

        for(int i = 0; i < totalRows; i++) {
            for(int j = 0; j < totalCols; j++) {
                matrix[i][j] = " . ";
            }
        }
        return matrix;
    }
}
