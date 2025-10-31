
package animallife;

import java.time.LocalDate;

public abstract class ServicioVeterinario {
    protected LocalDate fecha;
    protected Mascota mascota;
    protected PersonalVeterinario veterinario;
    
    public ServicioVeterinario(LocalDate fecha, Mascota mascota, PersonalVeterinario veterinario){
        
        this.fecha = fecha;
        this.mascota = mascota;
        this.veterinario = veterinario;
        
     }
    public abstract double calcularCosto();
    public abstract String generarInforme();

    public LocalDate getFecha() {
        return fecha;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public PersonalVeterinario getVeterinario() {
        return veterinario;
    }
    
    
 }
