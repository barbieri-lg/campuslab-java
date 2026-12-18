package sistema;

import usuarios.FuncaoUsuario;
import usuarios.Funcionario;
import usuarios.Solicitante;
import usuarios.Usuario;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Laboratorio {
    private ArrayList<Solicitante> solicitantes = new ArrayList<>();
    private ArrayList<Funcionario> funcionarios = new ArrayList<>();
    private ArrayList<Equipamento> equipamentos = new ArrayList<>();
    private ArrayList<Emprestimo> solicitacoes = new ArrayList<>();

    public ArrayList<Solicitante> getSolicitantes() {
        return solicitantes;
    }

    public ArrayList<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public ArrayList<Equipamento> getEquipamentos() {
        return equipamentos;
    }

    public ArrayList<Emprestimo> getSolicitacoes() {
        return solicitacoes;
    }

    public boolean isMatriculaValida(){return false;}

    public boolean isCodigoPatrimonioValido(){return false;}

    public void cadastrarSolicitante(Solicitante solicitante){
        int maxTentativas = 1000;

        for(int i = 0; i <= maxTentativas; i++) {
            Solicitante solicitanteCadastrado = solicitantes.stream().filter(f -> f.getMatricula().equals(solicitante.getMatricula())).findFirst().orElse(null);
            if (solicitanteCadastrado == null) {
                solicitantes.add(solicitante);
                System.out.printf("Solicitante: %s cadastrado com sucesso! Matricula: %s%n", solicitante.getNome(), solicitante.getMatricula());
                return;
            }

            solicitante.setMatricula(String.valueOf(ThreadLocalRandom.current().nextLong(1_000_000_000L, 10_000_000_000L)));
        }
        throw new IllegalStateException("Não foi possível gerar uma matrícula única.");
    }

    public void cadastrarFuncionario(Funcionario funcionario){
        int maxTentativas = 1000;

        for(int i = 0; i <= maxTentativas; i++) {
            Funcionario funcCadastrado = funcionarios.stream().filter(f -> f.getMatricula().equals(funcionario.getMatricula())).findFirst().orElse(null);
            if (funcCadastrado == null) {
                funcionarios.add(funcionario);
                System.out.printf("Funcionário: %s cadastrado com sucesso!Matricula: %s%n", funcionario.getNome(), funcionario.getMatricula());
                return;
            }

            funcionario.setMatricula(String.valueOf(ThreadLocalRandom.current().nextLong(1_000_000_000L, 10_000_000_000L)));
        }
        throw new IllegalStateException("Não foi possível gerar uma matrícula única.");
    }

    public void exibirMenuPrincipal(){
        boolean rodando = true;

        while(rodando) {
            if (!funcionarios.isEmpty()) {
                System.out.flush();
                System.out.println("========================================");
                System.out.println("        Bem-vindo ao CampusLab");
                System.out.println("========================================");
                System.out.println("[1] - Menu de funcionario");
                System.out.println("[2] - Menu de solicitante");
                System.out.println("[3] - Encerrar");
                System.out.println("========================================");
                System.out.print("Escolha uma opcao: ");
                short opcao = shortScanner();

                switch (opcao) {
                    case 1:
                        exibirMenuFuncionario();
                        break;
                    case 2:
                        exibirMenuSolicitante();
                        break;
                    default:
                        System.out.println("Sistema encerrado.");
                        rodando = false;
                        break;
                }
            } else {
                System.out.flush();
                System.out.println("========================================");
                System.out.println("        Bem-vindo ao CampusLab");
                System.out.println("========================================");
                System.out.println("[1] - Cadastrar funcionario");
                System.out.println("[2] - Encerrar");
                System.out.println("========================================");
                System.out.print("Escolha uma opcao: ");

                short opcao = shortScanner();

                switch (opcao) {
                    case 1:
                        exibirMenuCadastroFuncionario();
                        break;
                    default:
                        System.out.println("Sistema encerrado.");
                        rodando = false;
                        break;
                }
            }
        }
    }

    private void exibirMenuSolicitante(){
        boolean rodando = true;

        System.out.println("========================================");
        System.out.println("          Menu de Solicitante");
        System.out.println("========================================");
        System.out.print("Matricula do solicitante (Digite 's' para sair): ");
        String matricula = stringScanner();

        while(rodando) {
            if(matricula.equals("s")){rodando = false;}

            Solicitante solicitanteCadastrado = solicitantes.stream().filter(s -> s.getMatricula().equals(matricula)).findFirst().orElse(null);

            if (solicitanteCadastrado != null) {
                System.out.flush();
                System.out.println("========================================");
                System.out.println("          Menu de Solicitante");
                System.out.println("========================================");
                System.out.printf("%s - Matricula: %s%n", solicitanteCadastrado.getNome(), solicitanteCadastrado.getMatricula());
                System.out.println("[1] - Consultar estoque");
                System.out.println("[2] - Acompanhar solicitações");
                System.out.println("[3] - Sair");
                System.out.println("========================================");
                System.out.print("Escolha uma opcao: ");

                short opcao = shortScanner();

                switch (opcao) {
                    case 1:
                        exibirTelaEstoque(solicitanteCadastrado);
                        break;
                    case 2:
                        exibirTelaSolicitacaoSolicitante(solicitanteCadastrado);
                        break;
                    default:
                        rodando = false;
                        break;
                }
            } else {
                System.out.printf("Não existe nenhum solicitante com matrícula [%s] cadastrado no sistema.%nTente novamente.%n", matricula);
                rodando = false;
            }
        }
    }

    private void exibirMenuFuncionario(){
        boolean rodando = true;

        System.out.println("========================================");
        System.out.println("          Menu de Funcionario");
        System.out.println("========================================");
        System.out.print("Matricula do funcionario (Digite 's' para sair): ");
        String matricula = stringScanner();

        while(rodando) {

            if(matricula.equals("s")){rodando = false;}

            Funcionario funcionarioCadastrado = funcionarios.stream().filter(f -> f.getMatricula().equals(matricula)).findFirst().orElse(null);

            if (funcionarioCadastrado != null) {
                System.out.flush();
                System.out.println("========================================");
                System.out.println("          Menu de Funcionario");
                System.out.println("========================================");
                System.out.printf("%s - Matricula: %s%n", funcionarioCadastrado.getNome(), funcionarioCadastrado.getMatricula());
                System.out.println("[1] - Cadastrar funcionario");
                System.out.println("[2] - Cadastrar solicitante");
                System.out.println("[3] - Registrar equipamento");
                System.out.println("[4] - Consultar estoque");
                System.out.println("[5] - Acompanhar solicitações");
                System.out.println("[6] - Sair");
                System.out.println("========================================");
                System.out.print("Escolha uma opcao: ");

                short opcao = shortScanner();

                switch (opcao) {
                    case 1:
                        exibirMenuCadastroFuncionario();
                        break;
                    case 2:
                        exibirMenuCadastroSolicitante();
                        break;
                    case 3:
                        exibirMenuRegistroEquipamento(funcionarioCadastrado);
                        break;
                    case 4:
                        exibirTelaEstoque(funcionarioCadastrado);
                        break;
                    case 5:
                        exibirTelaSolicitacaoFuncionario(funcionarioCadastrado);
                        break;
                    default:
                        rodando = false;
                        break;
                }
            } else {
                System.out.printf("Não existe nenhum funcionário com matrícula [%s] cadastrado no sistema.%nTente novamente.%n", matricula);
                rodando = false;
            }
        }
    }

    private void exibirMenuCadastroFuncionario(){
        System.out.flush();
        System.out.println("========================================");
        System.out.println("        CADASTRO DE FUNCIONARIO");
        System.out.println("========================================");
        System.out.print("Nome do funcionario: ");
        String nome = stringScanner();

        System.out.print("Email do funcionario: ");
        String email = stringScanner();

        System.out.println("========================================");
        cadastrarFuncionario(new Funcionario(nome, email));
    }

    private void exibirMenuCadastroSolicitante(){
        System.out.flush();
        System.out.println("========================================");
        System.out.println("        CADASTRO DE SOLICITANTE");
        System.out.println("========================================");
        System.out.print("Nome do solicitante: ");
        String nome = stringScanner();

        System.out.print("Email do solicitante: ");
        String email = stringScanner();

        System.out.println("========================================");
        cadastrarSolicitante(new Solicitante(nome, email));
    }

    private void exibirMenuRegistroEquipamento(Funcionario funcionario){
        boolean rodando = true;

        while(rodando) {
            System.out.flush();
            System.out.println("========================================");
            System.out.println("        Registro de Equipamento");
            System.out.println("========================================");
            System.out.println("[1] - Registrar novo equipamento");
            System.out.println("[2] - Retornar ao menu de funcionario");
            System.out.println("========================================");
            System.out.print("Escolha uma opcao: ");

            short opcao = shortScanner();

            System.out.println("========================================");

            if (opcao == 1) {
                System.out.print("Nome do equipamento: ");
                String nome = stringScanner();

                System.out.print("Descrição do equipamento: ");
                String descricao = stringScanner();

                System.out.print("Categoria do equipamento: ");
                String categoria = stringScanner();

                funcionario.registrarEquipamento(new Equipamento(nome, descricao, categoria), this);
            } else {
                rodando = false;
            }
        }
    }

    private void exibirTelaEstoque(Usuario usuario){
        boolean rodando = true;
        boolean rodando2 = true;

        if(usuario.getClass() == Funcionario.class)
            while(rodando){
                System.out.flush();
                System.out.println("========================================");
                System.out.println("        ESTOQUE DE EQUIPAMENTOS");
                System.out.println("========================================");
                usuario.consultarEquipamentos(equipamentos);
                System.out.println("========================================");
                System.out.println("[1] - Disponíveis para empréstimo");
                System.out.println("[2] - Em manutenção");
                System.out.println("[3] - Sair");
                System.out.print("Escolha uma opcao: ");
                short opcao1 = shortScanner();

                if(opcao1 == 1){
                    while(rodando2) {
                        System.out.flush();
                        usuario.consultarDisponiveis(equipamentos);
                        System.out.println("========================================");
                        System.out.println("[1] - Enviar equipamento para manutenção");
                        System.out.println("[2] - Sair");
                        System.out.print("Escolha uma opcao: ");
                        short opcao2 = shortScanner();

                        if (opcao2 == 1) {
                            System.out.println("========================================");
                            System.out.println("Código do equipamento: ");
                            String codigoPatrimonio = stringScanner();
                            ((Funcionario) usuario).enviarManutencao(codigoPatrimonio, this);
                        } else {
                            rodando2 = false;
                        }
                    }

                }
                else if(opcao1 == 2){
                    while(rodando2) {
                        System.out.flush();
                        ((Funcionario) usuario).consultarIndisponiveis(equipamentos);
                        System.out.println("========================================");
                        System.out.println("[?] - Sair");
                        System.out.print("Digite qualquer numero para sair: ");
                        short opcao2 = shortScanner();
                        rodando2 = false;
                    }
                }
                else{
                    rodando = false;
                }
            }
        else{
            while(rodando){
                System.out.flush();
                System.out.println("========================================");
                System.out.println("        ESTOQUE DE EQUIPAMENTOS");
                System.out.println("========================================");
                usuario.consultarEquipamentos(equipamentos);
                System.out.println("========================================");
                System.out.println("[1] - Disponíveis para empréstimo");
                System.out.println("[2] - Sair");
                System.out.print("Escolha uma opcao: ");
                short opcao1 = shortScanner();

                if(opcao1 == 1){
                    while(rodando2) {
                        usuario.consultarDisponiveis(equipamentos);
                        System.out.println("========================================");
                        System.out.println("[1] - Solicitar empréstimo");
                        System.out.println("[2] - Sair");
                        System.out.print("Escolha uma opcao: ");
                        short opcao2 = shortScanner();

                        if (opcao2 == 1) {
                            System.out.print("Código do equipamento: ");
                            String codigo = stringScanner();

                            ((Solicitante) usuario).solicitarEmprestimo(codigo, this);
                        }
                        else{
                            rodando2 = false;
                        }
                    }
                }
                else{rodando = false;}
            }
        }
    }

    private void exibirTelaSolicitacaoFuncionario(Funcionario funcionario){
        boolean rodando = true;

        while(rodando) {
            System.out.flush();
            System.out.println("========================================");
            System.out.println("        Registro de solicitações");
            System.out.println("========================================");
            funcionario.acompanharSolicitacoes(solicitacoes);
            System.out.println("========================================");
            System.out.println("[1] - Autorizar empréstimo");
            System.out.println("[2] - Rejeitar solicitação");
            System.out.println("[3] - Registrar devolução");
            System.out.println("[4] - Sair");
            System.out.print("Escolha uma opcao: ");

            short opcao = shortScanner();

            switch (opcao){
                case 1:
                    System.out.println("========================================");

                    System.out.println("Matrícula do solicitante: ");
                    String matricula1 = stringScanner();

                    System.out.println("Código de patrimônio do equipamento: ");
                    String codigo1 = stringScanner();
                    funcionario.autorizarEmprestimo(matricula1, codigo1,this);
                    break;
                case 2:
                    System.out.println("========================================");

                    System.out.println("Matrícula do solicitante: ");
                    String matricula2 = stringScanner();

                    System.out.println("Código de patrimônio do equipamento: ");
                    String codigo2 = stringScanner();
                    funcionario.rejeitarEmprestimo(matricula2, codigo2, this);
                    break;
                case 3:
                    System.out.println("========================================");

                    System.out.println("Matrícula do solicitante: ");
                    String matricula3 = stringScanner();

                    System.out.println("Código de patrimônio do equipamento: ");
                    String codigo3 = stringScanner();
                    funcionario.registrarDevolucao(matricula3, codigo3, this);
                    break;
                default:
                    rodando = false;
                    break;
            }
        }
    }

    private void exibirTelaSolicitacaoSolicitante(Solicitante solicitante){
        boolean rodando = true;

        while(rodando) {
            System.out.flush();
            System.out.println("========================================");
            System.out.println("        Registro de solicitações");
            System.out.println("========================================");
            solicitante.acompanharSolicitacoes(solicitacoes);
            System.out.println("========================================");
            System.out.println("[1] - Cancelar solicitação");
            System.out.println("[2] - Sair");
            System.out.print("Escolha uma opcao: ");

            short opcao = shortScanner();

            switch (opcao){
                case 1:
                    System.out.println("========================================");
                    System.out.println("Código de patrimônio do equipamento: ");
                    String codigo = stringScanner();

                    solicitante.cancelarSolicitacao(codigo, this);
                    break;
                default:
                    rodando = false;
                    break;
            }
        }
    }

    public static short shortScanner(){
        Scanner sc = new Scanner(System.in);
        return sc.nextShort();
    }

    public static String stringScanner(){
        Scanner sc = new Scanner(System.in);
        return sc.nextLine();
    }
}
