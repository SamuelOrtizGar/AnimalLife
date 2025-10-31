
package animallife;

import java.util.ArrayList;
import java.util.List;

public class Mascota {
   
    private String nombre;
    private String especie;
    private int edad;
    private String propietario;
    private List<String> historialMedico;
    
    public Mascota(String nombre, String especie, int edad, String propietario){
        
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.propietario = propietario;
        this.historialMedico = new ArrayList<>();
        
     }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public int getEdad() {
        return edad;
    }

    public String getPropietario() {
        return propietario;
    }

    public List<String> getHistorialMedico() {
        return historialMedico;
    }
      
 }
