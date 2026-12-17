package model;

/**
 * Fábrica centralizada (Patrón Factory) encargada de instanciar componentes
 * según su tipo.
 */
public class ComponenteFactory {

    /**
     * Crea e instancia la subclase adecuada de Componente.
     *
     * @param tipo          Tipo de componente ("CPU", "GPU", "RAM", "SSD").
     * @param modelo        Modelo del componente.
     * @param marca         Marca del componente.
     * @param precio        Precio en pesos chilenos.
     * @param consumoW      Consumo en Watts.
     * @param atributoExtra Valor numérico propio (núcleos, VRAM o capacidad).
     * @return Instancia concreta de Componente, o null si el tipo es desconocido.
     */
    public static Componente crearComponente(String tipo, String modelo, String marca,
                                             int precio, int consumoW, int atributoExtra) {
        switch (tipo.trim().toUpperCase()) {
            case "CPU":
                return new CPU(modelo, marca, precio, consumoW, atributoExtra);
            case "GPU":
                return new GPU(modelo, marca, precio, consumoW, atributoExtra);
            case "RAM":
                return new RAM(modelo, marca, precio, consumoW, atributoExtra);
            case "SSD":
                return new SSD(modelo, marca, precio, consumoW, atributoExtra);
            default:
                return null;
        }
    }
}
