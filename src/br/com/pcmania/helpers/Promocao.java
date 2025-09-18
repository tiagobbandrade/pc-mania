package br.com.pcmania.helpers;

import br.com.pcmania.computador.Computador;
import br.com.pcmania.hardware.HardwareBasico;
import br.com.pcmania.memoria_usb.MemoriaUSB;

public class Promocao {

    public static Computador escolherPromocao(int opcao) {
        Computador computador = null;
        int MATRICULA = 2104;
        switch (opcao) {
            case 1:
                computador = new Computador("Apple", MATRICULA, "macOS Sequoia", 64);
                computador.addHardware(new HardwareBasico("Pentium Core i3", 2200));
                computador.addHardware(new HardwareBasico("Memoria RAM", 8));
                computador.addHardware(new HardwareBasico("HD", 500));
                computador.addMemoriaUSB(new MemoriaUSB("Pen Drive", 16));
                break;
            case 2:
                computador = new Computador("Samsung", MATRICULA + 1234, "Windows 8", 64);
                computador.addHardware(new HardwareBasico("Pentium Core i5", 3370));
                computador.addHardware(new HardwareBasico("Memoria RAM", 16));
                computador.addHardware(new HardwareBasico("HD", 1000));
                computador.addMemoriaUSB(new MemoriaUSB("Pen Drive", 32));
                break;
                case 3:
                    computador = new Computador("Dell", MATRICULA + 5678, "Windows 10", 64);
                    computador.addHardware(new HardwareBasico("Pentium Core i7", 4500));
                    computador.addHardware(new HardwareBasico("Memoria RAM", 32));
                    computador.addHardware(new HardwareBasico("HD", 2000));
                    computador.addMemoriaUSB(new MemoriaUSB("HD Externo", 1000));
                    break;
        }

        return computador;
    }
}
