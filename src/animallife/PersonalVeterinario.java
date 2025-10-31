
package animallife;

public abstract class PersonalVeterinario implements IAtendible {
    
    protected String nombre;
    protected String id;
    protected String especialidad;
    
    public PersonalVeterinario(String nombre, String id, String especialidad){
        
        this.nombre = nombre;
        this.id = id;
        this.especialidad = especialidad;
     }

    public String getNombre() {
        return nombre;
    }

    public String getId() {
        return id;
    }

    public String getEspecialidad() {
        return especialidad;
    }
    
 }
