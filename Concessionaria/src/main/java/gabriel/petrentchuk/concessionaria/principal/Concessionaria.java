package gabriel.petrentchuk.concessionaria.principal;

import gabriel.petrentchuk.concessionaria.beans.*;
import gabriel.petrentchuk.concessionaria.controllers.*;
import gabriel.petrentchuk.concessionaria.controllers.relatorios.*;
import gabriel.petrentchuk.concessionaria.models.relatorios.*;
import java.util.*;
import java.time.LocalDate;

/**
 *
 * @author Gabriel
 */

public class Concessionaria {
    private static final VendaValorMesModel vendaValorMesModel = new VendaValorMesModel();
    private static final VendaValorMesController vendaValorMesController = new VendaValorMesController(vendaValorMesModel);
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int op;

        do {
            System.out.println("\n===== SISTEMA DA CONCESSIONARIA =====");
            System.out.println("1. Clientes");
            System.out.println("2. Vendedores");
            System.out.println("3. Veiculos");
            System.out.println("4. Vendas");
            System.out.println("5. Concessionarias");
            System.out.println("6. Servicos");
            System.out.println("7. Servicos Oferecidos");
            System.out.println("8. Atendimentos");
            System.out.println("9. Relatorios");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");

            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> menuClientes();
                case 2 -> menuVendedores();
                case 3 -> menuVeiculos();
                case 4 -> menuVendas();
                case 5 -> menuConcessionarias();
                case 6 -> menuServicos();
                case 7 -> menuServicosOferecidos();
                case 8 -> menuAtendimentos();
                case 9 -> menuRelatorios();
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opcao invalida!");
            }

        } while (op != 0);

    }

    // ============================== CLIENTES =====================================

    private static void menuClientes() {
        int op;
        do {
            System.out.println("\n--- MENU CLIENTES ---");
            System.out.println("1. Cadastrar");
            System.out.println("2. Listar");
            System.out.println("3. Excluir");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> cadastrarCliente();
                case 2 -> listarClientes();
                case 3 -> excluirCliente();
            }

        } while (op != 0);
    }

    private static void cadastrarCliente() {
        System.out.print("ID: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("CPF: ");
        String cpf = sc.nextLine();
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Cidade: ");
        String cidade = sc.nextLine();
        System.out.print("UF: ");
        String uf = sc.nextLine();
        System.out.print("Telefone: ");
        String telefone = sc.nextLine();

        ClienteBean c = new ClienteBean(id, cpf, nome, cidade, uf, telefone);
        ClienteController.create(c);
    }

    private static void listarClientes() {
        HashSet<ClienteBean> lista = ClienteController.listAll();
        lista.forEach(System.out::println);
    }

    private static void excluirCliente() {
        System.out.print("ID do cliente: ");
        int id = Integer.parseInt(sc.nextLine());
        ClienteController.delete(id);
    }

    // ============================== VENDEDORES ====================================

    private static void menuVendedores() {
        int op;
        do {
            System.out.println("\n--- MENU VENDEDORES ---");
            System.out.println("1. Cadastrar");
            System.out.println("2. Listar");
            System.out.println("3. Excluir");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> cadastrarVendedor();
                case 2 -> listarVendedores();
                case 3 -> excluirVendedor();
            }

        } while (op != 0);
    }

    private static void cadastrarVendedor() {
        System.out.print("ID Vendedor: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("CPF: ");
        String cpf = sc.nextLine();
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Cidade: ");
        String cidade = sc.nextLine();
        System.out.print("UF: ");
        String uf = sc.nextLine();
        System.out.print("ID da Concessionaria: ");
        int idCon = Integer.parseInt(sc.nextLine());

        VendedorBean v = new VendedorBean(id, cpf, nome, cidade, uf, idCon);
        VendedorController.create(v);
    }

    private static void listarVendedores() {
        HashSet<VendedorBean> lista = VendedorController.listAll();
        lista.forEach(System.out::println);
    }

    private static void excluirVendedor() {
        System.out.print("ID do vendedor: ");
        int id = Integer.parseInt(sc.nextLine());
        VendedorController.delete(id);
    }

    // ============================== VEÍCULOS ======================================

    private static void menuVeiculos() {
        int op;
        do {
            System.out.println("\n--- MENU VEICULOS ---");
            System.out.println("1. Cadastrar");
            System.out.println("2. Listar");
            System.out.println("3. Excluir");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> cadastrarVeiculo();
                case 2 -> listarVeiculos();
                case 3 -> excluirVeiculo();
            }

        } while (op != 0);
    }

    private static void cadastrarVeiculo() {
        System.out.print("ID Veiculo: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Ano: ");
        int ano = Integer.parseInt(sc.nextLine());
        System.out.print("Modelo: ");
        String modelo = sc.nextLine();
        System.out.print("Preço: ");
        int preco = Integer.parseInt(sc.nextLine());
        System.out.print("ID Venda (opcional, 0 para nenhum): ");
        int idVenda = Integer.parseInt(sc.nextLine());
        if (idVenda == 0) idVenda = -1;
        System.out.print("ID Concessionária: ");
        int idConc = Integer.parseInt(sc.nextLine());

        VeiculoBean v = new VeiculoBean(id, ano, modelo, preco, idVenda, idConc);
        VeiculoController.create(v);
    }

    private static void listarVeiculos() {
        HashSet<VeiculoBean> lista = VeiculoController.listAll();
        lista.forEach(System.out::println);
    }

    private static void excluirVeiculo() {
        System.out.print("ID do veiculo: ");
        int id = Integer.parseInt(sc.nextLine());
        VeiculoController.delete(id);
    }

    // ============================== VENDAS ========================================

    private static void menuVendas() {
        int op;
        do {
            System.out.println("\n--- MENU VENDAS ---");
            System.out.println("1. Registrar Venda");
            System.out.println("2. Listar Vendas");
            System.out.println("3. Excluir Venda");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");

            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> cadastrarVenda();
                case 2 -> listarVendas();
                case 3 -> excluirVenda();
            }

        } while (op != 0);
    }

    private static void cadastrarVenda() {
        System.out.print("ID Venda: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Data (yyyy-mm-dd): ");
        LocalDate data = LocalDate.parse(sc.nextLine());
        System.out.print("ID Cliente: ");
        int idCliente = Integer.parseInt(sc.nextLine());
        System.out.print("ID Vendedor: ");
        int idVendedor = Integer.parseInt(sc.nextLine());

        VendaBean v = new VendaBean(id, data, idCliente, idVendedor);
        VendaController.create(v);
    }

    private static void listarVendas() {
        HashSet<VendaBean> lista = VendaController.listAll();
        lista.forEach(System.out::println);
    }

    private static void excluirVenda() {
        System.out.print("ID da venda: ");
        int id = Integer.parseInt(sc.nextLine());
        VendaController.delete(id);
    }

    // ============================== CONCESSIONARIAS ===============================

    private static void menuConcessionarias() {
        int op;
        do {
            System.out.println("\n--- MENU CONCESSIONARIAS ---");
            System.out.println("1. Cadastrar");
            System.out.println("2. Listar");
            System.out.println("3. Excluir");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> cadastrarConcessionaria();
                case 2 -> listarConcessionarias();
                case 3 -> excluirConcessionaria();
            }

        } while (op != 0);
    }

    private static void cadastrarConcessionaria() {
        System.out.print("ID Concessionaria: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Cidade: ");
        String cidade = sc.nextLine();
        System.out.print("UF: ");
        String uf = sc.nextLine();

        ConcessionariaBean c = new ConcessionariaBean(id, nome, cidade, uf);
        ConcessionariaController.create(c);
    }

    private static void listarConcessionarias() {
        HashSet<ConcessionariaBean> lista = ConcessionariaController.listAll();
        lista.forEach(System.out::println);
    }

    private static void excluirConcessionaria() {
        System.out.print("ID da concessionaria: ");
        int id = Integer.parseInt(sc.nextLine());
        ConcessionariaController.delete(id);
    }

    // ============================== SERVIÇOS ======================================

    private static void menuServicos() {
        int op;
        do {
            System.out.println("\n--- MENU SERVICOS ---");
            System.out.println("1. Cadastrar");
            System.out.println("2. Listar");
            System.out.println("3. Excluir");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> cadastrarServico();
                case 2 -> listarServicos();
                case 3 -> excluirServico();
            }

        } while (op != 0);
    }

    private static void cadastrarServico() {
        System.out.print("ID Servico: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Descricao: ");
        String desc = sc.nextLine();

        ServicoBean s = new ServicoBean(id, nome, desc);
        ServicoController.create(s);
    }

    private static void listarServicos() {
        HashSet<ServicoBean> lista = ServicoController.listAll();
        lista.forEach(System.out::println);
    }

    private static void excluirServico() {
        System.out.print("ID do servico: ");
        int id = Integer.parseInt(sc.nextLine());
        ServicoController.delete(id);
    }

    // ============================== SERVIÇOS OFERECIDOS ============================

    private static void menuServicosOferecidos() {
        int op;
        do {
            System.out.println("\n--- MENU SERVICOS OFERECIDOS ---");
            System.out.println("1. Cadastrar");
            System.out.println("2. Listar");
            System.out.println("3. Excluir");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> cadastrarServicoOferecido();
                case 2 -> listarServicosOferecidos();
                case 3 -> excluirServicoOferecido();
            }

        } while (op != 0);
    }

    private static void cadastrarServicoOferecido() {
        System.out.print("ID Servico Oferecido: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("ID Concessionaria: ");
        int idCon = Integer.parseInt(sc.nextLine());
        System.out.print("ID Servico: ");
        int idServ = Integer.parseInt(sc.nextLine());

        ServicoOferecidoBean s = new ServicoOferecidoBean(id, idCon, idServ);
        ServicoOferecidoController.create(s);
    }

    private static void listarServicosOferecidos() {
        HashSet<ServicoOferecidoBean> lista = ServicoOferecidoController.listAll();
        lista.forEach(System.out::println);
    }

    private static void excluirServicoOferecido() {
        System.out.print("ID do servico oferecido: ");
        int id = Integer.parseInt(sc.nextLine());
        ServicoOferecidoController.delete(id);
    }

    // ============================== ATENDIMENTOS ==================================

    private static void menuAtendimentos() {
        int op;
        do {
            System.out.println("\n--- MENU ATENDIMENTOS ---");
            System.out.println("1. Registrar Atendimento");
            System.out.println("2. Listar Atendimentos");
            System.out.println("3. Excluir Atendimento");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> cadastrarAtendimento();
                case 2 -> listarAtendimentos();
                case 3 -> excluirAtendimento();
            }

        } while (op != 0);
    }

    private static void cadastrarAtendimento() {
        System.out.print("ID Atendimento: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Data (yyyy-mm-dd): ");
        LocalDate data = LocalDate.parse(sc.nextLine());

        System.out.print("Observacoes: ");
        String obs = sc.nextLine();

        System.out.print("ID Cliente: ");
        int idCliente = Integer.parseInt(sc.nextLine());

        System.out.print("ID Servico Oferecido: ");
        int idSO = Integer.parseInt(sc.nextLine());

        AtendimentoBean a = new AtendimentoBean(id, data, obs, idCliente, idSO);
        AtendimentoController.create(a);
    }

    private static void listarAtendimentos() {
        HashSet<AtendimentoBean> lista = AtendimentoController.listAll();
        lista.forEach(System.out::println);
    }

    private static void excluirAtendimento() {
        System.out.print("ID do atendimento: ");
        int id = Integer.parseInt(sc.nextLine());
        AtendimentoController.delete(id);
    }
    // ============================== RELATORIOS =====================================

    private static void menuRelatorios() {
        ProximaDataModel proximaDataModel = new ProximaDataModel();
        ProximaDataController proximaDataController = new ProximaDataController(proximaDataModel);
        
        int op;
        do {
            System.out.println("\n--- RELATORIOS ---");
            System.out.println("1. Veiculos vendidos");
            System.out.println("2. Veiculos sem vendas");
            System.out.println("3. Valor total vendas por mes de uma concessionaria");
            System.out.println("4. Valor total vendas por mes de um vendedor");
            System.out.println("5. Proximo atendimento apos uma data especifica");
            
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> veiculosVendidos();
                case 2 -> veiculosSemVendas();
                case 3 -> {
                    System.out.print("ID da concessionaria: ");
                    int id = Integer.parseInt(sc.nextLine());

                    try {
                        vendaValorMesController.listarValorMensalConcessionaria(id).forEach(System.out::println);
                    } catch (Exception e) {
                        System.out.println("Erro ao gerar relatorio: " + e.getMessage());
                    }
                }
                case 4 -> {
                    System.out.print("ID do vendedor: ");
                    int id = Integer.parseInt(sc.nextLine());
                    
                    try {
                        vendaValorMesController.listarValorMensalPorVendedor(id).forEach(System.out::println);
                    } catch (Exception e) {
                        System.out.println("Erro ao gerar relatorio: " + e.getMessage());
                    }
                }
                case 5 -> {
                    System.out.print("Informe a data de referencia (yyyy-mm-dd): ");
                    LocalDate dataRef = LocalDate.parse(sc.nextLine());

                    System.out.print("Informe o nome do servico: ");
                    String nomeServico = sc.nextLine();

                    proximaDataController.listarProximaDataServico(dataRef, nomeServico);
                }
            }
            
        } while (op != 0);
        
    }
    private static void veiculosVendidos() {
        HashSet<VeiculoBean> lista = VeiculoController.vendidos();
        lista.forEach(System.out::println);
    }
    private static void veiculosSemVendas() {
        HashSet<VeiculoBean> lista = VeiculoController.semVendas();
        lista.forEach(System.out::println);
    }
}