public class CalculoHoras {
    public static double calculoHoras (Cargo cargo, int horasTrabalhadas){
        int cargaHoraria = cargo.getCargaHoraria();
        double salario = cargo.getSalario();
        int horaCalculada;
        if (horasTrabalhadas>cargaHoraria){
            horaCalculada = horasTrabalhadas - cargaHoraria;
            double horaExtra = HoraExtra.calcularHoraExtra(cargo, horaCalculada);
            salario += horaExtra;
            return salario;
        }else if (horasTrabalhadas<cargaHoraria){
            horaCalculada = cargaHoraria - horasTrabalhadas;
            double desconto = HoraDescontada.calcularDesconto(cargo, horaCalculada);
            salario = salario-desconto;
            return salario;
        }else{
            return salario;
        }
    }
}
