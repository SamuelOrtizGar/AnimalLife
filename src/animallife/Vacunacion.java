
package animallife;

import java.time.LocalDate;

public class Vacunacion extends ServicioVeterinario{
    
    private String tipoVacuna;
    private double valorVacuna;
    
    public Vacunacion(LocalDate fecha, Mascota mascota, PersonalVeterinario veterinario, String tipoVacuna, double valorVacuna){
        super(fecha, mascota, veterinario);
        
        this.tipoVacuna = tipoVacuna;
        this.valorVacuna = valorVacuna;
        
     }
    @Override
    public double calcularCosto(){
        return valorVacuna + 15000;
    }
    @Override
    public String generarInforme(){
        return "Vacunacion (" + tipoVacuna + ") - Mascota:" + mascota.getNombre() + " - Costo: $" + calcularCosto();
    }
}

