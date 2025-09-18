package br.com.pcmania.cliente;

import br.com.pcmania.computador.Computador;

public class Cliente {

private String name;
private String cpf;
private Computador[] computadores;

    public Cliente(String name, String cpf) {
        this.name = name;
        this.cpf = cpf;
        this.computadores = new Computador[10];
    }

    public Computador[] getComputadores() {
        return computadores;
    }

    public void addComputador(Computador computador) {
        for (int i = 0; i < computadores.length; i++) {
            if (computadores[i] == null) {
                computadores[i] = computador;
                break;
            }
        }
    }

    public float calculaTotalCompra() {
        float totalCompra = 0;
        for(Computador computador : computadores) {
            if(computador != null) {
                totalCompra += computador.getPreco();
            }
        }
        return totalCompra;
    }
    
    public String getNome() {
        return name;
    }
    
    public String getCpf() {
        return cpf;
    }
}
