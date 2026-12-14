package interfaci.problema_com_interface;

public class Calculo_da_taxa implements Taxa_de_servico {
    
    @Override
    public Double taxa(Double quantia) {

        if (quantia <= 100.00) {
            return quantia * 0.2;
        } else {
            return quantia * 0.15;
        }
    }
}
