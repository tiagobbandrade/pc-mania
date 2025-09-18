package br.com.pcmania.computador;

import br.com.pcmania.hardware.HardwareBasico;
import br.com.pcmania.memoria_usb.MemoriaUSB;
import br.com.pcmania.sistema_operacional.SistemaOperacional;

public class Computador {

    private String marca;
    private float preco;
    private MemoriaUSB memoria;
    private HardwareBasico[] hardware;
    private SistemaOperacional sistema;

    public Computador(String marca, float preco, String nomeSO, int tipoSO) {
        this.marca = marca;
        this.preco = preco;
        this.hardware = new HardwareBasico[3];
        this.sistema = new SistemaOperacional(nomeSO, tipoSO);
    }

    public void addMemoriaUSB(MemoriaUSB musb) {
        this.memoria = musb;
    }

    public void addHardware(HardwareBasico hardware) {
        for(int i = 0; i < this.hardware.length; i++){
            if(this.hardware[i] == null){
                this.hardware[i] = hardware;
                break;
            }
        }
    }

    public void mostraPCConfigs(){
        System.out.println();
        System.out.println("Informacoes do PC: " + this.marca);
        System.out.println("Preco: " + this.preco);

        if(memoria != null){
            System.out.println("Memoria: " + memoria.getNome() + " " + memoria.getCapacidade());
        }

        System.out.println("Sistema: ");
        System.out.println("- Nome: " + sistema.getNome());
        System.out.println("- Tipo: " + sistema.getTipo());

        System.out.println("Hardware: ");
        for(HardwareBasico hw : hardware) {
            System.out.println("- " + hw.getNome() + " " + hw.getCapacidade());
        }
        System.out.println();
    }

    public float getPreco() {
        return preco;
    }
}
