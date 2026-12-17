package model;

/**
 * Representa una memoria RAM.
 */
public class RAM extends Componente {
    private int capacidadGB;

    /**
     * Constructor de RAM.
     *
     * @param modelo      Modelo de la memoria.
     * @param marca       Marca de la memoria.
     * @param precio      Precio de la memoria.
     * @param consumoW    Consumo en Watts.
     * @param capacidadGB Capacidad de memoria en GB.
     */
    public RAM(String modelo, String marca, int precio, int consumoW, int capacidadGB) {
        super(modelo, marca, precio, consumoW);
        this.capacidadGB = capacidadGB;
    }

    @Override
    public int calcularRendimiento() {
        return capacidadGB * 2;
    }

    @Override
    public String getDetalleAtributo() {
        return capacidadGB + " GB";
    }

    public int getCapacidadGB() {
        return capacidadGB;
    }
}
