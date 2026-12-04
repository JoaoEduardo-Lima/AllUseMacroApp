
import com.github.kwhat.jnativehook.keyboard.NativeKeyEvent;
import java.awt.AWTException;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Main {

    static volatile Macro pendente = null;
    static volatile boolean parar = false;

    static final List<Macro> macros = new CopyOnWriteArrayList<>();


    public static void main(String[] args){
        //Inicialização do hook
        HookManager.start();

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

