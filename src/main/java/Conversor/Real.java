package Conversor;

import java.math.BigDecimal;

public class Real extends Moeda {

    public Real() {
        super("Real", "R$",new BigDecimal("1.0"));
    }
}