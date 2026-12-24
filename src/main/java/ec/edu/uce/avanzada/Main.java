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
        
        Pasaporte pass = this.pasaporteService.buscarPorId(3);
        System.out.println(pass.getNumero());
        System.out.println(pass.getFechaEmision());

        Cliente c1 = new Cliente();
        c1.setCedula("1717171717");
        c1.setNombre("Juan");
        

        Cliente c2 = new Cliente();
        c2.setCedula("1818181818");
        c2.setNombre("Kevin");
        
        Pedido p1 = new Pedido();
        p1.setFecha(LocalDate.now());
        p1.setNumero("151515");
        p1.setCliente(c2);

        Pedido p2 = new Pedido();
        p2.setFecha(LocalDate.now());
        p2.setNumero("151515");
        p2.setCliente(c1);

        List<Pedido> pedidos = new ArrayList<>();
        pedidos.add(p1);
        pedidos.add(p2);

        c1.setPedidos(pedidos);

        this.clienteService.insertar(c1);
        this.clienteService.insertar(c2);

        this.pedidoService.insertar(p1);
        this.pedidoService.insertar(p2);

        return 0;   
    }
}
