
package animallife;

import java.time.LocalDate;


public class Cirugia extends ServicioVeterinario {
    private int duracionHoras;
    private int nivelComplejidad;

    public Cirugia(LocalDate fecha, Mascota mascota, PersonalVeterinario veterinario, int duracionHoras, int nivelComplejidad) {
        super(fecha, mascota, veterinario);
        this.duracionHoras = duracionHoras;
        this.nivelComplejidad = nivelComplejidad;
    }

    @Override
    public double calcularCosto() {
        double base = 75000;
        double incremento = 1.0;
        if (nivelComplejidad >= 10 && nivelComplejidad <= 50) incremento = 1.25;
        else if (nivelComplejidad > 50) incremento = 1.40;
        return base * incremento * duracionHoras;
    }

    @Override
    public String generarInforme() {
        return "Cirugía (" + nivelComplejidad + " de complejidad) - Mascota: " + mascota.getNombre() + " - Duración: " + duracionHoras + "h - Costo: $" + calcularCosto();
    }
}

