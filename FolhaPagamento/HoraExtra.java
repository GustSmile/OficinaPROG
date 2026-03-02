public class HoraExtra {
    public static double calcularHoraExtra(Cargo cargo, int horaExtraTrabalhada){
        double salarioBase = cargo.getSalario();
        int cargaHoraria = cargo.getCargaHoraria();

        double valorHora = ((salarioBase/cargaHoraria)*1.5)*horaExtraTrabalhada;
        return valorHora;
    }
}
