
package animallife;
    
import java.time.*;

public class Main {
    public static void main(String[] args) {
        ClinicaVeterinaria clinica = new ClinicaVeterinaria();

        Mascota m1 = new Mascota("Firulais", "Perro", 5, "Juan Pérez");
        Mascota m2 = new Mascota("Misu", "Gato", 3, "Ana Gómez");

        VeterinarioGeneral v1 = new VeterinarioGeneral("Dr. Torres", "V001");
        VeterinarioEspecialista v2 = new VeterinarioEspecialista("Dra. Rojas", "V002", "Cardiología");

        clinica.registrarMascota(m1);
        clinica.registrarMascota(m2);
        clinica.registrarVeterinario(v1);
        clinica.registrarVeterinario(v2);

        v1.atenderMascota(m1, "Consulta general por control.");
        v2.atenderMascota(m2, "Revisión cardiaca post cirugía.");

        ServicioVeterinario s1 = new ConsultaGeneral(LocalDate.now(), m1, v1);
        ServicioVeterinario s2 = new Vacunacion(LocalDate.now(), m2, v1, "Rabia", 40000);
        ServicioVeterinario s3 = new Cirugia(LocalDate.now(), m2, v2, 3, 60);

        clinica.registrarServicio(s1);
        clinica.registrarServicio(s2);
        clinica.registrarServicio(s3);

        System.out.println("Historial de " + m1.getNombre() + ":");
        v1.verHistorialMedicoMascota(m1);

        System.out.println("\nServicios registrados para " + m2.getNombre() + ":");
        clinica.mostrarHistorialServicios(m2);

        System.out.println("\nCosto total de servicios: $" + clinica.calcularTotalServicios());
    }
}

