package interfaci.problema_sem_interface;

public class Taxa_de_servico {
    
    public Double Taxa(Double quantia) {

        if (quantia <= 100.00) {
            return quantia * 0.2;
        } else {
            return quantia * 0.15;
        }
        
    }
}
