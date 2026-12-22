package PENTOMINO_V001;

public class Movement_Slider {

    public boolean compare(int[][]m1,int[][]m2){
        if(m1.length!=m2.length || m1[0].length!=m2[0].length){
            return false;
        }
        for(int i=0;i<m1.length;i++){
            for(int j=0;j<m1[0].length;j++){
                if(m1[i][j]!=m2[i][j]){
                    return false;
                }
            }
        }
        return true;
    }
    public int[] R_slider(String[][] store, String[][] matrix, int[][] original, int[][] rotated, int RowCount, int ColumnCount) {
        rotationability rotationability = new rotationability();

        //kick table
        int priority_order[][] = {{0,-1},{0,1},{-1,0},{-1,-1},{-1,1},{-2,0},{0,-2},{0,2},{-2,-1},{-2,+1},{-1,-2},{-1,+2}};
        if(compare(original, rotated)){
            int[] slided = {RowCount,ColumnCount};
            System.out.println("\n\n\n\nCHANGE DIDNT HAPPEN");
            return slided;
        }
        for(int i[] : priority_order){
            int testR = RowCount + i[0];
            int testC =  ColumnCount + i[1];
            if(rotationability.isRotationable(store, matrix, original, rotated, testR, testC)){
                int[] slided = {testR, testC};
                return slided;
            }
        }
//        for(int i  = 0; i <= 2; i++){
//            for(int j  = 1; j <= 2; j++){
//                int testr =  RowCount + i;
//                int testc =  ColumnCount +j;
//                if(rotationability.isRotationable(matrix,original, rotated, testr, testc)){
//                    int[] slided = {testr, testc};
//                    return slided ;
//                }
//            }
//            for(int j  = -1; j >= -2; j--){
//                int testr =  RowCount + i;
//                int testc =  ColumnCount +j;
//                if(rotationability.isRotationable(matrix,original, rotated, testr, testc)){
//                    int[] slided = {testr, testc};
//                    return slided ;
//                }
//            }
//        }
//        for(int i  = 0; i >= -2; i--){
//            for(int j  = 1; j <= 2; j++){
//                int testr =  RowCount + i;
//                int testc =  ColumnCount +j;
//                if(rotationability.isRotationable(matrix,original, rotated, testr, testc)){
//                    int[] slided = {testr, testc};
//                    return slided ;
//                }
//            }
//            for(int j  = -1; j >= -2; j--){
//                int testr =  RowCount  + i;
//                int testc =  ColumnCount +j;
//                if(rotationability.isRotationable(matrix,original, rotated, testr, testc)){
//                    int[] slided = {testr, testc};
//                    return slided ;
//                }
//            }
        //}
        return null;
    }
    public int[] M_slider(String[][] store, String[][] matrix, int[][] original,int[][] mirrored,  int RowCount, int ColumnCount) {
        Mirrorability mirrorability = new Mirrorability();
        //kick table
        int priority_order[][] = {{0,-1},{0,1},{-1,0},{-1,-1},{-1,1},{-2,0},{0,-2},{0,2},{-2,-1},{-2,+1},{-1,-2},{-1,+2}};
        if(compare(original, mirrored)){
            int[] slided = {RowCount,ColumnCount};
            System.out.println("\n\n\n\nCHANGE DIDNT HAPPEN");
            return slided;
        }
        for(int i[] : priority_order){
            int testR = RowCount + i[0];
            int testC =  ColumnCount + i[1];
            if(mirrorability.isMirrorable(store, matrix, original, mirrored, testR, testC)){
                int[] slided = {testR, testC};
                return slided;
            }
        }
        return null;
    }
}
