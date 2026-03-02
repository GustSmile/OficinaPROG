public class Main {
    
    public static void main(String[] args) {
        Cargo TI = new Cargo( 220,  "TI",  2000);
        Funcionario Gustavo = new Funcionario("Gustavo", TI);
        Pagamento pagamento = new Pagamento(Gustavo, 219);
        ImprimirFolha.imprimirFolha(pagamento);
    }
}
