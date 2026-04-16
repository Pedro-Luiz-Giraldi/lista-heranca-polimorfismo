package funcionarios;

public class FuncionarioEnsinoBasico extends Funcionario {

    private String escolaEnsinoBasico;
    private double renda = super.getRenda() * 1.10;

    public FuncionarioEnsinoBasico(String codigo, String nome, String escolaEnsinoBasico) {
        super(codigo, nome);
        this.escolaEnsinoBasico = escolaEnsinoBasico;
    }

    public String getEscolaEnsinoBasico() {
        return escolaEnsinoBasico;
    }

    public void setEscolaEnsinoBasico(String escolaEnsinoBasico) {
        this.escolaEnsinoBasico = escolaEnsinoBasico;
    }

    @Override
    public double getRenda() {
        return this.renda;
    }

    @Override
    public String toString() {
        return "Funcionario{" +
                "nome='" + this.getNome() + '\'' +
                ", comissao='" + this.getComissao() + '\'' +
                ", salarioTotal=" + (this.renda + FuncionarioMain.getValorComissao(this.getComissao())) +
                '}';
    }
}