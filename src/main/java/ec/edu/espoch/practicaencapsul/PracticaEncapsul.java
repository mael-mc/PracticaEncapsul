
package ec.edu.espoch.practicaencapsul;

import ec.edu.espoch.practicaencapsul.clases.Personas;

public class PracticaEncapsul {

    public static void main(String[] args) {
        Personas personaUno = new Personas(" 220033"," Juan"," Moreno");
        System.out.println(personaUno.toString());
        
        personaUno.setNombre("Luis");
        System.out.println(personaUno.toString());
        
        personaUno.setApellido("Castro");
        System.out.println(personaUno.toString());
        
        personaUno.setCedula("110033");
        System.out.println(personaUno.toString());
        
        System.out.println("Nombre: "+ personaUno.getNombre());
        System.out.println("apellido: "+personaUno.getApellido());
        System.out.println("cedula: "+personaUno.getCedula());
    }
}
