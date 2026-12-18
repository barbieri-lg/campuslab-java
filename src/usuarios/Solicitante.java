package usuarios;

import sistema.*;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

public class Solicitante extends Usuario implements IEmprestavel {
    public Solicitante(String nome, String email){
        super(nome, email);
        setFuncao(FuncaoUsuario.SOLICITANTE);
    }

    @Override
    public boolean isEmprestavel(Laboratorio laboratorio) {
        if (!isAtivo()) {
            return false;
        }

        for (Solicitante solicitante : laboratorio.getSolicitantes()) {
            if (solicitante.getMatricula().equals(getMatricula())) {
                int qtdEmprestimos = (int) laboratorio.getSolicitacoes().stream().filter(s -> s.getInteressado().getMatricula().equals(getMatricula())).filter(s -> s.getSituacao() == SituacaoSolicitacao.ANALISE || s.getSituacao() == SituacaoSolicitacao.ATIVA).count();

                if (qtdEmprestimos >= 2) {
                    return false;
                }

                boolean temAtraso = laboratorio.getSolicitacoes().stream().filter(s -> s.getInteressado().getMatricula().equals(getMatricula())).anyMatch(s -> s.getSituacao() == SituacaoSolicitacao.ATIVA && s.getDevolucaoEfetiva() == null && s.getPrazoDevolucao() != null && LocalDate.now().isAfter(s.getPrazoDevolucao()));

                return !temAtraso;
            }
        }

        return false;
    }

    public void solicitarEmprestimo(String codigoPatrimonio, Laboratorio laboratorio){
        try {
            Equipamento equipamento = laboratorio.getEquipamentos().stream().filter(e -> e.getCodigoPatrimonio().equals(codigoPatrimonio)).findFirst().orElseThrow();

            if(isEmprestavel(laboratorio) && equipamento.isEmprestavel(laboratorio)){
                equipamento.setSituacao(SituacaoEquipamento.RESERVADO);
                laboratorio.getSolicitacoes().add(new Emprestimo(this, equipamento));
                System.out.println("Solicitação efetuada! Aguarde a aprovação do funcionário.");
            }
            else if(!isEmprestavel(laboratorio)){
                System.out.println("Você não está apto a realizar uma solicitação.");
            }
            else{
                System.out.println("O equipamento desejado não está disponível no estoque.");
            }
        }
        catch(NoSuchElementException e){
            System.out.println("Nenhum equipamento cadastrado com eese codigo foi encontrado.");
        }
    }

    public void cancelarSolicitacao(String codigoPatrimonio, Laboratorio laboratorio){
        try {
            Emprestimo emprestimo = laboratorio.getSolicitacoes().stream().filter(e -> e.getInteressado().getMatricula().equals(getMatricula()) && e.getEquipamento().getCodigoPatrimonio().equals(codigoPatrimonio)).findFirst().orElseThrow();
            if(emprestimo.getSituacao() == SituacaoSolicitacao.ANALISE){
                emprestimo.getEquipamento().setSituacao(SituacaoEquipamento.DISPONIVEL);
                emprestimo.setSituacao(SituacaoSolicitacao.CANCELADA);
                System.out.println("Solicitação cancelada com sucesso!");
            }
            else{
                System.out.println("Você não pode cancelar esta solicitação.");
            }
        }
        catch (NoSuchElementException e){
            System.out.println("Você não solicitou esse equipamento.");
        }
    }

    public void acompanharSolicitacoes(List<Emprestimo> solicitacoes){
        for(Emprestimo solicitacao:solicitacoes.stream().filter(s -> s.getInteressado().getMatricula().equals(getMatricula())).toList()){
            if(solicitacao.getSituacao() != SituacaoSolicitacao.ATIVA && solicitacao.getSituacao() != SituacaoSolicitacao.FINALIZADA){
                System.out.printf("| Solicitação de %s efetuada por %s - %s (%s) |%n", solicitacao.getEquipamento().getNome(), solicitacao.getInteressado().getNome(), solicitacao.getSituacao(), solicitacao.getMomentoSolicitacao());
            }
            else if(solicitacao.getSituacao() == SituacaoSolicitacao.ATIVA){
                System.out.printf("| Solicitação de %s efetuada por %s - %s (%s) | Data de retirada: %s | Prazo de devolução: %s |%n", solicitacao.getEquipamento().getNome(), solicitacao.getInteressado().getNome(), solicitacao.getSituacao(), solicitacao.getMomentoSolicitacao(),solicitacao.getDataRetirada(), solicitacao.getPrazoDevolucao());
            }
            else{
                System.out.printf("| Solicitação de %s efetuada por %s - %s (%s) | Data de retirada: %s | Prazo de devolução: %s | Devolução efetiva: %s |%n", solicitacao.getEquipamento().getNome(), solicitacao.getInteressado().getNome(), solicitacao.getSituacao(), solicitacao.getMomentoSolicitacao(),solicitacao.getDataRetirada(), solicitacao.getPrazoDevolucao(), solicitacao.getDevolucaoEfetiva());
            }
        }
    }
}
