
import model.*;

import java.util.ArrayList;

/**
 * Implementación simplificada del sistema cotizador PC Norte.
 */
public class SistemaPCNorteImpl implements SistemaPCNorte {
    private ArrayList<Componente> catalogo = new ArrayList<>();
    private ArrayList<Cliente> clientes = new ArrayList<>();
    private Cliente clienteActual;

    @Override
    public void cargarDatos() {
        cargarComponentes();
        cargarClientes();
    }

    /**
     * Lee componentes.csv y usa ComponenteFactory para crear cada pieza.
     */
    private void cargarComponentes() {
        In archivo = new In("componentes.csv");
        while (archivo.hasNextLine()) {
            String linea = archivo.readLine().trim();
            if (linea.isEmpty()) continue;

            String[] p = linea.split(",");
            Componente comp = ComponenteFactory.crearComponente(
                    p[0].trim(),
                    p[1].trim(),
                    p[2].trim(),
                    Integer.parseInt(p[3].trim()),
                    Integer.parseInt(p[4].trim()),
                    Integer.parseInt(p[5].trim())
            );
            if (comp != null) {
                catalogo.add(comp);
            }
        }
        archivo.close();
    }

    /**
     * Lee clientes.csv y carga cada cliente con sus computadores.
     */
    private void cargarClientes() {
        In archivo = new In("clientes.csv");
        while (archivo.hasNextLine()) {
            String linea = archivo.readLine().trim();
            if (linea.isEmpty()) continue;

            String[] datos = linea.split(",", 2);
            Cliente cliente = new Cliente(datos[0].trim());

            if (datos.length > 1 && !datos[1].trim().isEmpty()) {
                String[] pcs = datos[1].split(";");
                for (String pcTexto : pcs) {
                    if (pcTexto.trim().isEmpty()) continue;

                    String[] partesPc = pcTexto.split(":", 2);
                    String nombrePc = partesPc[0].trim();
                    String[] modelos = partesPc[1].split("\\|", -1);

                    CPU cpu = (CPU) buscarComponente(modelos[0].trim());
                    RAM ram = (RAM) buscarComponente(modelos[1].trim());
                    GPU gpu = null;
                    SSD ssd = null;

                    if (modelos.length > 2 && !modelos[2].trim().isEmpty()) {
                        gpu = (GPU) buscarComponente(modelos[2].trim());
                    }
                    if (modelos.length > 3 && !modelos[3].trim().isEmpty()) {
                        ssd = (SSD) buscarComponente(modelos[3].trim());
                    }

                    Computador pc = new Computador.ComputadorBuilder(nombrePc, cpu, ram)
                            .setGpu(gpu)
                            .setSsd(ssd)
                            .build();
                    cliente.agregarComputador(pc);
                }
            }
            clientes.add(cliente);
        }
        archivo.close();
    }

    private Componente buscarComponente(String modelo) {
        for (Componente c : catalogo) {
            if (c.getModelo().equalsIgnoreCase(modelo)) {
                return c;
            }
        }
        return null;
    }

    private Cliente buscarCliente(String nombre) {
        for (Cliente c : clientes) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        return null;
    }

    @Override
    public void iniciarSesion() {
        while (clienteActual == null) {
            StdOut.println("=== PC Norte ===");
            StdOut.println("Por favor, identifíquese");
            StdOut.print("Nombre del Cliente: ");
            String nombre = StdIn.readLine().trim();

            Cliente encontrado = buscarCliente(nombre);
            if (encontrado != null) {
                clienteActual = encontrado;
            } else {
                StdOut.println("No se encontró al cliente!");
                StdOut.println("[1] Registrar nuevo cliente");
                StdOut.println("[2] Intentar de nuevo");
                StdOut.println("[3] Salir");
                int opcion = Integer.parseInt(StdIn.readLine().trim());

                if (opcion == 1) {
                    clienteActual = new Cliente(nombre);
                    clientes.add(clienteActual);
                } else if (opcion == 3) {
                    System.exit(0);
                }
            }
        }
    }

    @Override
    public void ejecutarMenu() {
        int opcion = 0;
        while (opcion != 4) {
            StdOut.println("\n=== Menú Principal ===");
            StdOut.println("[1] Consultar cliente");
            StdOut.println("[2] Cotizar PC");
            StdOut.println("[3] Armar nuevo PC");
            StdOut.println("[4] Guardar y salir");
            StdOut.print("Opción: ");
            opcion = Integer.parseInt(StdIn.readLine().trim());

            if (opcion == 1) {
                consultarCliente();
            } else if (opcion == 2) {
                cotizarPC();
            } else if (opcion == 3) {
                armarNuevoPC();
            } else if (opcion == 4) {
                guardarDatos();
                StdOut.println("Datos guardados. ¡Hasta pronto!");
            } else {
                StdOut.println("Opción no válida.");
            }
        }
    }

    /**
     * Muestra el cliente actual y la lista de sus computadores.
     */
    private void consultarCliente() {
        StdOut.println("\n=== Consultar Cliente ===");
        StdOut.println("Cliente: " + clienteActual.getNombre());

        ArrayList<Computador> pcs = clienteActual.getComputadores();
        if (pcs.isEmpty()) {
            StdOut.println("No tiene computadores registrados.");
            return;
        }

        for (int i = 0; i < pcs.size(); i++) {
            Computador pc = pcs.get(i);
            StdOut.println("[" + (i + 1) + "] " + pc.getNombre());
            StdOut.println("  CPU: " + pc.getCpu().getModelo() + " (" + pc.getCpu().getDetalleAtributo() + ")");
            StdOut.println("  RAM: " + pc.getRam().getModelo() + " (" + pc.getRam().getDetalleAtributo() + ")");

            if (pc.getGpu() != null) {
                StdOut.println("  GPU: " + pc.getGpu().getModelo() + " (" + pc.getGpu().getDetalleAtributo() + ")");
            } else {
                StdOut.println("  GPU: (sin tarjeta gráfica)");
            }

            if (pc.getSsd() != null) {
                StdOut.println("  SSD: " + pc.getSsd().getModelo() + " (" + pc.getSsd().getDetalleAtributo() + ")");
            } else {
                StdOut.println("  SSD: (sin almacenamiento)");
            }
        }
    }

    /**
     * Permite seleccionar un PC del cliente y muestra su cotización.
     */
    private void cotizarPC() {
        ArrayList<Computador> pcs = clienteActual.getComputadores();
        if (pcs.isEmpty()) {
            StdOut.println("\nNo tienes computadores para cotizar.");
            return;
        }

        StdOut.println("\n=== Cotizar PC ===");
        for (int i = 0; i < pcs.size(); i++) {
            StdOut.println("[" + (i + 1) + "] " + pcs.get(i).getNombre());
        }
        StdOut.print("Selecciona un PC: ");
        int indice = Integer.parseInt(StdIn.readLine().trim()) - 1;

        Computador pc = pcs.get(indice);
        StdOut.println("\n=== Cotización: " + pc.getNombre() + " ===");
        mostrarLinea("CPU", pc.getCpu());
        mostrarLinea("RAM", pc.getRam());
        if (pc.getGpu() != null) mostrarLinea("GPU", pc.getGpu());
        if (pc.getSsd() != null) mostrarLinea("SSD", pc.getSsd());
        StdOut.println("Armado             $" + 15000);
        StdOut.println("Precio final       : $" + pc.calcularPrecioFinal());
        StdOut.println("Consumo total      : " + pc.calcularConsumoTotal() + " W");
        StdOut.println("Fuente recomendada : " + pc.calcularFuenteRecomendada() + " W");
        StdOut.println("Rendimiento        : " + pc.calcularRendimientoTotal() + " pts");
        StdOut.println("Categoría          : " + pc.determinarCategoria());
    }

    private void mostrarLinea(String tipo, Componente c) {
        StdOut.println(tipo + " " + c.getModelo() + "  $" + c.getPrecio() + "  "
                + c.getConsumoW() + " W  " + c.calcularRendimiento() + " pts");
    }

    /**
     * Permite armar un nuevo PC eligiendo componentes del catálogo.
     */
    private void armarNuevoPC() {
        StdOut.println("\n== Armar Nuevo PC ==");
        StdOut.print(">Nombre: ");
        String nombrePc = StdIn.readLine().trim();

        if (clienteActual.tieneComputador(nombrePc)) {
            StdOut.println("Ya tienes un PC con ese nombre.");
            return;
        }

        // Separamos el catálogo en listas simples según tipo
        ArrayList<Componente> cpus = new ArrayList<>();
        ArrayList<Componente> rams = new ArrayList<>();
        ArrayList<Componente> gpus = new ArrayList<>();
        ArrayList<Componente> ssds = new ArrayList<>();

        for (Componente c : catalogo) {
            if (c instanceof CPU) cpus.add(c);
            else if (c instanceof RAM) rams.add(c);
            else if (c instanceof GPU) gpus.add(c);
            else if (c instanceof SSD) ssds.add(c);
        }

        CPU cpu = (CPU) elegirComponente("Seleccione un procesador:", cpus, false);
        RAM ram = (RAM) elegirComponente("Seleccione una memoria RAM:", rams, false);
        GPU gpu = (GPU) elegirComponente("Seleccione una tarjeta gráfica (0 para omitir):", gpus, true);
        SSD ssd = (SSD) elegirComponente("Seleccione un almacenamiento (0 para omitir):", ssds, true);

        Computador nuevoPc = new Computador.ComputadorBuilder(nombrePc, cpu, ram)
                .setGpu(gpu)
                .setSsd(ssd)
                .build();

        clienteActual.agregarComputador(nuevoPc);
        StdOut.println("PC armado con éxito");
    }

    /**
     * Método único para elegir un componente de una lista (obligatorio u opcional).
     */
    private Componente elegirComponente(String mensaje, ArrayList<Componente> lista, boolean opcional) {
        StdOut.println(mensaje);
        for (int i = 0; i < lista.size(); i++) {
            StdOut.println("[" + (i + 1) + "] " + lista.get(i).getModelo());
        }
        StdOut.print(">Opción: ");
        int opcion = Integer.parseInt(StdIn.readLine().trim());

        if (opcional && opcion == 0) {
            return null;
        }
        return lista.get(opcion - 1);
    }

    @Override
    public void guardarDatos() {
        Out archivo = new Out("clientes.csv");
        for (Cliente c : clientes) {
            archivo.println(c.toCSVLine());
        }
        archivo.close();
    }
}
