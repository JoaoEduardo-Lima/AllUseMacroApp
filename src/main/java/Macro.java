public class Macro {
    private String nome;
    private String arquivo;
    private int tecla;

    public Macro(String nome, String arquivo, int tecla){
        this.nome = nome;
        this.arquivo = arquivo;
        this.tecla = tecla;
    }

    public String getNome() {
        return nome;
    }
    public String getArquivo() {
        return arquivo;
    }
    public int getTecla() {
        return tecla;
    }

    public void setTecla(int tecla) {
        this.tecla = tecla;

    }
}
