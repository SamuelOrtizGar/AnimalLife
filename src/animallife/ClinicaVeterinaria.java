
package animallife;

import java.util.*;

public class ClinicaVeterinaria {
    private List<Mascota> mascotas;
    private List<PersonalVeterinario> veterinarios;
    private List<ServicioVeterinario> servicios;
    private Map<Mascota, List<ServicioVeterinario>> historialServicios;

    public ClinicaVeterinaria() {
        mascotas = new ArrayList<>();
        veterinarios = new ArrayList<>();
        servicios = new ArrayList<>();
        historialServicios = new HashMap<>();
    }

    public void registrarMascota(Mascota m) { mascotas.add(m); }
    public void registrarVeterinario(PersonalVeterinario v) { veterinarios.add(v); }
    public void registrarServicio(ServicioVeterinario s) {
        servicios.add(s);
        historialServicios.computeIfAbsent(s.getMascota(), k -> new ArrayList<>()).add(s);
    }

    public void mostrarHistorialServicios(Mascota m) {
        if (historialServicios.containsKey(m)) {
            for (ServicioVeterinario s : historialServicios.get(m))
                System.out.println(s.generarInforme());
        } else System.out.println("Sin servicios registrados para esta mascota.");
    }

    public double calcularTotalServicios() {
        return servicios.stream().mapToDouble(ServicioVeterinario::calcularCosto).sum();
    }
}
