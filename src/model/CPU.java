package model;
/**
 * Representa un procesador (CPU).
 */
public class CPU extends Componente {
    private int nucleos;

    /**
     * Constructor de CPU.
     *
     * @param modelo   Modelo del procesador.
     * @param marca    Marca del procesador.
     * @param precio   Precio del procesador.
     * @param consumoW Consumo en Watts.
     * @param nucleos  Cantidad de núcleos físicos.
     */
    public CPU(String modelo, String marca, int precio, int consumoW, int nucleos) {
        super(modelo, marca, precio, consumoW);
        this.nucleos = nucleos;
    }

    @Override
    public int calcularRendimiento() {
        return nucleos * 10;
    }

    @Override
    public String getDetalleAtributo() {
        return nucleos + " núcleos";
    }

    public int getNucleos() {
        return nucleos;
    }
}
