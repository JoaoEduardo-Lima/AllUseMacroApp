import com.github.kwhat.jnativehook.GlobalScreen;
import com.github.kwhat.jnativehook.NativeHookException;
import com.github.kwhat.jnativehook.keyboard.NativeKeyEvent;
import com.github.kwhat.jnativehook.keyboard.NativeKeyListener;

import java.util.logging.Level;
import java.util.logging.Logger;

public class HookManager {
    private static final Logger logger =
            Logger.getLogger(GlobalScreen.class.getPackage().getName());


    public static void start(){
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
                for (Macro m : Main.macros) {
                    if (e.getKeyCode() == m.getTecla()) {
                        Main.pendente = m;
                        break;
                    }
                }
                if (e.getKeyCode() == NativeKeyEvent.VC_F10) {
                    Main.parar = true;
                }
                if (e.getKeyCode() == NativeKeyEvent.VC_ESCAPE){
                    stop();
                    System.exit(0);
                }
            }

        });
    }

    public static void stop(){
        try{
            GlobalScreen.unregisterNativeHook();
        }
        catch (NativeHookException ex){
            System.err.println("Ocorreu um erro com o hook" + ex.getMessage());
            System.exit(1);
        }

    }

}