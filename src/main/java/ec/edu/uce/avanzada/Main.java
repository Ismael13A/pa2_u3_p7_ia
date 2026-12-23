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
        
        Pasaporte pass = this.pasaporteService.buscarPorId(3);
        System.out.println(pass.getNumero());
        System.out.println(pass.getFechaEmision());

        return 0;   
    }
}
