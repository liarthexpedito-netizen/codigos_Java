package interfaci.introducao;

public class Pix implements Pagamento {

    public void Pagar(Double valor) {
        System.out.println("Pagamento via pix, no valor de " + valor + " realizado!");
    }
    
}
