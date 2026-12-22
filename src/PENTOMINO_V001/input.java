package PENTOMINO_V001;
import java.io.IOException;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;

public class input {
    public volatile boolean running = true;
    final boolean[] leftpressed = {false};
    final boolean[] rightpressed = {false};
    final boolean[] softdownpressed = {false};
    final boolean[] harddownpressed = {false};
    final boolean[] rotateleftpressed = {false};
    final boolean[] rotaterightpressed = {false};
    final boolean[] mirrorpressed = {false};
    public Thread gameThread;

    Thread inputThread = new Thread(() ->{
       try{
           Terminal terminal = TerminalBuilder.builder()
                   .system(true)
                   .provider("jni")
                   .dumb(false)
                   .build();
           terminal.enterRawMode();
           while(running){
               int key = terminal.reader().read();

               if(key== 'a' || key == 'A'){
                   if (!leftpressed[0]) {
                       leftpressed[0] = true;
                   }
               }
               if(key== 'd' || key == 'D'){
                   if (!rightpressed[0]) {
                       rightpressed[0] = true;
                   }
               }
               if(key== 's' || key == 'S'){
                   if (!softdownpressed[0]) {
                       softdownpressed[0] = true;
                   }
               }
               if(key== 'w' || key == 'W'){
                   if(!harddownpressed[0]){
                       harddownpressed[0] = true;
                   }
               }
               if(key== 'o' || key == 'O'){
                   if (!rotateleftpressed[0]) {
                       rotateleftpressed[0] = true;
                   }
               }
               if(key== 'p' || key == 'P'){
                   if (!rotaterightpressed[0]) {
                       rotaterightpressed[0] = true;
                   }
               }
               if(key== 'l' || key == 'L'){
                   if(!mirrorpressed[0]) {
                       mirrorpressed[0] = true;
                   }
               }
           }
       } catch (IOException e) {
           System.out.println(e);
       }
    });
    public void startInput() {
        inputThread.setDaemon(true);
        inputThread.start();
    }
}
