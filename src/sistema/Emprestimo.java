package sistema;

import usuarios.Solicitante;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Emprestimo {
    public Solicitante getInteressado() {
        return interessado;
    }

    public Equipamento getEquipamento() {
        return equipamento;
    }

    public LocalDateTime getMomentoSolicitacao() {
        return momentoSolicitacao;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public LocalDate getPrazoDevolucao() {
        return prazoDevolucao;
    }

    public LocalDate getDevolucaoEfetiva() {
        return devolucaoEfetiva;
    }

    public SituacaoSolicitacao getSituacao() {
        return situacao;
    }

    private Solicitante interessado;
    private Equipamento equipamento;
    private final LocalDateTime momentoSolicitacao = LocalDateTime.now();
    private LocalDate dataRetirada;

    public void setDataRetirada() {
        this.dataRetirada = LocalDate.now();
    }

    public void setPrazoDevolucao() {
        this.prazoDevolucao = dataRetirada.plusDays(7);
    }

    public void setDevolucaoEfetiva() {
        this.devolucaoEfetiva = LocalDate.now();
    }

    private LocalDate prazoDevolucao;
    private LocalDate devolucaoEfetiva;

    public void setSituacao(SituacaoSolicitacao situacao) {
        this.situacao = situacao;
    }

    private SituacaoSolicitacao situacao = SituacaoSolicitacao.ANALISE;

    public Emprestimo(Solicitante interessado, Equipamento equipamento){
        this.interessado = interessado;
        this.equipamento = equipamento;
    }

    public boolean isCancelavel(){return false;}

    public boolean isRetornavel(){
        if(this.situacao == SituacaoSolicitacao.ATIVA){
            return true;
        }
        else{return false;}
    }
}
