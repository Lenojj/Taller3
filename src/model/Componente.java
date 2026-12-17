package model;

/**
 * Clase abstracta base que representa un componente genérico de computador.
 */
public abstract class Componente {
    protected String modelo;
    protected String marca;
    protected int precio;
    protected int consumoW;

    /**
     * Constructor base para cualquier componente.
     *
     * @param modelo   Nombre del modelo del componente.
     * @param marca    Fabricante del componente.
     * @param precio   Precio en pesos chilenos.
     * @param consumoW Consumo energético en Watts.
     */
    public Componente(String modelo, String marca, int precio, int consumoW) {
        this.modelo = modelo;
        this.marca = marca;
        this.precio = precio;
        this.consumoW = consumoW;
    }

    /**
     * Calcula el aporte al rendimiento del equipo según el tipo de componente.
     *
     * @return Puntos de rendimiento aportados.
     */
    public abstract int calcularRendimiento();

    /**
     * Retorna una cadena descriptiva del atributo específico del componente.
     *
     * @return Texto formateado con la característica propia.
     */
    public abstract String getDetalleAtributo();

    public String getModelo() {
        return modelo;
    }

    public String getMarca() {
        return marca;
    }

    public int getPrecio() {
        return precio;
    }

    public int getConsumoW() {
        return consumoW;
    }
}
