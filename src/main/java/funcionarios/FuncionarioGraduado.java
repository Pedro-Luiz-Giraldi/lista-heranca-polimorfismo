package funcionarios;

public class FuncionarioGraduado extends FuncionarioEnsinoMedio {

    private String universidade;
    private double renda = super.getRenda() * 2.00;


    public FuncionarioGraduado(String codigo, String nome, String escolaEnsinoBasico, String escolaEnsinoMedio, String universidade) {
        super(codigo, nome, escolaEnsinoBasico, escolaEnsinoMedio);
        this.universidade = universidade;
    }

    public String getUniversidade() {
        return universidade;
    }

    public void setUniversidade(String universidade) {
        this.universidade = universidade;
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
