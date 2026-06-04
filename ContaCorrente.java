package com.mycompany.contabancaia;
public class ContaCorrente extends SistemaCB implements Tributavel{
       public ContaCorrente(String numero, String titular) {
        super(numero, titular);
    }
    @Override
    public double calcularRendimento() {
        return 0.0; 
    }
    @Override
    public double calcularImposto() {
        return 0.0038; 
    }
}
