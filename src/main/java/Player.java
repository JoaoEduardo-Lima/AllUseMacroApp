import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.nio.file.Files;
import java.awt.Robot;
import java.awt.AWTException;
import java.nio.file.Path;
import java.util.List;

public class Player {

    private static int KeyCode (String nome) {
        if (nome.length() == 1) {
            return KeyEvent.getExtendedKeyCodeForChar(nome.charAt(0));
        }
        return switch (nome) {
            case "ENTER"     -> KeyEvent.VK_ENTER;
            case "SPACE"     -> KeyEvent.VK_SPACE;
            case "TAB"       -> KeyEvent.VK_TAB;
            case "BACKSPACE" -> KeyEvent.VK_BACK_SPACE;
            case "ESC"       -> KeyEvent.VK_ESCAPE;
            case "CTRL"      -> KeyEvent.VK_CONTROL;
            case "SHIFT"     -> KeyEvent.VK_SHIFT;
            case "ALT"       -> KeyEvent.VK_ALT;
            case "UP"        -> KeyEvent.VK_UP;
            case "DOWN"      -> KeyEvent.VK_DOWN;
            case "LEFT"      -> KeyEvent.VK_LEFT;
            case "RIGHT"     -> KeyEvent.VK_RIGHT;
            default          -> -1;   // tecla desconhecida
        };
    }
    public static void executar(String arquivo) throws IOException, AWTException, InterruptedException {

            List<String> linhas = Files.readAllLines(Path.of(arquivo));

            Robot robot = new Robot();
            robot.setAutoDelay(0);

            for(String linha : linhas) {
                if(Main.parar){
                    break;
                }
                linha = linha.trim();
                if (linha.isEmpty() || linha.startsWith("#")) {
                    continue;
                }
                String[] partes = linha.split("\\s+");
                String comando = partes[0].toUpperCase();
                switch (comando) {
                    case "MOVE" -> {
                        int x = Integer.parseInt(partes[1]);
                        int y = Integer.parseInt(partes[2]);
                        robot.mouseMove(x, y);
                    }
                    case "WAIT" -> {
                        long time = Long.parseLong(partes[1]);
                        Thread.sleep(time);
                    }
                    case "CLICK" -> {
                        int n = Integer.parseInt(partes[1]);
                        for (int i = 0; i < n; i++) {
                            robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
                            robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
                        }
                    }
                    case "KEY" -> {
                        int codigo = KeyCode(partes[1].toUpperCase());

                        if (codigo == -1) {
                            System.err.println("Tecla não reconhecida: " + partes[1]);
                        }else  {
                            robot.keyPress(codigo);
                            robot.keyRelease(codigo);
                        }
                    }
                }

            }

    }
}




