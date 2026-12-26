package interfaci.exercicio;

public class Paypal_servico implements Servico_de_pagamento_online {
    
    private static final double PERCENTUAL_DE_TAXA = 0.02;
    private static final double JUROS_MENSAL = 0.01;

    @Override
    public Double taxa_de_pagamento(Double quantia) {
        return quantia * PERCENTUAL_DE_TAXA;
    }

    @Override
    public Double juros(Double quantia, Integer meses) {
        return quantia * JUROS_MENSAL * meses;
    }

}
