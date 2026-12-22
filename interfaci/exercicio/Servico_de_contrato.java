package interfaci.exercicio;

import java.time.LocalDate;

public class Servico_de_contrato {

    private Servico_de_pagamento_online servico_de_pagamento_online;

    public Servico_de_contrato(Servico_de_pagamento_online servico_de_pagamento_online) {
        this.servico_de_pagamento_online = servico_de_pagamento_online;
    }

    public void Processamento_de_Contrato(Contrato contrato, Integer meses) {
        double parcela_basica = contrato.getValor_do_contrato() / meses;

        for (int i = 1; i <= meses; i++) {

            LocalDate soma_de_meses = contrato.getData_do_contrato().plusMonths(i);
            double juros = servico_de_pagamento_online.juros(parcela_basica, i);
            double taxa = servico_de_pagamento_online.taxa_de_pagamento(parcela_basica + juros);
            double cota = parcela_basica + juros + taxa;

            contrato.getLista_de_parcelas().add(new Parcelas(soma_de_meses, cota));

        }
        
    }
}

