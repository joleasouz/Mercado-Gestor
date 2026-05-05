import java.util.*;

public class GestorEstoque {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        List<String> estoque = new ArrayList<>();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- GESTOR DE ESTOQUE ---");
            System.out.println("1. Adicionar Produto");
            System.out.println("2. Listar Produtos");
            System.out.println("3. Remover Produto");
            System.out.println("4. Buscar Produto");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            opcao = leitor.nextInt();
            leitor.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1:
                    System.out.println("--- CADASTRAR PRODUTOS ---");

                    System.out.print("Nome do produto: ");
                    String nomeAdicionar = leitor.nextLine();

                    if(estoque.contains(nomeAdicionar)){
                        System.out.println("Produto já cadastrado!");
                    }else{
                        estoque.add(nomeAdicionar);
                        System.out.println("Produto adicionado!");
                    }

                    break;
                case 2:
                    System.out.println("--- LISTA DE PROFUTOS ---");

                    if (estoque.isEmpty()) {
                        System.out.println("Estoque vazio");
                    } else {
                        Collections.sort(estoque);
                        System.out.println("Produtos no estoque:");
                        int contador = 1;
                        for(String produto : estoque) {
                            System.out.println(contador + ". " + produto);
                            contador++;
                        }
                    }

                    break;
                case 3:
                    System.out.println("--- REMOVER PRODUTOS ---");
                    System.out.print("Nome do produto: ");
                    String nomeRemover = leitor.nextLine();
                    if(estoque.contains(nomeRemover)) {
                        estoque.remove(nomeRemover);
                        System.out.println("Produto removido.");
                    }else{
                        System.out.println("Produto não encontrado.");
                    }

                    break;
                case 4:
                    System.out.println("--- BUSCAR PRODUTOS ---");

                    System.out.print("Nome do produto: ");
                    String nomeBuscar = leitor.nextLine();

                    int indice = estoque.indexOf(nomeBuscar);
                    if(indice != -1) {
                        System.out.println("Produto encontrado na posição " + (indice + 1) + ".");
                    }else{
                        System.out.println("Produto não está no estoque.");
                    }

                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
        leitor.close();
    }
}