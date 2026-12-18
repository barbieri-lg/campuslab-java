package sistema;

import java.util.concurrent.ThreadLocalRandom;

public class Equipamento implements IEmprestavel {
    private String codigoPatrimonio = String.valueOf(ThreadLocalRandom.current().nextInt(1000, 10000));
    private String nome;
    private String descricao;
    private String categoria;
    private SituacaoEquipamento situacao = SituacaoEquipamento.DISPONIVEL;

    public void setSituacao(SituacaoEquipamento situacao) {
        this.situacao = situacao;
    }

    public void setCodigoPatrimonio(String codigoPatrimonio) {
        this.codigoPatrimonio = codigoPatrimonio;
    }

    public String getCodigoPatrimonio() {
        return codigoPatrimonio;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public SituacaoEquipamento getSituacao() {
        return situacao;
    }

    public Equipamento(String nome, String descricao, String categoria){
        this.nome = nome;
        this.descricao = descricao;
        this.categoria = categoria;
    }

    @Override
    public boolean isEmprestavel(Laboratorio laboratorio) {
        if(laboratorio.getEquipamentos().stream().anyMatch(e -> e.getCodigoPatrimonio().equals(this.codigoPatrimonio) && e.getSituacao() == SituacaoEquipamento.DISPONIVEL)){
            return true;
        }
        else{return false;}
    }

    public boolean isManutenivel(){
        return situacao == SituacaoEquipamento.DISPONIVEL;
    }
}
