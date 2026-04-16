package funcionarios;

public class FuncionarioMain {

    public static double getValorComissao(String comissao) {
        if (comissao.equals("Gerente")) {
            return 1500;
        } else if (comissao.equals("Supervisor")) {
            return 600;
        } else if (comissao.equals("Vendedor")) {
            return 250;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {

        for (int i = 0; i <= 9; i++) {
            if (i <= 3) {
                Empresa.funcionarios[i] = new FuncionarioEnsinoBasico(
                        "1234", "Roberto","Escola Básica");
            } else if (i <= 7) {
                Empresa.funcionarios[i] = new FuncionarioEnsinoMedio(
                        "1234", "Alberto","Escola Básica",
                        "Escola Média");
            } else {
                Empresa.funcionarios[i] = new FuncionarioGraduado(
                        "1234", "Alberto","Escola Básica",
                        "Escola Média", "Universidade");
            }

           if (i == 0) {
               Empresa.funcionarios[i].setComissao("Gerente");
           } else if (i <=2 ) {
               Empresa.funcionarios[i].setComissao("Supervisor");
           } else {
               Empresa.funcionarios[i].setComissao("Vendedor");
           }
        }

        double custoTotal = 0;

        double custoBasico = 0;
        double custoMedio = 0;
        double custoGraduado = 0;

        for (Funcionario f : Empresa.funcionarios) {

            custoTotal += f.getRenda();
            custoTotal += getValorComissao(f.getComissao());

            if (f instanceof FuncionarioGraduado) {
                custoGraduado += f.getRenda();

                custoGraduado += getValorComissao(f.getComissao());
            } else

            if (f instanceof FuncionarioEnsinoMedio) {
                custoMedio += f.getRenda();

                custoMedio += getValorComissao(f.getComissao());
            } else

            if (f instanceof FuncionarioEnsinoBasico) {
                custoBasico += f.getRenda();

                custoBasico += getValorComissao(f.getComissao());
            }

            System.out.println(f.toString());
        }

        System.out.printf("custo total: %.2f\n", custoTotal);
        System.out.printf("custo basico: %.2f\n", custoBasico);
        System.out.printf("custo medio: %.2f\n", custoMedio);
        System.out.printf("custo graduado: %.2f\n", custoGraduado);
    }
}
