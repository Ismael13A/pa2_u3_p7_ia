package ec.edu.uce.avanzada;

import java.time.LocalDate;

import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.model.Persona;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {
    @Inject
    private PersonaService personaService;
    @Inject
    private PasaporteService pasaporteService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.err.println("Iniciando aplicacion");
        
        //Insertar una persona sin pasaporte
        /* 
        Persona p1 = new Persona();
        p1.setNombre("Juan");
        p1.setCedula("1726576828");
        this.personaService.insertar(p1);
        */

        //Insertar una persona con su pasaporte
        /*
        Persona p2 = new Persona();
        p2.setNombre("Daniel");
        p2.setCedula("1726576828");
        //this.personaService.insertar(p2); // comento pero tengo que generar un desencadenamiento en cascada
        
        Pasaporte pas2 = new Pasaporte();
        pas2.setFechaEmision(LocalDate.now());
        pas2.setNumero("asdasdasd1as7dasd");
        pas2.setPersona(p2);
        this.pasaporteService.insertar(pas2);

        System.out.println(pas2.toString());
         */

        Persona persona = this.personaService.buscarPorId(1);
        Pasaporte pasaporte = this.pasaporteService.buscarPorId(3);
        System.out.println(persona);
        System.out.println(pasaporte);
        return 0;   
    }
}
