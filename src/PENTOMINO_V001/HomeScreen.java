package PENTOMINO_V001;

public class HomeScreen {
    public static void main(String[] args) {

        //tbh this is the only thing i googled and i guess this counts as a dependency :(
        String os = System.getProperty("os.name").toLowerCase();
        try {
            java.awt.Robot robot = new java.awt.Robot();
            robot.delay(250);

            if (os.contains("win")) {
                // Windows: Alt + Enter
                robot.keyPress(java.awt.event.KeyEvent.VK_ALT);
                robot.keyPress(java.awt.event.KeyEvent.VK_ENTER);
                robot.keyRelease(java.awt.event.KeyEvent.VK_ENTER);
                robot.keyRelease(java.awt.event.KeyEvent.VK_ALT);
            } else if (os.contains("mac")) {
                // macOS: Control + Command + F
                robot.keyPress(java.awt.event.KeyEvent.VK_CONTROL);
                robot.keyPress(java.awt.event.KeyEvent.VK_META);
                robot.keyPress(java.awt.event.KeyEvent.VK_F);
                robot.keyRelease(java.awt.event.KeyEvent.VK_F);
                robot.keyRelease(java.awt.event.KeyEvent.VK_META);
                robot.keyRelease(java.awt.event.KeyEvent.VK_CONTROL);
            } else if (os.contains("nix") || os.contains("nux") || os.contains("aix")) {
                // Linux: F11
                robot.keyPress(java.awt.event.KeyEvent.VK_F11);
                robot.keyRelease(java.awt.event.KeyEvent.VK_F11);
            }

            robot.delay(250);
        } catch (Exception ignored) {
        }

        // gotta give u guys a full screen,
        // or i will have to hear complaints about gameplay experience

        //and I warn you DO NOT try to minimize the screen while the game is running <(-_-)>
        //or else you can get bad gameplay experience which i do not want :)

        System.out.print("\033c");
        //spreading greenery
        System.out.print("\033[92m");
        System.out.flush();


        StringBuilder frameBuffer = new StringBuilder();
        String[][] matrix = new matrix().Matrix();
        String padding = "                                                            ";
        String preview[] = {"","The Queue ",  "Of Next", "available", "Pieces are", "Shown here"};
        String score = "The score is shown here";


        input controls = new input();
        controls.gameThread = Thread.currentThread();
        controls.startInput();

        int selectedLevel = 1;


        while(true){

            frameBuffer.setLength(0);
            frameBuffer.append("\033[H");
            frameBuffer.append("\n\n\n\n\n\n\n\n\n\n\n");

            if (controls.leftpressed[0]) {
                selectedLevel = Math.max(1, selectedLevel - 1);

                controls.leftpressed[0] = false;
            }

            if (controls.rightpressed[0]) {
                selectedLevel = Math.min(10, selectedLevel + 1);


                controls.rightpressed[0] = false;
            }

            // PLAY
            if (controls.harddownpressed[0]) {

                controls.harddownpressed[0] = false;
                controls.leftpressed[0] = false;
                controls.rightpressed[0] = false;
                controls.softdownpressed[0] = false;
                controls.rotateleftpressed[0] = false;
                controls.rotaterightpressed[0] = false;
                controls.mirrorpressed[0] = false;

                int startingSpeed = 1100 - (selectedLevel * 100);


                Final.main(controls, startingSpeed);
                continue;
            }

            int startingSpeed = 1100 - (selectedLevel * 100);

            StringBuilder slider = new StringBuilder();

            for (int level = 1; level <= 10; level++) {

                if (level == selectedLevel)
                    slider.append("[").append(level).append("]");
                else
                    slider.append(" ").append(level).append(" ");

                if (level < 10)
                    slider.append("-");
            }

            for (int i = 4; i < matrix.length; i++) {
                String[] row = matrix[i];

                if (i == 6)
                    frameBuffer.append("                                              SCORE         ");

                else if (i == 7)
                    frameBuffer.append("                                    "+score+" ");

                else if (i == 9)
                    frameBuffer.append("                                         CONTROLS           ");

                else if (i == 10)
                    frameBuffer.append("                                         A / D : MOVE       ");

                else if (i == 11)
                    frameBuffer.append("                                         S     : SOFT DROP  ");

                else if (i == 12)
                    frameBuffer.append("                                         W     : HARD DROP  ");

                else if (i == 13)
                    frameBuffer.append("                                         O / P : ROTATE     ");

                else if (i == 14)
                    frameBuffer.append("                                         L     : MIRROR     ");

                else
                    frameBuffer.append(padding);


                frameBuffer.append("<|");

                for (String element : row) {
                    frameBuffer.append(element);
                }

                frameBuffer.append("|>");

                // RIGHT SIDE : LEVEL SLIDER AND PLAY

                if (i == 6)
                    frameBuffer.append("      LEVEL");

                else if (i == 7)
                    frameBuffer.append("    ").append(slider);

                else if (i == 8)
                    frameBuffer.append("    GRAVITY: ").append(startingSpeed).append(" ms");

                else if (i == 11)
                    frameBuffer.append("      [ PLAY ]");

                else if (i == 12)
                    frameBuffer.append("    A / D : SELECT LEVEL");

                else if (i == 13)
                    frameBuffer.append("    W     : START");

                else if  (i >= 15 && i-15 < preview.length)
                    frameBuffer.append("    "+preview[i-15]);
                frameBuffer.append("\n");
            }

            frameBuffer.append(padding + " --------------------------------------\n");

            System.out.print(frameBuffer);
            System.out.flush();

            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

        }


    }
}
