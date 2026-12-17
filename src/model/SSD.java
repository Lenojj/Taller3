package model;

/**
 * Representa una unidad de almacenamiento sólido (SSD).
 */
public class SSD extends Componente {
    private int capacidadGB;

    /**
     * Constructor de SSD.
     *
     * @param modelo      Modelo del almacenamiento.
     * @param marca       Marca del almacenamiento.
     * @param precio      Precio del almacenamiento.
     * @param consumoW    Consumo en Watts.
     * @param capacidadGB Capacidad de almacenamiento en GB.
     */
    public SSD(String modelo, String marca, int precio, int consumoW, int capacidadGB) {
        super(modelo, marca, precio, consumoW);
        this.capacidadGB = capacidadGB;
    }

    @Override
    public int calcularRendimiento() {
        return capacidadGB / 100;
    }

    @Override
    public String getDetalleAtributo() {
        return capacidadGB + " GB";
    }

    public int getCapacidadGB() {
        return capacidadGB;
    }
}
