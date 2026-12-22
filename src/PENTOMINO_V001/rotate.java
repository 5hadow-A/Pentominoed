package PENTOMINO_V001;

public class rotate {
    //clockwise
    public int[][] rotateRight(int[][] s){
        int[][] rotated = new int[s[0].length][s.length];
        for(int i = 0; i < s.length; i++){
            for(int j = 0; j < s[0].length; j++){
                rotated[j][s.length - 1 - i] = s[i][j];
            }
        }
        return rotated;
    }
    //counter-clockwise
    public int[][] rotateLeft(int[][] s){
        int[][] rotated = new int[s[0].length][s.length];
        for(int i = 0; i < s.length; i++){
            for(int j = 0; j < s[0].length; j++){
                rotated[s[0].length-1-j][i] = s[i][j];
            }
        }
        return rotated;
    }
}
