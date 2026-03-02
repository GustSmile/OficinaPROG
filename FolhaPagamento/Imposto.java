public class Imposto {
    public static double calcularImposto(double salario){
        double imposto = 0.10;
        salario -= salario*imposto;
        return salario;
    }
}
