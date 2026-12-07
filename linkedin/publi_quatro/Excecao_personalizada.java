package linkedin.publi_quatro;

public class Excecao_personalizada extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public Excecao_personalizada(String msg) {
        super(msg);
    }
    
}
