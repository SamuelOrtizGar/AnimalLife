
package animallife;

public class VeterinarioEspecialista extends PersonalVeterinario {
    public VeterinarioEspecialista(String nombre, String id, String especialidad){
        super(nombre, id, especialidad);
    }
    
    @Override
    public void atenderMascota(Mascota m, String observacion){
        m.getHistorialMedico().add("Atendido por:" + nombre + "(" + especialidad + ")" + observacion);
    }
    @Override
    public void verHistorialMedicoMascota(Mascota m){
        for(String h: m.getHistorialMedico())
            System.out.println(h);
    }
}
