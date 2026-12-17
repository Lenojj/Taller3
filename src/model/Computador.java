package model;

/**
 * Representa un computador armado a medida.
 * Es inmutable una vez construido y se instancia únicamente mediante su Builder.
 */
public class Computador {
    private static final int COSTO_ARMADO = 15000;

    private final String nombre;
    private final CPU cpu;
    private final RAM ram;
    private final GPU gpu; // Opcional (puede ser null)
    private final SSD ssd; // Opcional (puede ser null)

    /**
     * Constructor privado invocado exclusivamente por ComputadorBuilder.
     */
    private Computador(ComputadorBuilder builder) {
        this.nombre = builder.nombre;
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.gpu = builder.gpu;
        this.ssd = builder.ssd;
    }

    /**
     * Calcula el precio total sumando los componentes y el costo fijo de armado.
     *
     * @return Precio final del computador.
     */
    public int calcularPrecioFinal() {
        int total = cpu.getPrecio() + ram.getPrecio() + COSTO_ARMADO;
        if (gpu != null) {
            total += gpu.getPrecio();
        }
        if (ssd != null) {
            total += ssd.getPrecio();
        }
        return total;
    }

    /**
     * Calcula el consumo energético total en Watts.
     *
     * @return Consumo total en Watts.
     */
    public int calcularConsumoTotal() {
        int consumo = cpu.getConsumoW() + ram.getConsumoW();
        if (gpu != null) {
            consumo += gpu.getConsumoW();
        }
        if (ssd != null) {
            consumo += ssd.getConsumoW();
        }
        return consumo;
    }

    /**
     * Calcula la potencia recomendada de la fuente de poder:
     * consumo total * 1.3 redondeado al múltiplo de 50 superior.
     *
     * @return Potencia recomendada en Watts.
     */
    public int calcularFuenteRecomendada() {
        double requerido = calcularConsumoTotal() * 1.3;
        return (int) (Math.ceil(requerido / 50.0) * 50);
    }

    /**
     * Suma el aporte al rendimiento de cada componente instalado (polimorfismo).
     *
     * @return Puntaje total de rendimiento.
     */
    public int calcularRendimientoTotal() {
        int rendimiento = cpu.calcularRendimiento() + ram.calcularRendimiento();
        if (gpu != null) {
            rendimiento += gpu.calcularRendimiento();
        }
        if (ssd != null) {
            rendimiento += ssd.calcularRendimiento();
        }
        return rendimiento;
    }

    /**
     * Determina la categoría del equipo según presencia de GPU y rendimiento.
     *
     * @return "Oficina", "Gamer" o "Workstation".
     */
    public String determinarCategoria() {
        int rendimiento = calcularRendimientoTotal();
        if (gpu == null || rendimiento < 150) {
            return "Oficina";
        } else if (rendimiento <= 299) {
            return "Gamer";
        } else {
            return "Workstation";
        }
    }

    /**
     * Serializa el computador en el formato requerido por clientes.csv:
     * NombrePC:CPU|RAM|GPU|SSD
     *
     * @return Cadena formateada para persistencia.
     */
    public String toCSVFormat() {
        String modeloGpu = (gpu != null) ? gpu.getModelo() : "";
        String modeloSsd = (ssd != null) ? ssd.getModelo() : "";
        return nombre + ":" + cpu.getModelo() + "|" + ram.getModelo() + "|" + modeloGpu + "|" + modeloSsd;
    }

    public String getNombre() {
        return nombre;
    }

    public CPU getCpu() {
        return cpu;
    }

    public RAM getRam() {
        return ram;
    }

    public GPU getGpu() {
        return gpu;
    }

    public SSD getSsd() {
        return ssd;
    }

    /**
     * Clase Builder para construir un Computador paso a paso validando sus partes.
     */
    public static class ComputadorBuilder {
        private final String nombre;
        private final CPU cpu;
        private final RAM ram;
        private GPU gpu;
        private SSD ssd;

        /**
         * Inicializa el Builder con los elementos obligatorios.
         *
         * @param nombre Nombre identificador del PC.
         * @param cpu    Procesador obligatorio.
         * @param ram    Memoria RAM obligatoria.
         */
        public ComputadorBuilder(String nombre, CPU cpu, RAM ram) {
            this.nombre = nombre;
            this.cpu = cpu;
            this.ram = ram;
        }

        /**
         * Asigna una tarjeta gráfica opcional.
         *
         * @param gpu Tarjeta gráfica (puede ser null).
         * @return El mismo builder para encadenamiento.
         */
        public ComputadorBuilder setGpu(GPU gpu) {
            this.gpu = gpu;
            return this;
        }

        /**
         * Asigna una unidad de almacenamiento opcional.
         *
         * @param ssd Unidad SSD (puede ser null).
         * @return El mismo builder para encadenamiento.
         */
        public ComputadorBuilder setSsd(SSD ssd) {
            this.ssd = ssd;
            return this;
        }

        /**
         * Valida que los campos obligatorios existan y construye el Computador.
         *
         * @return Instancia inmutable de Computador.
         */
        public Computador build() {
            if (nombre == null || nombre.trim().isEmpty()) {
                throw new IllegalStateException("El computador debe tener un nombre válido.");
            }
            if (cpu == null || ram == null) {
                throw new IllegalStateException("El computador requiere obligatoriamente CPU y RAM.");
            }
            return new Computador(this);
        }
    }
}
