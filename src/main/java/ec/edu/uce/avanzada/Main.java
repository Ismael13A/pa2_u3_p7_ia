package ec.edu.uce.avanzada;

import java.time.LocalDate;

import ec.edu.uce.avanzada.application.CedulaService;
import ec.edu.uce.avanzada.application.PapeletaVotacionService;
import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Cedula;
import ec.edu.uce.avanzada.domain.model.PapeletaVotacion;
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
    @Inject
    private CedulaService cedulaService;
    @Inject
    private PapeletaVotacionService papeletaVotacionService;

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
        

        Persona persona = this.personaService.buscarPorId(1);
        Pasaporte pasaporte = this.pasaporteService.buscarPorId(3);
        System.out.println(persona);
        System.out.println(pasaporte);
        */

        Cedula c1 = new Cedula();
        c1.setApellido("Caranqui");
        c1.setNombre("Juan");
        c1.setNumeroCedula("1717171717");
        //this.cedulaService.insertar(c1);

        PapeletaVotacion p1= new PapeletaVotacion();
        p1.setCanton("Pedro Moncayo");
        p1.setCedula(c1);
        p1.setNumeroCertificado("6458585");
        p1.setProvincia("Pichincha");
        this.papeletaVotacionService.insertar(p1);

        Cedula cedula = this.cedulaService.buscarPorId(1);
        System.out.println(cedula);
        PapeletaVotacion papeletaVotacion= this.papeletaVotacionService.buscarPorId(1);
        System.out.println(papeletaVotacion);


        return 0;   
    }
}
