package interfaci.exercicio;

public interface Servico_de_pagamento_online {

    Double taxa_de_pagamento(Double quantia);
    Double juros(Double quantia, Integer meses);
    
}
