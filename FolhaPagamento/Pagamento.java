public class Pagamento {
    private static Funcionario funcionario;
    private static int horasTrabalhadas;

    public static Funcionario getFuncionario() {
        return funcionario;
    }
    public static void setFuncionario(Funcionario funcionario) {
        Pagamento.funcionario = funcionario;
    }

    public static int getHorasTrabalhadas() {
        return horasTrabalhadas;
    }
    public static void setHorasTrabalhadas(int horasTrabalhadas) {
        Pagamento.horasTrabalhadas = horasTrabalhadas;
    }

    public Pagamento(Funcionario funcionario, int horasTrabalhadas) {
        this.funcionario = funcionario;
        this.horasTrabalhadas = horasTrabalhadas;
    }


    // HORAS EXTRAS OU DESCONTADAS
    public static int hora() {
        int cargaHoraria = funcionario.getCargo().getCargaHoraria();
        int hora = horasTrabalhadas - cargaHoraria;
        return hora;
    }
   
    // CALCULAR PAGAMENTO
    public static double calcularPagamento(){
        Double salario = funcionario.getCargo().getSalario();
       
        salario = CalculoHoras.calculoHoras(funcionario.getCargo(), horasTrabalhadas);
        salario = Imposto.calcularImposto(salario);

        return salario;
    }

    

}
