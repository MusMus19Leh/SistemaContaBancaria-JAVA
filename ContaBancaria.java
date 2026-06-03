import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<ContaBancaria> contas = new ArrayList<>();
        contas.add(new ContaCorrente("123", "Joao"));
        for (ContaBancaria c : contas) {
            System.out.println("Rendimento: " + c.calcularRendimento());
        }
        try {
            contas.get(0).bloquear();
            contas.get(0).depositar(100);
        } catch (OperacaoInvalidaException e) {
            System.err.println("Erro capturado: " + e.getMessage());
        }
    }
}
