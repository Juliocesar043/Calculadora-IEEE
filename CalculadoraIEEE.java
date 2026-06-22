package TrabalhoIEEE;

import java.util.Scanner;

public class CalculadoraIEEE {
    public static void converterParaIEEE754(double numeroInformado) {
        // 1) Define o bit de sinal (0 para positivo, 1 para negativo)
        String bitSinal = "0";
        if (numeroInformado < 0) {
            bitSinal = "1"; numeroInformado = -numeroInformado; }

        // 2) Move a virgula para normalizar o numero e achar o expoente real
        int expoenteOriginal = 0;
        if (numeroInformado >= 1.0) {
            while (numeroInformado >= 2.0) { numeroInformado /= 2.0; expoenteOriginal++;}
        } else if (numeroInformado > 0.0) {
            while (numeroInformado < 1.0) { numeroInformado *= 2.0; expoenteOriginal--; }
        }

        // 3) Retira o "1." inicial e calcula os 23 bits da mantissa
        double mantissaDecimal = numeroInformado - 1.0;
        String bitsDaMantissa = "";
        int contadorDeBits = 0;

        while (contadorDeBits < 23) {
            mantissaDecimal *= 2.0;
            int bitGerado = (int) mantissaDecimal;
            bitsDaMantissa += bitGerado;
            mantissaDecimal -= bitGerado;
            contadorDeBits++;
        }

        // 4) Soma o vies de 127 e converte o expoente para binario na mao
        int expoenteComVies = expoenteOriginal + 127;
        String binarioDoExpoente = "";

        while (expoenteComVies > 0) {
            binarioDoExpoente = (expoenteComVies % 2) + binarioDoExpoente;
            expoenteComVies /= 2;
        }

        // Garante que o campo do expoente tenha 8 bits
        while (binarioDoExpoente.length() < 8) { binarioDoExpoente = "0" + binarioDoExpoente; }
        
        System.out.println("Sinal: " + bitSinal + " | Expoente: " + binarioDoExpoente + " | Mantissa: " + bitsDaMantissa);
    }

    public static void main(String[] args) {
        Scanner leitorTeclado = new Scanner(System.in);
        System.out.print("Digite o primeiro número decimal: ");
        float primeiroNumero = leitorTeclado.nextFloat();
        System.out.print("Digite o segundo número decimal: ");
        Float segundoNumero = leitorTeclado.nextFloat();

        System.out.print("\nNúmero 1 convertido -> ");
        converterParaIEEE754(primeiroNumero);
        System.out.print("Número 2 convertido -> ");
        converterParaIEEE754(segundoNumero);

        Float resultadoDaSoma = primeiroNumero + segundoNumero;
        System.out.println("\nResultado da soma em decimal: " + resultadoDaSoma);
        System.out.print("Soma em IEEE 754 -> ");
        converterParaIEEE754(resultadoDaSoma);
        leitorTeclado.close();
    }
}