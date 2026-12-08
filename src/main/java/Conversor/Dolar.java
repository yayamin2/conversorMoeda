package Conversor;

import java.math.BigDecimal;

public class Dolar extends Moeda {

   public Dolar(BigDecimal valorCotacao) {
       super("Dólar", "$", valorCotacao);
   }
}