package PENTOMINO_V001;
import java.util.ArrayList;
import java.util.Collections;

public class Randomizer {
    public String[] RandomString() {
        ArrayList<String> list = new ArrayList<String>();
        list.add("p_P");
        list.add("p_W");
        list.add("p_I");
        list.add("p_V");
        list.add("p_U");
        list.add("p_T");
        list.add("p_L");
        list.add("p_Y");

        Collections.shuffle(list);

        return list.toArray(new String[0]);
    }
}
