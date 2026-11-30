package tratamento_de_excecoes.exercicio_um;

public class Excecao_personalizada extends Exception {
    private static final long serialVersionUID = 1L; //Versão de classe serializable

    //Construtor que recebe uma string como argumento
    public Excecao_personalizada(String msg) {
        super(msg); //Repassando a mensagem para o construtor da super classe
    }
    
}
