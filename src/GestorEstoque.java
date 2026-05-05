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
            leitor.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("\n--- CADASTRAR PRODUTOS ---");

                    System.out.print("Nome do produto: ");
                    String nomeAdicionar = leitor.nextLine();

                    if(estoque.contains(nomeAdicionar.toUpperCase())){
                        System.out.println("Produto já cadastrado!");
                    }else{
                        estoque.add(nomeAdicionar.toUpperCase());
                        System.out.println("Produto adicionado!");
                    }

                    break;
                case 2:
                    System.out.println("\n--- LISTA DE PROFUTOS ---");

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
                    System.out.println("\n--- REMOVER PRODUTOS ---");
                    System.out.print("Nome do produto: ");
                    String nomeRemover = leitor.nextLine();
                    if(estoque.contains(nomeRemover.toUpperCase())) {
                        estoque.remove(nomeRemover.toUpperCase());
                        System.out.println("Produto removido.");
                    }else{
                        System.out.println("Produto não encontrado.");
                    }

                    break;
                case 4:
                    System.out.println("\n--- BUSCAR PRODUTOS ---");

                    System.out.print("Nome do produto: ");
                    String nomeBuscar = leitor.nextLine();

                    int indice = estoque.indexOf(nomeBuscar.toUpperCase());
                    if(indice != -1) {
                        System.out.println("Produto encontrado na posição " + (indice + 1) + ".");
                    }else{
                        System.out.println("Produto não está no estoque.");
                    }

                    break;
                case 0:
                    System.out.println("\nSaindo...");
                    break;
                default:
                    System.out.println("\nOpção inválida!");
            }
        }
        leitor.close();
    }
}