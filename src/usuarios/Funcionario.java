package usuarios;

import sistema.*;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class Funcionario extends Usuario{
    public Funcionario(String nome, String email){
        super(nome, email);
        setFuncao(FuncaoUsuario.FUNCIONARIO);
    }

    public void registrarEquipamento(Equipamento equipamento, Laboratorio laboratorio){
        List<Equipamento> equipamentos = laboratorio.getEquipamentos();

        int maxTentativas = 1000;

        for(int i = 0; i <= maxTentativas; i++) {
            Equipamento equipamentoCadastrado = equipamentos.stream().filter(e -> e.getCodigoPatrimonio().equals(equipamento.getCodigoPatrimonio())).findFirst().orElse(null);
            if (equipamentoCadastrado == null) {
                equipamentos.add(equipamento);
                System.out.printf("Funcionário: %s - %s cadastrado com sucesso!%n", equipamento.getNome(), equipamento.getDescricao());
                return;
            }

            equipamento.setCodigoPatrimonio(String.valueOf(ThreadLocalRandom.current().nextLong(1_000_000_000L, 10_000_000_000L)));
        }
        throw new IllegalStateException("Não foi possível gerar um código de patrimônio próprio.");
    }

    public void autorizarEmprestimo(String matricula, String codPatrimonio, Laboratorio laboratorio){
        for(Emprestimo solicitacao:laboratorio.getSolicitacoes()){
            if(solicitacao.getEquipamento().getCodigoPatrimonio().equals(codPatrimonio) && solicitacao.getInteressado().getMatricula().equals(matricula) && solicitacao.getSituacao() == SituacaoSolicitacao.ANALISE){
                    solicitacao.setDataRetirada();
                    solicitacao.setPrazoDevolucao();
                    solicitacao.getEquipamento().setSituacao(SituacaoEquipamento.EMPRESTADO);
                    solicitacao.setSituacao(SituacaoSolicitacao.ATIVA);
                    System.out.printf("%s retirou %s! | Situação da solicitação: %s", solicitacao.getInteressado().getNome(), solicitacao.getEquipamento().getNome(), solicitacao.getSituacao());
                    return;
            }
            else if (solicitacao == laboratorio.getSolicitacoes().getLast()){
                System.out.println("O equipamento não está reservado para este solicictante.");
            }
        }
    }

    public void rejeitarEmprestimo(String matricula, String codPatrimonio, Laboratorio laboratorio){
        for(Emprestimo solicitacao:laboratorio.getSolicitacoes()){
            if(solicitacao.getEquipamento().getCodigoPatrimonio().equals(codPatrimonio) && solicitacao.getInteressado().getMatricula().equals(matricula) && solicitacao.getSituacao()== SituacaoSolicitacao.ANALISE){
                solicitacao.getEquipamento().setSituacao(SituacaoEquipamento.DISPONIVEL);
                solicitacao.setSituacao(SituacaoSolicitacao.REJEITADA);
                System.out.println("Solicitação rejeitada.");
                return;
            }
            else if(solicitacao == laboratorio.getSolicitacoes().getLast()){
                System.out.println("O equipamento não está reservado para este solicictante.");
            }
        }
    }

    public void registrarDevolucao(String matricula, String codPatrimonio, Laboratorio laboratorio){
        for(Emprestimo emprestimo: laboratorio.getSolicitacoes()){
            if(emprestimo.getInteressado().getMatricula().equals(matricula) && emprestimo.getEquipamento().getCodigoPatrimonio().equals(codPatrimonio) && emprestimo.isRetornavel()){
                emprestimo.getEquipamento().setSituacao(SituacaoEquipamento.DISPONIVEL);
                emprestimo.setDevolucaoEfetiva();
                emprestimo.setSituacao(SituacaoSolicitacao.FINALIZADA);
                System.out.printf("Empréstimo finalizado! %s devolvido em %s.%n", emprestimo.getEquipamento().getNome(), emprestimo.getDevolucaoEfetiva());
                return;
            }
            else if(emprestimo == laboratorio.getSolicitacoes().getLast()){
                System.out.println("O solicitante não está com este equipamento.");
            }
        }
    }

    public void consultarIndisponiveis(List<Equipamento> equipamentos){
        equipamentos.stream().filter(e -> e.getSituacao() == SituacaoEquipamento.MANUTENCAO).forEach(e -> System.out.printf("|Nome: %s | Categoria: %s | Código: %s | Situação: %s|%n", e.getNome(), e.getCategoria(), e.getCodigoPatrimonio(), e.getSituacao()));
    }

    public void enviarManutencao(String codPatrimonio, Laboratorio laboratorio){
        List<Equipamento> equipamentos = laboratorio.getEquipamentos().stream().filter(Equipamento::isManutenivel).toList();

        Equipamento equipamento2 = equipamentos.stream().filter(equipamento -> equipamento.getCodigoPatrimonio().equals( codPatrimonio)).findFirst().orElse(null);

        if(equipamento2 != null){
            int i = laboratorio.getEquipamentos().indexOf(equipamento2);

            laboratorio.getEquipamentos().get(i).setSituacao(SituacaoEquipamento.MANUTENCAO);

            System.out.println("Equipamento enviado para manutenção.");
        }
        else{
            System.out.println("Este equipamento não está disponível.");
        }
    }

    public void acompanharSolicitacoes(List<Emprestimo> solicitacoes){
        for(Emprestimo solicitacao:solicitacoes){
            if(solicitacao.getSituacao() != SituacaoSolicitacao.ATIVA && solicitacao.getSituacao() != SituacaoSolicitacao.FINALIZADA){
                System.out.printf("| Solicitação de %s [%s] efetuada por %s [%s] - %s (%s) |%n", solicitacao.getEquipamento().getNome(), solicitacao.getEquipamento().getCodigoPatrimonio(), solicitacao.getInteressado().getNome(), solicitacao.getInteressado().getMatricula(), solicitacao.getSituacao(), solicitacao.getMomentoSolicitacao());
            }
            else if(solicitacao.getSituacao() == SituacaoSolicitacao.ATIVA){
                System.out.printf("| Solicitação de %s [%s] efetuada por %s [%s] - %s (%s) | Data de retirada: %s | Prazo de devolução: %s |%n", solicitacao.getEquipamento().getNome(), solicitacao.getEquipamento().getCodigoPatrimonio(), solicitacao.getInteressado().getNome(), solicitacao.getInteressado().getMatricula(), solicitacao.getSituacao(), solicitacao.getMomentoSolicitacao(),solicitacao.getDataRetirada(), solicitacao.getPrazoDevolucao());
            }
            else{
                System.out.printf("| Solicitação de %s efetuada por %s - %s (%s) | Data de retirada: %s | Prazo de devolução: %s | Devolução efetiva: %s |%n", solicitacao.getEquipamento().getNome(), solicitacao.getInteressado().getNome(), solicitacao.getSituacao(), solicitacao.getMomentoSolicitacao(),solicitacao.getDataRetirada(), solicitacao.getPrazoDevolucao(), solicitacao.getDevolucaoEfetiva());
            }
        }
    }

}
