package Lista07;

public class EncadeamentoExcecao {

    public static void lerConfiguracao() throws Exception {
        try {
            // Simula uma falha de baixo nível (ex: divisão por zero / erro de cálculo)
            int resultado = 10 / 0;
            System.out.println(resultado);
        } catch (ArithmeticException causaOriginal) {
            // Relança uma nova exceção preservando a causa original
            throw new Exception("Falha ao carregar configuração do sistema", causaOriginal);
        }
    }

    public static void main(String[] args) {
        try {
            lerConfiguracao();
        } catch (Exception e) {
            System.out.println("Exceção capturada: " + e.getMessage());

            // Acessando a causa original com getCause()
            Throwable causa = e.getCause();
            if (causa != null) {
                System.out.println("Causa original: " + causa.getClass().getSimpleName() + " - " + causa.getMessage());
            }
        }
    }
}
