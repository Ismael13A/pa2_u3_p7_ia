package ec.edu.uce.avanzada;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.avanzada.application.CedulaService;
import ec.edu.uce.avanzada.application.ClienteService;
import ec.edu.uce.avanzada.application.PapeletaVotacionService;
import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PedidoService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Cedula;
import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.model.PapeletaVotacion;
import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.model.Pedido;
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

    @Inject
    private PedidoService pedidoService;
    @Inject
    private ClienteService clienteService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.err.println("Iniciando aplicacion");
        
       Cliente cl1 = new Cliente();
        cl1.setCedula("4886156978");
        cl1.setNombre("Juan");

        Cliente cl2 = new Cliente();
        cl2.setCedula("4886452338");
        cl2.setNombre("Mateo");

        Pedido ped1 = new Pedido();
        ped1.setFecha(LocalDate.now());
        ped1.setNumero("Pe-001");
        ped1.setCliente(cl1);

        Pedido ped2 = new Pedido();
        ped2.setFecha(LocalDate.now());
        ped2.setNumero("Pe-002");
        ped2.setCliente(cl1);

        List<Pedido> pedidos = new ArrayList<>();
        pedidos.add(ped1);
        pedidos.add(ped2);

        cl1.setPedidos(pedidos);
    

        this.clienteService.insertar(cl1);
        this.clienteService.insertar(cl2);

        return 0;   
    }
}
