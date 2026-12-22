package PENTOMINO_V001;

public class rotationability {
    public boolean isRotationable(String[][]Matrix_blank, String[][] matrix, int[][] original, int[][] rotated, int rowCount, int Colcount){

        for (int i = 0; i < original.length; i++) {
            for (int j = 0; j < original[i].length; j++) {

                if (original[i][j] == 0) {
                    continue;
                }

                int Mrow = rowCount + i;
                int Mcol = Colcount + j;

                if (Mrow < 0 || Mrow >= matrix.length ||
                        Mcol < 0 || Mcol >= matrix[0].length) {
                    return false;
                }
            }
        }


//        clear_to_rotate ctr = new clear_to_rotate();
//        String[][] matrix_new = new String[matrix.length][];
//
//        for (int i = 0; i < matrix.length; i++) {
//            matrix_new[i] = matrix[i].clone();
//        }
//        matrix_new = ctr.clear(matrix_new, original, rowCount, Colcount);

        String[][] matrix_new = Matrix_blank;


        for(int i = 0; i < rotated.length ; i++){
            for(int j = 0; j < rotated[0].length ; j++){
                if(rotated[i][j] == 0){
                    continue;
                }
                int Mrow = rowCount + i;
                int Mcol = Colcount + j;
                if(Mrow < 0 || Mrow >= matrix_new.length || Mcol < 0 || Mcol >= matrix_new[0].length){
                    return false;
                }
                if(matrix_new[Mrow][Mcol].equals("[ ]")){
                    return false;
                }

            }
        }
        return true;
    }

}
