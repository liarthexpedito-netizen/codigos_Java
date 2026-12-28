package interfaci.metodos_default;

import java.security.InvalidParameterException;

public interface Juros_composto {

    double getJuros();

    default double Calcular_juros(double quantia, int meses) {

        if (meses < 1) {
            throw new InvalidParameterException("Os meses não podem ser menor que zero!");
        }

        return quantia * Math.pow(1 + getJuros() / 100, meses);
    }
    
}
