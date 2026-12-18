package usuarios;

import sistema.Emprestimo;
import sistema.Equipamento;
import sistema.SituacaoEquipamento;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public abstract class Usuario {
    private String nome;
    private String matricula = String.valueOf(ThreadLocalRandom.current().nextLong(1_000_000_000L, 10_000_000_000L));
    private String email;
    private FuncaoUsuario funcao;
    private boolean ativo = true;

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setFuncao(FuncaoUsuario funcao) {
        this.funcao = funcao;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getEmail() {
        return email;
    }

    public FuncaoUsuario getFuncao() {
        return funcao;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public Usuario(String nome, String email){
        this.nome = nome;
        this.email = email;
    }

    public void consultarEquipamentos(List<Equipamento> equipamentos){
        equipamentos.forEach(e -> System.out.printf("|%s|%s|%s|%s|%n", e.getNome(), e.getCategoria(), e.getCodigoPatrimonio(), e.getSituacao()));
    }

    public void consultarDisponiveis(List<Equipamento> equipamentos){
        equipamentos.stream().filter(e -> e.getSituacao() == SituacaoEquipamento.DISPONIVEL).forEach(e -> System.out.printf("|Nome: %s | Categoria: %s | Código: %s | Situação: %s|%n", e.getNome(), e.getCategoria(), e.getCodigoPatrimonio(), e.getSituacao()));
    }

    public abstract void acompanharSolicitacoes(List<Emprestimo> solicitacoes);
}
