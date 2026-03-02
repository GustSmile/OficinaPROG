public class HoraDescontada {
    public static double calcularDesconto(Cargo cargo, int horaDescontada){
        double salarioBase = cargo.getSalario();
        int cargaHoraria = cargo.getCargaHoraria();

        double valorHora = (salarioBase/cargaHoraria)*horaDescontada;
        return valorHora;
    }
}
