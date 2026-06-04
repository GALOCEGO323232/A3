import java.util.ArrayList;
import java.util.Scanner;

public class SistemaColaboradores {

    static final double SALARIO_BASE = 2000.00;

    static ArrayList<String> nomes      = new ArrayList<>();
    static ArrayList<String> matriculas = new ArrayList<>();
    static ArrayList<String> tipos      = new ArrayList<>();
    static ArrayList<Double> salarios   = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar Funcionario Padrao");
            System.out.println("2 - Cadastrar Funcionario Comissionado");
            System.out.println("3 - Cadastrar Funcionario de Producao");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1: cadastrarPadrao();       break;
                case 2: cadastrarComissionado(); break;
                case 3: cadastrarProducao();     break;
                case 0: System.out.println("Encerrando..."); break;
                default: System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);

        listarTodos();
    }

    // ── Opcao 1: Funcionario Padrao ──────────────────────────────
    static void cadastrarPadrao() {
        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Matricula: ");
        String matricula = sc.nextLine();

        double salario = SALARIO_BASE;

        nomes.add(nome);
        matriculas.add(matricula);
        tipos.add("Padrao");
        salarios.add(salario);

        System.out.printf("Funcionario cadastrado! Salario: R$ %.2f%n", salario);
    }

    // ── Opcao 2: Funcionario Comissionado ───────────────────────
    static void cadastrarComissionado() {
        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Matricula: ");
        String matricula = sc.nextLine();

        System.out.print("Informe valor das vendas: ");
        double vendas = sc.nextDouble();

        System.out.print("Informe comissao percentual: ");
        double comissao = sc.nextDouble();
        sc.nextLine();

        double salario = SALARIO_BASE + (vendas * comissao / 100);

        nomes.add(nome);
        matriculas.add(matricula);
        tipos.add("Comissionado");
        salarios.add(salario);

        System.out.printf("Funcionario cadastrado! Salario: R$ %.2f%n", salario);
    }

    // ── Opcao 3: Funcionario de Producao ────────────────────────
    static void cadastrarProducao() {
        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Matricula: ");
        String matricula = sc.nextLine();

        System.out.print("Informe qtde de pecas: ");
        int qtdPecas = sc.nextInt();

        System.out.print("Informe valor da peca: ");
        double valorPeca = sc.nextDouble();
        sc.nextLine();

        double salario = SALARIO_BASE + (qtdPecas * valorPeca);

        nomes.add(nome);
        matriculas.add(matricula);
        tipos.add("Producao");
        salarios.add(salario);

        System.out.printf("Funcionario cadastrado! Salario: R$ %.2f%n", salario);
    }

    // ── Lista todos ao encerrar ──────────────────────────────────
    static void listarTodos() {
        if (nomes.isEmpty()) {
            System.out.println("\nNenhum funcionario cadastrado.");
            return;
        }

        System.out.println("\n===== FUNCIONARIOS CADASTRADOS =====");
        for (int i = 0; i < nomes.size(); i++) {
            System.out.printf("%d. Nome: %s | Matricula: %s | Tipo: %s | Salario: R$ %.2f%n",
                i + 1, nomes.get(i), matriculas.get(i), tipos.get(i), salarios.get(i));
        }
    }
}
