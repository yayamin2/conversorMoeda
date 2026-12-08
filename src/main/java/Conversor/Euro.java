package Conversor;

import java.math.BigDecimal;

public class Euro extends Moeda {

    public Euro (BigDecimal valorCotacao) {
        super("Euro", "€", valorCotacao);
    }
}
