import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final float taxaResidencial, taxaComercial, taxaIndustrial, taxaFixaResidencial, taxaFixaComercial, taxaFixaIndustrial;
        float volumeGasto, valorAPagar;
        int tipoConsumidor;
        String mensagem;

        taxaFixaResidencial = 5.00f;
        taxaResidencial = 0.05f;
        taxaFixaComercial = 500.00f;
        taxaComercial = 0.25f;
        taxaFixaIndustrial = 800.00f;
        taxaIndustrial = 0.04f;

        System.out.println(
                """
                
                DIGITE O TIPO DE CONSUMIDOR...:
                1. Residencial
                2. Comercial
                3. Industrial
                
                """);
        tipoConsumidor = sc.nextInt();
        System.out.println("\nQual o volume de água que foi gasto (em m3)?");
        volumeGasto = sc.nextFloat();

        if (tipoConsumidor == 1) {
            mensagem = "Bem vindo consumidor Residencial. Seu boleto é de R$%.2f";
            valorAPagar = taxaFixaResidencial + (taxaResidencial * volumeGasto);
            System.out.printf(mensagem, valorAPagar);
        }
        else {
            if (tipoConsumidor == 2) {
                mensagem = "Bem vindo consumidor Comercial. Seu boleto é de R$%.2f";
                valorAPagar = taxaFixaComercial + (taxaComercial * volumeGasto);
                System.out.printf(mensagem, valorAPagar);
            }
            else {
                if (tipoConsumidor == 3) {
                    mensagem = "Bem vindo consumidor Industrial. Seu boleto é de R$%.2f";
                    valorAPagar = taxaFixaIndustrial + (taxaIndustrial * volumeGasto);
                    System.out.printf(mensagem, valorAPagar);
                }
                else {
                    System.out.println("Opção de consumidor não existente");
                }
            }
        }
    }
}