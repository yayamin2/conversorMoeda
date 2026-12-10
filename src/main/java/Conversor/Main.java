package Conversor;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println(Cores.AMARELO + "Escolha uma opção de conversão:" + Cores.RESET);
            System.out.println(Cores.VERDE + "1 - Real para Dólar" + Cores.RESET);
            System.out.println(Cores.AZUL + "2 - Real para Euro" + Cores.RESET);
            System.out.println(Cores.ROXO + "3 - Real para Libra" + Cores.RESET);
            System.out.println(Cores.VERMELHO + "4 - Real para Iene" + Cores.RESET);
            System.out.println(Cores.VERDE + "5 - Dólar para Real" + Cores.RESET);
            System.out.println(Cores.AZUL + "6 - Euro para Real" + Cores.RESET);
            System.out.println(Cores.ROXO + "7 - Libra para Real" + Cores.RESET);
            System.out.println(Cores.VERMELHO + "8 - Iene para Real" + Cores.RESET);
            System.out.println(Cores.BRANCO + "0 - Sair" + Cores.RESET);
            System.out.print("Opção: ");
            int opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    System.out.println("Digite o valor da cotação do dia: ");
                    BigDecimal cotacao = new BigDecimal (sc.next().replace(",", "."));
                    System.out.print("Digite o valor em Reais: ");
                    BigDecimal valor = new BigDecimal (sc.next().replace(",", "."));
                    Dolar dolar = new Dolar(cotacao);
                    BigDecimal resultado = dolar.converterDeReal(valor);
                    System.out.printf(Cores.VERDE + "O valor em Dólares é: %.2f%n" + Cores.RESET, resultado);
                    break;

                    case 2:
                        System.out.println("Digite o valor da cotação do dia: ");
                        BigDecimal cotacao2 = new BigDecimal (sc.next().replace(",", "."));
                        System.out.print("Digite o valor em Reais: ");
                        BigDecimal valor2 = new BigDecimal (sc.next().replace(",", "."));
                        Euro euro = new Euro(cotacao2);
                        BigDecimal resultado2 = euro.converterDeReal(valor2);
                        System.out.printf(Cores.AZUL + "O valor em Euros é: %.2f%n" + Cores.RESET, resultado2);
                        break;

                case 3:
                    System.out.println("Digite o valor da cotação do dia: ");
                    BigDecimal cotacao3 = new BigDecimal (sc.next().replace(",", "."));
                    System.out.print("Digite o valor em Reais: ");
                    BigDecimal valor3 = new BigDecimal (sc.next().replace(",", "."));
                    LibraEsterlina libra = new LibraEsterlina(cotacao3);
                    BigDecimal resultado3 = libra.converterDeReal(valor3);
                    System.out.printf(Cores.ROXO + "O valor em Libras é: %.2f%n" + Cores.RESET, resultado3);
                    break;

                case 4:
                    System.out.println("Digite o valor da cotação do dia: ");
                    BigDecimal cotacao4 = new BigDecimal (sc.next().replace(",", "."));
                    System.out.print("Digite o valor em Reais: ");
                    BigDecimal valor4 = new BigDecimal (sc.next().replace(",", "."));
                    Iene iene = new Iene(cotacao4);
                    BigDecimal resultado4 = iene.converterDeReal(valor4);
                    System.out.printf(Cores.VERMELHO + "O valor em Ienes é: %.2f%n" + Cores.RESET, resultado4);
                    break;

                case 5:
                    System.out.println("Digite o valor da cotação do dia: ");
                    BigDecimal cotacao5 = new BigDecimal (sc.next().replace(",", "."));
                    System.out.print("Digite o valor em Dólares: ");
                    BigDecimal valor5 = new BigDecimal (sc.next().replace(",", "."));
                    Dolar dolar2 = new Dolar(cotacao5);
                    BigDecimal resultado5 = dolar2.converterParaReal(valor5);
                    System.out.printf(Cores.VERDE + "O valor em Reais é: %.2f%n" + Cores.RESET, resultado5);
                    break;

                case 6:
                    System.out.println("Digite o valor da cotação do dia: ");
                    BigDecimal cotacao6 = new BigDecimal (sc.next().replace(",", "."));
                    System.out.print("Digite o valor em Euros: ");
                    BigDecimal valor6 = new BigDecimal (sc.next().replace(",", "."));
                    Euro euro2 = new Euro(cotacao6);
                    BigDecimal resultado6 = euro2.converterParaReal(valor6);
                    System.out.printf(Cores.AZUL + "O valor em Reais é: %.2f%n" + Cores.RESET, resultado6);
                    break;

                case 7:
                    System.out.println("Digite o valor da cotação do dia: ");
                    BigDecimal cotacao7 = new BigDecimal (sc.next().replace(",", "."));
                    System.out.print("Digite o valor em Libras: ");
                    BigDecimal valor7 = new BigDecimal (sc.next().replace(",", "."));
                    LibraEsterlina libra2 = new LibraEsterlina(cotacao7);
                    BigDecimal resultado7 = libra2.converterParaReal(valor7);
                    System.out.printf(Cores.ROXO + "O valor em Reais é: %.2f%n" + Cores.RESET, resultado7);
                    break;

                case 8:
                    System.out.println("Digite o valor da cotação do dia: ");
                    BigDecimal cotacao8 = new BigDecimal (sc.next().replace(",", "."));
                    System.out.print("Digite o valor em Ienes: ");
                    BigDecimal valor8 = new BigDecimal (sc.next().replace(",", "."));
                    Iene iene2 = new Iene(cotacao8);
                    BigDecimal resultado8 = iene2.converterParaReal(valor8);
                    System.out.printf(Cores.VERMELHO + "O valor em Reais é: %.2f%n" + Cores.RESET, resultado8);
                    break;

                case 0:
                    System.out.println("Saindo...");
                    return;
            }
        }
    }
}