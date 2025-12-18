// "Interface gráfica"

public class DigitalBank {
    public static void main(String[] args) {
        Conta conta = new Conta("1456.4846/848", 3000000000.0, "Fábio Kaio");

        conta.sacar(10000);
    }
}
