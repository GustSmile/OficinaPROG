public class ImprimirFolha {
    
    public static void imprimirFolha(Pagamento pagamento){
        String nomeFuncionario = pagamento.getFuncionario().getNome();
        String nomeCargo = pagamento.getFuncionario().getCargo().getNomeCargo();
        double salarioBase = pagamento.getFuncionario().getCargo().getSalario();
        int cargaHoraria = pagamento.getFuncionario().getCargo().getCargaHoraria();
        int horasCalculadas = Pagamento.hora();
        double dinheiro = pagamento.calcularPagamento();

        if(horasCalculadas>0){ 
            System.out.println(
            "Nome do Funcionário: "+nomeFuncionario+
            "\nCargo: "+nomeCargo+
            "\nSalário Base: R$"+salarioBase+
            "\nCarga Horária: "+cargaHoraria+"hrs"+
            "\nHoras Extras: "+horasCalculadas+"hrs"+
            "\nPagamento: R$"+dinheiro);
        }else if (horasCalculadas<0) {
            System.out.println(
            "Nome do Funcionário: "+nomeFuncionario+
            "\nCargo: "+nomeCargo+
            "\nSalário Base: R$"+salarioBase+
            "\nCarga Horária: "+cargaHoraria+"hrs"+
            "\nHoras Descontadas: "+horasCalculadas+"hrs"+
            "\nPagamento: R$"+dinheiro);
        }else {
            System.out.println(
            "Nome do Funcionário: "+nomeFuncionario+
            "\nCargo: "+nomeCargo+
            "\nSalário Base: R$"+salarioBase+
            "\nCarga Horária: "+cargaHoraria+"hrs"+
            "\nPagamento: R$"+dinheiro);
        }
    }
}
