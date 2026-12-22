package PENTOMINO_V001;

public class Mirrorability {
    public boolean isMirrorable(String[][]Matrix_blank, String[][] matrix, int[][] original, int[][] mirrored, int rowCount, int Colcount){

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
        String[][] matrix_new = Matrix_blank;


        for(int i = 0; i < mirrored.length ; i++){
            for(int j = 0; j < mirrored[0].length ; j++){
                if(mirrored[i][j] == 0){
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
