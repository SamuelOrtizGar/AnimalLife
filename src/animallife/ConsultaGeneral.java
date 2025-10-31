
package animallife;

import java.time.LocalDate;

public class ConsultaGeneral extends ServicioVeterinario {
    public ConsultaGeneral(LocalDate fecha, Mascota mascota, PersonalVeterinario veterinario){
        super(fecha, mascota, veterinario);
    }
    @Override
    public double calcularCosto(){
        return 50000;
    }
    
    @Override
    public String generarInforme(){
        return "Consulta general - Mascota: " + mascota.getNombre() + " - Veterinario: " + veterinario.getNombre() + " - Costo: $" + calcularCosto();
     }
 }
