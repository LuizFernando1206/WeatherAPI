import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite uma cidade:");
        String cidade = sc.nextLine();

        System.out.println("Digite o estado:");
        String estado = sc.nextLine();

        try {
            String dadosClimaticos = Metodos.getClimaAtual(cidade, estado);

            if (dadosClimaticos.contains("\"code\":1006")) {
                System.out.println("Cidade ou estado não encontrados!");
            } else {
                Metodos.imprimirClimaAtual(dadosClimaticos);
            }

        } catch (Exception e) {
            System.out.println("Erro ao processar: " + e.getMessage());
        }
    }
}
