
package animallife;

public class VeterinarioGeneral extends PersonalVeterinario{
    
    public VeterinarioGeneral(String nombre, String id){
        super(nombre, id, "General");
     }
    @Override
    public void atenderMascota(Mascota m, String observacion){
        m.getHistorialMedico().add("Atendido por" + nombre + "(" + especialidad + "):" + observacion);
     }
    
    @Override
    public void verHistorialMedicoMascota(Mascota m){
        for(String h : m.getHistorialMedico())
            System.out.println(h);
    }
 }
