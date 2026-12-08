package Conversor;

import java.math.BigDecimal;

public class LibraEsterlina extends Moeda {

    public LibraEsterlina (BigDecimal valorCotacao) {
        super("Libra Esterlina", "£", valorCotacao);
    }
}
