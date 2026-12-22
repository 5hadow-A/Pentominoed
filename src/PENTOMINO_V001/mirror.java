package PENTOMINO_V001;

public class mirror {
    public int[][] Mirror(int s[][]){
        int[][] mirror = new int[s.length][s[0].length];
        for(int i = 0; i < s.length; i++){
            for(int j = 0; j < s[0].length; j++){
                mirror[i][s[0].length-1-j] = s[i][j];
            }
        }
        return mirror;
    }
}
