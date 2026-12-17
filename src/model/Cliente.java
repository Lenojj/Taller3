package model;

import java.util.ArrayList;

/**
 * Representa un cliente de PC Norte y su lista de computadores armados.
 */
public class Cliente {
    private String nombre;
    private ArrayList<Computador> computadores;

    /**
     * Constructor de Cliente.
     *
     * @param nombre Nombre único del cliente.
     */
    public Cliente(String nombre) {
        this.nombre = nombre;
        this.computadores = new ArrayList<>();
    }

    /**
     * Agrega un computador armado a la colección del cliente.
     *
     * @param pc Computador a registrar.
     */
    public void agregarComputador(Computador pc) {
        computadores.add(pc);
    }

    /**
     * Verifica si el cliente ya tiene registrado un PC con el nombre dado.
     *
     * @param nombrePc Nombre a consultar.
     * @return true si ya existe, false en caso contrario.
     */
    public boolean tieneComputador(String nombrePc) {
        for (Computador pc : computadores) {
            if (pc.getNombre().equalsIgnoreCase(nombrePc.trim())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Serializa la línea completa del cliente para guardarla en clientes.csv.
     *
     * @return Línea en formato Nombre,PC1:...|...;PC2:...|...
     */
    public String toCSVLine() {
        StringBuilder sb = new StringBuilder();
        sb.append(nombre).append(",");
        for (int i = 0; i < computadores.size(); i++) {
            sb.append(computadores.get(i).toCSVFormat());
            if (i < computadores.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Computador> getComputadores() {
        return computadores;
    }
}
