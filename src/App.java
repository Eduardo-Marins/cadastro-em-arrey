import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        ArrayList<Produto> lista = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Bem Vindo a Loja de Eletrônicos");

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("\n--- MENU ---");
            System.out.println("1 - Cadastrar Produto");
            System.out.println("2 - Listar Produtos");
            System.out.println("3 - Pesquisar Produto");
            System.out.println("4 - Excluir Produto");
            System.out.println("0 - Sair");
            System.out.print("Digite a opção desejada: ");

            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {

                case 1:

                    cadastrarProduto(lista, sc);
                    break;
                
                case 2:

                    listarProdutos(lista);
                    break;

                case 3:

                    pesquisarProduto(lista, sc);
                    break;

                case 4:

                    excluirProduto(lista, sc);
                    break;

                case 0:

                    System.out.println("Saindo...");
                    break;
            
                default:
                   System.out.println("Opção inválida!");
            }
    }
}

public static void cadastrarProduto(ArrayList<Produto> lista, Scanner sc) {
     
    Produto p1 = new Produto();

                System.out.print("Digite o ID do Produto: ");
                p1.id = sc.nextInt();
                sc.nextLine();

                System.out.print("Digite o nome do Produto: ");
                p1.nome = sc.nextLine();

                System.out.print("Digite o preço do Produto: ");
                String precoTexto = sc.nextLine();
                p1.preco = Double.parseDouble(precoTexto.replace(",", "."));

                System.out.print("Digite a quantidade do Produto: ");
                p1.quantidade = sc.nextInt();
                sc.nextLine();

                lista.add(p1);

                System.out.println("\nProduto adicionado com sucesso!");

    }

    public static void listarProdutos(ArrayList<Produto> lista){
        
        if (lista.isEmpty()) {
                    System.out.println("\nNenhum produto cadastrado!");
                } else {
                    System.out.println("\nLista de Produtos:");

                    for (Produto p : lista) {
                        System.out.println(
                            "ID: " + p.id +
                            " | Nome: " + p.nome +
                            " | Preço: " + p.preco +
                            " | Quantidade: " + p.quantidade
                        );
                    }
                }
    }

    public static void pesquisarProduto(ArrayList<Produto> Lista, Scanner sc){
        System.out.print("Digite o nome do produto para pesquisar:");
        String nomePesquisa = sc.nextLine();
        Boolean encontrado = false;
        for (Produto p : Lista){
            if (p.nome.equalsIgnoreCase(nomePesquisa)){
                System.out.print(
                    "ID: " + p.id +
                    " | Nome: " + p.nome +
                    " | Preço: " + p.preco +
                    " | Quantidade: " + p.quantidade
                );
                encontrado = true;
                break;
            }
        }
        if(!encontrado){
            System.out.print("\nProduto não encontrado!");
        }
    }

    public static void excluirProduto(ArrayList<Produto> Lista, Scanner sc){
        System.out.print("Digite o nome do produto para excluir:");
        String nomePesquisa = sc.nextLine();
        Boolean encontrado = false;
        for (Produto p : Lista){
            if (p.nome.equalsIgnoreCase(nomePesquisa)) {
                Lista.remove(p);
                System.out.print("Produto excluido com sucesso!");
                encontrado = true;
                break;
            }
            
        }
        if (!encontrado) {
                System.out.print("\nProduto não encontrado!");
            }
    }
}
