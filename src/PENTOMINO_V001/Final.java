package PENTOMINO_V001;


public class Final {

    static String[][] copyMatrix(String[][] source) {
        String[][] copy = new String[source.length][];

        for (int i = 0; i < source.length; i++) {
            copy[i] = source[i].clone();
        }

        return copy;
    }

    public static boolean checkLeft(String[][] s, int x, int[][] n, int y, int rc) {
        int offset = (n[0].length - 1) / 2;

        for (int i = 0; i < n.length; i++) {
            for (int j = 0; j < n[0].length; j++) {
                if (n[i][j] == 1) {
                    int boardCol = x - offset + j;

                    if (boardCol < 0) return false;

                    if (i + rc >= 0 && i + rc < s.length) {
                        if (s[i + rc][boardCol].equals("[ ]")) {
                            if (!(j - 1 >= 0 && n[i][j - 1] == 1)) {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public static boolean checkRight(String[][] s, int x, int[][] n, int y, int rc) {
        int offset = (n[0].length - 1) / 2;

        for (int i = 0; i < n.length; i++) {
            for (int j = 0; j < n[0].length; j++) {
                if (n[i][j] == 1) {
                    int boardCol = x - offset + j;

                    if (boardCol >= s[0].length) return false;

                    if (i + rc >= 0 && i + rc < s.length) {
                        if (s[i + rc][boardCol].equals("[ ]")) {
                            if (!(j + 1 < n[0].length && n[i][j + 1] == 1)) {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
    public static void main(input input, int speed ) {

        System.out.print("\033c");
        //greenery spread here too
        System.out.print("\033[92m");
        System.out.flush();
        int score = 0;
        int combo = 0;

        int var_Speed = 16;
        long LIG = System.currentTimeMillis();//Last Iteration due to gravity
        long delayLock = 800;
        long DELAY = 0;
        long gravity = speed / 2;

        int corrections = 0;

        String[][] new_Matrix;

        boolean running = true;
        String padding = "                                                            ";
        Randomizer r = new Randomizer();
        pieces p = new pieces();
        matrix accept = new matrix();
        String[][] matrix = accept.Matrix();
        boolean HTouchShapeR = true;




        System.out.println("\n\n\n\n\n\n\n\n\n");

//        for (int i = 4; i < matrix.length; i++) {
//            String[] row = matrix[i];
//            System.out.print(padding);
//
//            for (String element : row) {
//                System.out.print(element);
//            }
//
//            System.out.println();
//        }

        StringBuilder frameBuffer = new StringBuilder();
        Queued q = new Queued();

        String[] st;

        //rotation
        rotate rot = new rotate();
        rotationability isRotation = new rotationability();


        int rowCount = 0;
        int movecountCol = 5;
        String[][] storeMatrix = copyMatrix(matrix);

        while (running) {


            boolean lM = false,
                    rM = false,
                    lrM = false,
                    rrM = false,
                    sM = false,
                    mM = false;

            //System.out.println("Running");
            HTouchShapeR = true;
            int oldcol = movecountCol;
            int oldRow = rowCount;
            new_Matrix = copyMatrix(matrix);

            frameBuffer.setLength(0);
            frameBuffer.append("\033[H");
            frameBuffer.append("\n\n\n\n\n\n\n\n\n\n\n");

            if (q.queue.size() < 8) {
                st = r.RandomString();

                for (String element : st) {
                    int[][] Shape = switch (element) {
                        case "p_P" -> p.p_P;
                        case "p_W" -> p.p_W;
                        case "p_I" -> p.p_I;
                        case "p_V" -> p.p_V;
                        case "p_U" -> p.p_U;
                        case "p_T" -> p.p_T;
                        case "p_L" -> p.p_L;
                        case "p_Y" -> p.p_Y;
                        default -> throw new IllegalArgumentException("Invalid shape");
                    };

                    if (q.queue.size() >= 15)
                        break;

                    q.queue.add(Shape);
                }
            }
            int[][] oldQ = q.queue.peek();


                if (input.harddownpressed[0]) input.leftpressed[0] = input.rightpressed[0] = input.rotateleftpressed[0] = input.rotaterightpressed[0] = input.mirrorpressed[0] = false;


                //left and right
            if (input.leftpressed[0]) {
                if (checkLeft(storeMatrix, movecountCol - 1, q.queue.peek(), q.queue.peek().length, rowCount)) {
                    movecountCol--;
                    if (DELAY != 0)
                        lM = true;
                }
                input.leftpressed[0] = false;
//                else if(movecountCol == 0){
//                    int counter0 =0;
//                    for (int i = 0; i < q.queue.peek().length; i++) {
//                        if(matrix[rowCount + i][0].equals(" . ")){
//                            counter0++;
//                        }
//                    }
//                    if(counter0 == q.queue.peek().length){
//                        for (int i = 0; i < q.queue.peek().length; i++) {
//                            for (int j = 0; j < q.queue.peek()[0].length -1 ; j++) {
//                                matrix[rowCount + i][j] = matrix[rowCount + i][j + 1];
//                                matrix[rowCount + i][j+1] = " . ";
//                            }
//                        }
//                    }
//
//                }
            }

            if (input.rightpressed[0] && HTouchShapeR) {
                if (checkRight(storeMatrix, movecountCol + 1, q.queue.peek(), q.queue.peek().length, rowCount)) {
                    movecountCol++;
                    if (DELAY != 0)
                        rM = true;
                }

                input.rightpressed[0] = false;

            }
            if(input.rotateleftpressed[0] ) {
                int[][] original = q.queue.peek();
                int[][] rotated = rot.rotateLeft(original);

                if (isRotation.isRotationable(storeMatrix, matrix, original, rotated, rowCount, movecountCol - (original[0].length - 1) / 2)) {
//                    new_Matrix = ctr.clear(matrix, original, rowCount, movecountCol - (original[0].length - 1) / 2);
                    //new_Matrix = ctr.rotate(new_Matrix, original, rotated, rowCount, movecountCol);
                    q.queue.remove();
                    q.queue.addFirst(rotated);

                    if (DELAY != 0)
                        lrM = true;

                }
                else {
                    Movement_Slider slider = new Movement_Slider();
                    int[] safeRC = slider.R_slider(storeMatrix, matrix, original, rotated, rowCount, movecountCol - (original[0].length - 1) / 2);
                    if (safeRC != null) {
//                        new_Matrix = ctr.clear(matrix, original, rowCount, movecountCol - (original[0].length - 1) / 2);
                        //new_Matrix = ctr.rotate(new_Matrix, original, rotated, safeRC[0], safeRC[1]);
                        rowCount = safeRC[0];
                        movecountCol = safeRC[1] + (rotated[0].length - 1) / 2;;
                        q.queue.remove();
                        q.queue.addFirst(rotated);

                        if (DELAY != 0)
                            lrM = true;

                    }

                }
                input.rotateleftpressed[0] = false;

            }

            else if (input.rotaterightpressed[0]) {

                int[][] original = q.queue.peek();
                int[][] rotated = rot.rotateRight(original);

                if (isRotation.isRotationable(storeMatrix, matrix, original, rotated, rowCount, movecountCol - (original[0].length - 1) / 2)) {
//                    new_Matrix = ctr.clear(matrix, original, rowCount, movecountCol - (original[0].length - 1) / 2);
                    //new_Matrix = ctr.rotate(new_Matrix, original, rotated, rowCount, movecountCol);
                    q.queue.remove();
                    q.queue.addFirst(rotated);

                    if (DELAY != 0)
                        rrM = true;

                }
                else {
                    Movement_Slider slider = new Movement_Slider();
                    int[] safeRC = slider.R_slider(storeMatrix, matrix, original, rotated, rowCount, movecountCol - (original[0].length - 1) / 2);
                    if (safeRC != null) {
//                        new_Matrix = ctr.clear(matrix, original, rowCount, movecountCol - (original[0].length - 1) / 2);
                        //new_Matrix = ctr.rotate(new_Matrix, original, rotated, safeRC[0], safeRC[1]);
                        rowCount = safeRC[0];
                        movecountCol = safeRC[1] + (rotated[0].length - 1) / 2;
                        q.queue.remove();
                        q.queue.addFirst(rotated);

                        if (DELAY != 0)
                            rrM = true;

                    }

                }
                input.rotaterightpressed[0] = false;
            }



            //Mirror
            else if(input.mirrorpressed[0]){
                mirror mirror = new mirror();
                int[][] original = q.queue.peek();
                int[][] mirrored = mirror.Mirror(original);

                if (isRotation.isRotationable(storeMatrix, matrix, original, mirrored, rowCount, movecountCol - (original[0].length - 1) / 2)) {
                    q.queue.remove();
                    q.queue.addFirst(mirrored);
                }
                else{
                    Movement_Slider slider = new Movement_Slider();
                    int[] safeRC = slider.R_slider(storeMatrix, matrix, original, mirrored, rowCount, movecountCol - (original[0].length - 1) / 2);
                    if (safeRC != null) {
//                        new_Matrix = ctr.clear(matrix, original, rowCount, movecountCol - (original[0].length - 1) / 2);
                        //new_Matrix = ctr.rotate(new_Matrix, original, rotated, safeRC[0], safeRC[1]);
                        rowCount = safeRC[0];
                        movecountCol = safeRC[1] + (mirrored[0].length - 1) / 2;
                        q.queue.remove();
                        q.queue.addFirst(mirrored);

                        if (DELAY != 0)
                            mM = true;

                    }

                }
                input.mirrorpressed[0] = false;



            }

            matrix = copyMatrix(new_Matrix);

            //Hard-drop
            if(input.harddownpressed[0]){
                gravity = 0;
                var_Speed = 0;
                score += 2;
            }
            //soft drop
            else if(input.softdownpressed[0]){
                //System.out.println("Soft:"+input.softdownpressed[0]);
                gravity /= 100;
                if (DELAY != 0)
                    sM = true;
                input.softdownpressed[0] = false;
                score += 1;
            }
            else{
                gravity = speed;
                var_Speed = 16;

            }

            //gravity reset
            if (!lM && !rM && !lrM && !rrM && !mM &&
                    System.currentTimeMillis() - LIG >= gravity && DELAY == 0) {
                rowCount++;
                LIG = System.currentTimeMillis();
            }

            int counter;

            //CLEAR THE EXTRA PIECES

            counter = 0;

            for (int[] row : oldQ) {
                int x = oldcol - (row.length - 1) / 2;
                int tempRow = oldRow + counter;

                for (int cell : row) {
                    if (cell != 0 && tempRow >= 0 && tempRow < matrix.length && x >= 0 && x < matrix[0].length) {
                        matrix[tempRow][x] = " . ";
                    }
                    x++;
                }

                counter++;
            }

            // CLEAR THE PREVIOUS FALLING-PIECE ROWS
//            if (rowCount > 0) {
//                counter = 0;
//
//                for (int[] row : q.queue.peek()) {
//                    int x = oldcol - (row.length - 1) / 2;
//                    for (int cell : row) {
//                        if (cell != 0) {
//                            matrix[rowCount - 1 + counter][x] = " . ";
//                        }
//                        x++;
//                    }
//                    counter++;
//                }
//            }
                int[][] cur = q.queue.peek();
                for (int i = 0; i < cur.length; i++)
                    for (int j = 0; j < cur[0].length; j++)
                        if (cur[i][j] == 1 && rowCount + i < matrix.length && matrix[rowCount + i][movecountCol - (cur[0].length - 1) / 2 + j].equals("[ ]")) { rowCount--; i = 9; break; }

            int piece_length = q.queue.peek().length;

            for(int i = q.queue.peek().length-1 ; i >= 0; i-- ){
                int counterOf_0 = 0;
                for(int j = 0; j < q.queue.peek()[0].length; j++ ){
                    if(q.queue.peek()[i][j] == 0) {
                        counterOf_0++;
                    }
                }
                if(counterOf_0 == q.queue.peek()[0].length){
                    piece_length--;
                }
                else
                    break;
            }

                if (rowCount + piece_length > matrix.length)
                    rowCount = matrix.length - piece_length;

            // PLACE CURRENT PIECE
            if (rowCount + piece_length <= matrix.length ) {
                counter = 0;

                for (int[] row : q.queue.peek()) {

                    int x = movecountCol - (row.length - 1)/2;

                    for (int cell : row) {
                        if (cell != 0) {
                            matrix[rowCount + counter][x] = "[ ]";
                        }
                        x++;
                    }

                    counter++;
                }
            }

//            System.err.println("rowCount=" + rowCount + " piece=" + q.queue.peek()[0].length);

            int totalShowed = 0;
            int pCount = 1;
            String preview[] = new String[1+5+1+5+1+5];
            for(int i = 0; i < 18; i+=6){
                preview[i] = "                                  ";
            }
            for(int[][] element : q.queue){
                if(totalShowed++ == 0){
                    continue;
                }
                if(totalShowed > 4 && pCount >= preview.length){
                    break;
                }
                int[][] preview_element = new int[element.length][element[0].length];
                Movement_Slider slider  = new Movement_Slider();
                if(slider.compare(p.p_I, element))
                    preview_element = p.pp_I;
                if(slider.compare(p.p_T, element))
                    preview_element = p.pp_T;
                if(slider.compare(p.p_V, element))
                    preview_element = p.pp_V;
                if(slider.compare(p.p_Y, element))
                    preview_element = p.pp_Y;
                if(slider.compare(p.p_P, element))
                    preview_element = p.pp_P;
                if(slider.compare(p.p_W, element))
                    preview_element = p.pp_W;
                if(slider.compare(p.p_U, element))
                    preview_element = p.pp_U;
                if(slider.compare(p.p_L, element))
                    preview_element = p.pp_L;
                for(int cell[] : preview_element) {
                    String cell_sub = "";
                    for(int i : cell){
                        if( i == 0)
                            cell_sub += "   ";
                        else
                            cell_sub += "[ ]";
                    }
                    preview[pCount] = cell_sub;
                    pCount += (pCount + 1) % 6 == 0 ? 2 : 1;

                }
                while(pCount < totalShowed * 6 - 5 - 1){
                    preview[pCount++] = "                                  ";
                }

            }



            // ANIMATION

            for (int i = 4; i < matrix.length; i++) {
                String[] row = matrix[i];

                if(i == 4 + 2)
                    frameBuffer.append("                                              SCORE         ");
                else if(i == 4 + 3)
                    frameBuffer.append((" ".repeat(46) + score + " ".repeat((63-48-1-Integer.toString(score).length()))));

                else if(i == 4 + 4) {
                    String comboText = combo > 0 ? "COMBO x" + combo : "COMBO --";
                    frameBuffer.append(" ".repeat(46) + comboText + " ".repeat(Math.max(0, 14 - comboText.length())));
                }
                else
                    frameBuffer.append(padding);

                frameBuffer.append("<|");

                for (String element : row) {
                    frameBuffer.append(element);
                }
                frameBuffer.append("|>");


                if(i == 10)
                    frameBuffer.append("      QUEUE");
                if(i >= 11){
                    frameBuffer.append("    "+preview[i-11]);
                }


                frameBuffer.append("\n");
            }

            frameBuffer.append(padding + " --------------------------------------\n");

            System.out.print(frameBuffer);
            System.out.flush();

            //System.out.println(
//                    "time=" + System.currentTimeMillis() +
//                            " LIG=" + LIG +
//                            " diff=" + (System.currentTimeMillis() - LIG) +
//                            " gravity=" + gravity
//            );

            int[][] s = q.queue.peek();
            int adjust = (q.queue.peek()[0].length - 1) / 2;

            //HORIZONTAL COLLISION
            for(int j = 0; j < s.length; j++ ){
                int c = 0;
                for(int i = 0; i < s[0].length-1; i++){
                    if(s[j][i] == 1 && s[j][i+1] == 0){
                        if(rowCount + j > 0 && rowCount + j <matrix.length && movecountCol - adjust + c + 1 >=0 && movecountCol - adjust + c + 1 < matrix[0].length){
                            if(matrix[rowCount][movecountCol - adjust + c + 1].equals("[ ]"))
                                HTouchShapeR = false;
                        }
                    }
                    c++;
                }
            }


            // COLLISION (the greatest piece of shit ive ever encountered)
            boolean Touchshape = false;

            int store[] = new int[s[0].length];
            for(int j = 0; j < s[0].length; j++){
                store[j] = -1;

                for(int i = 0; i < s.length; i++){
                    if(s[i][j] == 1){
                        store[j] = i;
                    }
                }
            }


            //wow! unbelievable!
            if (rowCount < matrix.length && rowCount > 0) {
                for(int i = 0; i < store.length; i++){
                    if(store[i] != -1){

                        int checkRow = rowCount + store[i] + 1;
                        int checkCol = i + movecountCol - adjust;

                        if(checkRow < matrix.length &&
                                checkCol >= 0 &&
                                checkCol < matrix[0].length &&
                                matrix[checkRow][checkCol].equals("[ ]")){

                            Touchshape = true;
                            break;
                        }
                    }
                }


/*   I really have no idea what I was doing while writing this absolute piece of garbage, written every here and there, for literally 5 days[Exams were there :)].
    After all this crap, 23 lines of code written above, remove every single bug in dropping collisions.
    Sorry for being dumb enough to dump such mess here and not even removing it. But by commenting it out, whenever I
    see this, I will surely recall this moment and will try to think differently to solve any mistake... XD
    */

//                for (int c = 0; c < s[0].length; c++) {
//
//                    if (c + movecountCol -adjust < 0 || c + movecountCol - adjust >= matrix[0].length) {
//                        continue;
//                    }
//
//                    if (!(s[piece_length - 1][c] == 0 && s[piece_length - 2][c] == 0)) {
//                        if (s[piece_length-1][c] == 0) {
//                            if (matrix[rowCount][c + movecountCol - adjust].equals("\u001B[0;255;0;0;0m\u2588" + "\u001B[0;255;0;0;255m\u2588" +"\u001B[0m"+" )) {
//                                if (matrix[rowCount + piece_length -1 ][c + movecountCol - adjust].equals("\u001B[0;255;0;0;0m\u2588" + "\u001B[0;255;0;0;255m\u2588" +"\u001B[0m"+" )) {
//                                    //System.out.println(
//                                            "HIT row=" + rowCount +
//                                                    " col=" + (c + movecountCol - adjust) +
//                                                    " value=" + matrix[rowCount][c + movecountCol - adjust]
//                                    );
//                                    Touchshape = true;
//
//                                    break;
//                                }
//                            }
//                        } else {
//                            if (matrix[rowCount + piece_length ][c + movecountCol - adjust].equals("\u001B[0;255;0;0;0m\u2588" + "\u001B[0;255;0;0;255m\u2588" +"\u001B[0m"+" )) {
//                                //System.out.println(
//                                        "HIT BOTTOM row=" + (rowCount + piece_length - 1) +
//                                                " col=" + (c + movecountCol - adjust) +
//                                                " value=" + matrix[rowCount + piece_length - 1][c + movecountCol  - adjust]
//                                );
//                                Touchshape = true;
//                                break;
//                            }
//                        }
//                    }
                //took like 2 whole days to figure this bug here :(
//                    else{
//
//                        for(int i = 0; i < store.length; i++){
//                            if(store[i] != -1){
//                                if(matrix[rowCount + store[i] +1][i + movecountCol - adjust].equals("\u001B[0;255;0;0;0m\u2588" + "\u001B[0;255;0;0;255m\u2588" +"\u001B[0m"+" )){
//                                    //System.out.println(
//                                            "HIT row=" + rowCount +
//                                                    " col=" + (i + movecountCol) +
//                                                    " value=" + matrix[rowCount][i + movecountCol]
//                                    );
//                                    Touchshape = true;
//                                    break;
//                                }
//                            }
//                        }

//                        if ((s[piece_length-2][c] == 0)){
//                            if (matrix[rowCount + piece_length - 3 ][c + movecountCol - adjust].equals("\u001B[0;255;0;0;0m\u2588" + "\u001B[0;255;0;0;255m\u2588" +"\u001B[0m"+" )) {
//                                //System.out.println(
//                                        "HIT row=" + rowCount +
//                                                " col=" + (c + movecountCol) +
//                                                " value=" + matrix[rowCount][c + movecountCol]
//                                );
//                                Touchshape = true;
//                                break;
//                            }
//                        }
//                        else if (matrix[rowCount + piece_length ][c + movecountCol - adjust].equals("\u001B[0;255;0;0;0m\u2588" + "\u001B[0;255;0;0;255m\u2588" +"\u001B[0m"+" )) {
//                            //System.out.println(
//                                    "HIT row=" + rowCount +
//                                            " col=" + (c + movecountCol - adjust) +
//                                            " value=" + matrix[rowCount][c + movecountCol - adjust]
//                            );
//                            Touchshape = true;
//                            break;
//                        }

//                    }
//                }
            }
            //System.out.println("Touchshape = " + Touchshape + " row=" + rowCount);
            if (Touchshape && rowCount <= 4) {
                running = false;
                System.out.print("\033c");
                //more greenery
                System.out.print("\033[92m");
                System.out.flush();
                frameBuffer.setLength(0);
                frameBuffer.append("\033[H");
                System.out.println("\n\n\n\n\n\n\n\n\n");

                System.out.println(padding + "              GAME OVER");
                System.out.println(padding + "   Wait for 5 seconds. You will be ");
                System.out.println(padding + "automatically redirected to HomeScreen.");


                try {
                    Thread.sleep(5000);
                }
                catch (InterruptedException e) {
                    System.out.println(e);
                }
                System.out.print("\033c");
                //ig this much greeery is enough
                System.out.print("\033[92m");
                System.out.flush();


            }

            // BASE COLLISION
            boolean Touchbase = (rowCount + piece_length) >= matrix.length;

            //Column Breaker
            if (Touchbase || Touchshape) {

                int[] list = new int[5];

                int count_copy = 0;
                String[][] matrix_copy = new String[matrix.length][matrix[0].length];
                for(int i = 4; i < matrix.length; i++) {
                    int count = 0;
                    for (int j = 0; j < matrix[0].length; j++) {
                        if (matrix[i][j].equals("[ ]")) {
                            count++;
                        }
                    }
                    if(count == matrix[0].length){
                        list[count_copy++] = i;
                    }

                }

                int cic = 0;

                if (count_copy > 0) {

                    combo ++;

                    String[][] matrix_AnimClearing = copyMatrix(matrix);
                    for (int ac = 0; ac < matrix_AnimClearing[0].length; ac++) {
                        for (int acc = 0; acc < count_copy; acc++) {
                            int i = list[acc];
                            if (i > 0) {
                                matrix_AnimClearing[i][ac] = " . ";
                            }

                        }
                        frameBuffer.setLength(0);
                        frameBuffer.append("\033[H");
                        frameBuffer.append("\n\n\n\n\n\n\n\n\n\n\n");
                        for (int vac = 4; vac < matrix.length; vac++) {
                            String[] row = matrix_AnimClearing[vac];
                            if (vac == 4 + 2)
                                frameBuffer.append("                                              SCORE         ");
                            else if (vac == 4 + 3)
                                frameBuffer.append((" ".repeat(46) + score + " ".repeat((63 - 48 - 1 - Integer.toString(score).length()))));
                            else if(vac == 4 + 4) {
                                String comboText = combo > 0 ? "COMBO x" + combo : "COMBO --";
                                frameBuffer.append(" ".repeat(46) + comboText + " ".repeat(Math.max(0, 14 - comboText.length())));
                            }
                            else
                                frameBuffer.append(padding);

                            frameBuffer.append("<|");
                            for (String element : row) {
                                frameBuffer.append(element);
                            }
                            frameBuffer.append("|>");

                            if (vac == 10)
                                frameBuffer.append("      QUEUE");
                            if (vac >= 11) {
                                frameBuffer.append("    " + preview[vac - 11]);
                            }

                            frameBuffer.append("\n");
                        }
                        frameBuffer.append(padding + " --------------------------------------\n");
                        System.out.print(frameBuffer);
                        System.out.flush();
                        try {
                            Thread.sleep(32);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }



                for(int acc = 0; acc < count_copy; acc++) {
                    int i = list[acc];
                    if(i>0) {
                        cic++;
                    }

                }
                score += 100 * cic;

                if(count_copy > 0) {
                    score += 50 * (combo - 1);
                }

                for(int i : list){

                     for(int x = 0; x < matrix[0].length; x++){
                         matrix_copy[4][x] = " . ";
                     }
                     for(int k = 0; k <= i; k++) {
                         for (int l = 0; l < matrix[0].length; l++) {
                             if(k > 4)
                                 matrix_copy[k][l] = matrix[k-1][l];
                             if(k < 4)
                                 matrix_copy[k][l] = matrix[k][l];
                         }
                     }
                     for (int k = i + 1; k < matrix.length; k++) {
                         for (int l = 0; l < matrix[0].length; l++) {
                             matrix_copy[k][l] = matrix[k][l];
                         }
                     }


                     matrix = copyMatrix(matrix_copy);
                 }


                if (count_copy > 0) {
                    matrix = copyMatrix(matrix_copy);
                    storeMatrix = copyMatrix(matrix);
                    rowCount = 0;
                    q.queue.remove();
                    movecountCol = 4;
                    LIG = System.currentTimeMillis();
                    DELAY = 0;
                    input.harddownpressed[0] = false;
                    input.softdownpressed[0] = false;
                    continue;
                }



            }


            //System.out.println("Corrections: "+ corrections);
            //DELAY LOCK
            if (Touchshape || Touchbase) {


                if (DELAY == 0)
                    DELAY = System.currentTimeMillis();

                if ((corrections < 15) && (lM || lrM || rM || rrM || sM || mM))
//                    //&& ( input.softdownpressed[0] || input.rotateleftpressed[0] || input.rotaterightpressed[0] || input.rightpressed[0] || input.leftpressed[0]))
                    {
                    DELAY = System.currentTimeMillis();
                    corrections++;
                }

                if (System.currentTimeMillis() - DELAY >= delayLock || input.harddownpressed[0] || corrections >= 15) {
                    combo = 0;
                    storeMatrix = copyMatrix(matrix);
                    input.harddownpressed[0] = false;
                    rowCount = 0;
                    q.queue.remove();
                    movecountCol = 5;
                    LIG = System.currentTimeMillis();
                    DELAY = 0;
                    corrections = 0;
                    //System.out.println("\n\n\nCorrections reached 15");
                }
            }
            else
                DELAY = 0;


            // RUN SPEED
            try {
                Thread.sleep( var_Speed);
            }catch(InterruptedException e){

            }




        }
    }
}



