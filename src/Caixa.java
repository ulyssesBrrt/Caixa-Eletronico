public class Caixa {

    private int notasdez;

    public Caixa(int notasdez) {
        this.notasdez = notasdez;
    }

    public int getNotasdez() {
        return notasdez;
    }

    public void retirarNotas(int notas) {
        notasdez = notasdez - notas;
    }
}