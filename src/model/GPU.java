package model;

/**
 * Representa una tarjeta gráfica dedicada (GPU).
 */
public class GPU extends Componente {
    private int vramGB;

    /**
     * Constructor de GPU.
     *
     * @param modelo   Modelo de la tarjeta gráfica.
     * @param marca    Marca de la tarjeta gráfica.
     * @param precio   Precio de la tarjeta gráfica.
     * @param consumoW Consumo en Watts.
     * @param vramGB   Memoria de video en GB.
     */
    public GPU(String modelo, String marca, int precio, int consumoW, int vramGB) {
        super(modelo, marca, precio, consumoW);
        this.vramGB = vramGB;
    }

    @Override
    public int calcularRendimiento() {
        return vramGB * 15;
    }

    @Override
    public String getDetalleAtributo() {
        return vramGB + " GB VRAM";
    }

    public int getVramGB() {
        return vramGB;
    }
}
