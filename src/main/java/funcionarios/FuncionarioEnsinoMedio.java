package funcionarios;

public class FuncionarioEnsinoMedio extends FuncionarioEnsinoBasico {

    private String escolaEnsinoMedio;

    private double renda = super.getRenda() * 1.50;


    public FuncionarioEnsinoMedio(String codigo, String nome, String escolaEnsinoBasico, String escolaEnsinoMedio) {
        super(codigo, nome, escolaEnsinoBasico);
        this.escolaEnsinoMedio = escolaEnsinoMedio;
    }

    public String getEscolaEnsinoMedio() {
        return escolaEnsinoMedio;
    }

    public void setEscolaEnsinoMedio(String escolaEnsinoMedio) {
        this.escolaEnsinoMedio = escolaEnsinoMedio;
    }

    @Override
    public double getRenda() { return this.renda; }

    @Override
    public String toString() {
        return "Funcionario{" +
                "nome='" + this.getNome() + '\'' +
                ", comissao='" + this.getComissao() + '\'' +
                ", salarioTotal=" + (this.renda + FuncionarioMain.getValorComissao(this.getComissao())) +
                '}';
    }
}