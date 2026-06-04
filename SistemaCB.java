public abstract class SistemaCB implements Bloqueavel {
    protected String numero;
    protected String titular;
    protected double saldo;
    private boolean ativa = true; // Conta começa ativa

    public SistemaCB(String numero, String titular) {
        if (titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("Titular não pode ser vazio!");
        }
        this.numero = numero;
        this.titular = titular;
    }
    public abstract double calcularRendimento();

    public void depositar(double valor) throws OperacaoInvalidaException {
        if (!isAtiva()) throw new OperacaoInvalidaException("Conta bloqueada!");
        if (valor <= 0) throw new IllegalArgumentException("Valor inválido!");
        this.saldo += valor;
    }

    @Override public void bloquear() { this.ativa = false; }
    @Override public void desbloquear() { this.ativa = true; }
    @Override public boolean isAtiva() { return ativa; }
}

