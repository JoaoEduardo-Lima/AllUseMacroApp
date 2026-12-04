import com.github.kwhat.jnativehook.GlobalScreen;
import com.github.kwhat.jnativehook.NativeHookException;
import com.github.kwhat.jnativehook.keyboard.NativeKeyEvent;
import com.github.kwhat.jnativehook.keyboard.NativeKeyListener;

import java.awt.AWTException;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.Logger;
import java.util.logging.Level;

public class Main {

    static volatile Macro pendente = null;
    static volatile boolean parar = false;

    static final List<Macro> macros = new CopyOnWriteArrayList<>();

    private static final Logger logger =
            Logger.getLogger(GlobalScreen.class.getPackage().getName());

    public static void main(String[] args){
        //Inicialização do hook
        logger.setLevel(Level.OFF);
        logger.setUseParentHandlers(false);

        try {
            GlobalScreen.registerNativeHook();
        }
        catch (NativeHookException e) {
            System.err.println("Ocorreu um erro com o hook: "+ e.getMessage());
            System.exit(1);
        }
        GlobalScreen.addNativeKeyListener(new NativeKeyListener() {
            @Override
            public void nativeKeyPressed(NativeKeyEvent e) {
                for (Macro m : macros) {
                    if (e.getKeyCode() == m.getTecla()) {
                        pendente = m;
                        break;
                    }
                }
                if (e.getKeyCode() == NativeKeyEvent.VC_F10) {
                    parar = true;
                }
                if (e.getKeyCode() == NativeKeyEvent.VC_ESCAPE){
                    try{
                        GlobalScreen.unregisterNativeHook();
                    }
                    catch (NativeHookException ex){
                        System.err.println("Ocorreu um erro com o hook" + ex.getMessage());
                        System.exit(1);
                    }
                    System.exit(0);
                }
            }

        });

        macros.add(new Macro("MacroDSKGoatcombo", "macrotest.txt", NativeKeyEvent.VC_X));

        while (true) {
            System.out.println("Aguardando uma tecla do Macro pra macrar os but");

            try {
                while (pendente == null) {
                    Thread.sleep(10);
                }
                Macro m = pendente;
                pendente = null;
                parar = false;
                System.out.println("Macrando os but usando "+ m.getNome());
                Player.executar(m.getArquivo());


            } catch (InterruptedException e) {
                System.err.println("Espera interrompida: " + e.getMessage());
            } catch (IOException e){
                System.err.println("Ocorreu um erro ao ler o arquivo: " + e.getMessage());
            } catch (AWTException e) {
                System.err.println("Ocorreu um erro com o robot" + e.getMessage());
            }
        }
    }
}

