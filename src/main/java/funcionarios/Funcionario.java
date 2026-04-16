package funcionarios;

public class Funcionario {

    private String codigo;
    private String nome;
    private double renda = 1000;
    private String comissao;

    public Funcionario(String codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }

    public String getComissao() {
        return comissao;
    }

    public void setComissao(String comissao) {
        this.comissao = comissao;
    }

    public double getRenda() {
        return this.renda;
    }

    public void setRenda(double renda) {
        this.renda = renda;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Funcionario{" +
                "nome='" + this.getNome() + '\'' +
                ", comissao='" + this.getComissao() + '\'' +
                ", salarioTotal=" + (this.getRenda() + FuncionarioMain.getValorComissao(this.getComissao())) +
                '}';
    }
}
