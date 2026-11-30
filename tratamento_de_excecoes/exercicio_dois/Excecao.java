package tratamento_de_excecoes.exercicio_dois;

public class Excecao extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public Excecao(String msg) {
        super(msg);
    }

}
