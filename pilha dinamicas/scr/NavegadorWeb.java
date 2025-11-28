import java.util.Scanner;

public class NavegadorWeb {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PilhaHistorico historico = new PilhaHistorico();
        int opcao;

        System.out.println("----------------------------------------------");
        System.out.println(" Simulador de Histórico de Navegação Web");
        System.out.println("----------------------------------------------");

        do {
            System.out.println("\n--- Menu do Navegador ---");
            System.out.println("1. Visitar Nova URL (Adicionar ao Histórico)");
            System.out.println("2. Voltar para Página Anterior");
            System.out.println("3. Mostrar Página Atual");
            System.out.println("4. Exibir Histórico Completo");
            System.out.println("5. Limpar Histórico");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Consome a quebra de linha
            } else {
                System.out.println(" Opção inválida. Por favor, digite um número.");
                scanner.nextLine();
                opcao = 0;
            }

            try {
                switch (opcao) {
                    case 1:
                        System.out.print("Digite a URL a ser visitada: ");
                        String novaUrl = scanner.nextLine();
                        historico.empilhar(novaUrl);
                        break;

                    case 2:
                        String urlAnterior = historico.desempilhar();
                        System.out.println("\n⬅ Voltando para a página anterior.");
                        System.out.println("   URL atual: **" + historico.topo() + "**");
                        break;

                    case 3:
                        System.out.println("\n🏠 Página Atual (Topo da Pilha): **" + historico.topo() + "**");
                        break;

                    case 4:
                        historico.exibirHistorico();
                        break;

                    case 5:
                        historico.limparHistorico();
                        break;

                    case 6:
                        System.out.println("\nFechando Navegador. Histórico mantido.");
                        break;

                    default:
                        if(opcao != 0) {
                            System.out.println("\n Opção desconhecida. Tente novamente.");
                        }
                        break;
                }
            } catch (RuntimeException e) {
               
                System.err.println("\n❌ ERRO: " + e.getMessage());
            }

        } while (opcao != 6);

        scanner.close();
    }
}