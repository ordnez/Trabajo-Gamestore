package com.gamestore.gamestoreApi.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.gamestore.gamestoreApi.entities.*;
import com.gamestore.gamestoreApi.repositories.*;

import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {

    private final TipoDescuentoRepository tipoDescuentoRepository;
    private final MembresiaRepository membresiaRepository;
    private final SedeRepository sedeRepository;
    private final ReservaRepository reservaRepository;
    private final ClienteRepository clienteRepository;
    private final EmpleadoRepository empleadoRepository;
    private final VideoJuegoRepository videojuegoRepository;
    private final ConsolaRepository consolaRepository;

    public DataLoader(
            TipoDescuentoRepository tipoDescuentoRepository,
            MembresiaRepository membresiaRepository,
            SedeRepository sedeRepository,
            ReservaRepository reservaRepository,
            ClienteRepository clienteRepository,
            EmpleadoRepository empleadoRepository,
            VideoJuegoRepository videojuegoRepository,
            ConsolaRepository consolaRepository) {

        this.tipoDescuentoRepository = tipoDescuentoRepository;
        this.membresiaRepository = membresiaRepository;
        this.sedeRepository = sedeRepository;
        this.reservaRepository = reservaRepository;
        this.clienteRepository = clienteRepository;
        this.empleadoRepository = empleadoRepository;
        this.videojuegoRepository = videojuegoRepository;
        this.consolaRepository = consolaRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        // --- Tipos de descuento ---
        if (tipoDescuentoRepository.count() == 0) {
            TipoDescuento general = new TipoDescuento();
            general.setNombre_descuento("General");
            general.setPorcentaje_descuento(0.0);

            TipoDescuento estudiante = new TipoDescuento();
            estudiante.setNombre_descuento("Estudiante");
            estudiante.setPorcentaje_descuento(15.0);

            tipoDescuentoRepository.save(general);
            tipoDescuentoRepository.save(estudiante);
        }

        // --- Membresías ---
        if (membresiaRepository.count() == 0) {
            Membresia basica = new Membresia();
            basica.setTipo("Básica");
            basica.setDescuento(5.0);

            Membresia premium = new Membresia();
            premium.setTipo("Premium");
            premium.setDescuento(15.0);

            Membresia vip = new Membresia();
            vip.setTipo("VIP");
            vip.setDescuento(25.0);

            membresiaRepository.save(basica);
            membresiaRepository.save(premium);
            membresiaRepository.save(vip);
        }

        // --- Sedes ---
        if (sedeRepository.count() == 0) {
            Sede bogota = new Sede();
            bogota.setNombre_sede("Sede Bogotá");
            bogota.setDireccion("Cra 15 #45-12");
            bogota.setTelefono("601-4567890");

            Sede medellin = new Sede();
            medellin.setNombre_sede("Sede Medellín");
            medellin.setDireccion("Calle 10 #25-33");
            medellin.setTelefono("604-3344556");

            Sede cali = new Sede();
            cali.setNombre_sede("Sede Cali");
            cali.setDireccion("Av. Roosevelt #45-20");
            cali.setTelefono("602-7788990");

            sedeRepository.save(bogota);
            sedeRepository.save(medellin);
            sedeRepository.save(cali);
        }

        // --- Empleados ---
        if (empleadoRepository.count() == 0) {
            Sede sede1 = sedeRepository.findById(1).orElse(null);
            Sede sede2 = sedeRepository.findById(2).orElse(null);

            Empleado emp1 = new Empleado();
            emp1.setNombre("Carlos Ruiz");
            emp1.setCargo("Atención al cliente");
            emp1.setSede(sede1);

            Empleado emp2 = new Empleado();
            emp2.setNombre("Ana Torres");
            emp2.setCargo("Administrador");
            emp2.setSede(sede2);

            empleadoRepository.save(emp1);
            empleadoRepository.save(emp2);
        }

        // --- Clientes ---
if (clienteRepository.count() == 0) {
    Membresia basica = membresiaRepository.findById(1).orElse(null);
    TipoDescuento general = tipoDescuentoRepository.findById(1).orElse(null);
    TipoDescuento estudiante = tipoDescuentoRepository.findById(2).orElse(null);

    Cliente cli1 = new Cliente();
    cli1.setNombre("Juan Pérez");
    cli1.setCorreo("juanperez@gmail.com");
    cli1.setTelefono("3011234567");
    cli1.setMembresia(basica);
    cli1.setTipoDescuento(general);

    Cliente cli2 = new Cliente();
    cli2.setNombre("Laura Gómez");
    cli2.setCorreo("lauragomez@gmail.com");
    cli2.setTelefono("3029876543");
    cli2.setMembresia(basica);
    cli2.setTipoDescuento(estudiante);

    clienteRepository.save(cli1);
    clienteRepository.save(cli2);
}


        // --- Consolas ---
        if (consolaRepository.count() == 0) {
            Sede sede1 = sedeRepository.findById(1).orElse(null);
            Sede sede2 = sedeRepository.findById(2).orElse(null);

            Consola ps5 = new Consola();
            ps5.setTipo("PlayStation");
            ps5.setModelo("PS5");
            ps5.setEstado("Disponible");
            ps5.setSede(sede1);

            Consola xbox = new Consola();
            xbox.setTipo("Xbox");
            xbox.setModelo("Series X");
            xbox.setEstado("Ocupado");
            xbox.setSede(sede1);

            Consola switchN = new Consola();
            switchN.setTipo("Nintendo");
            switchN.setModelo("Switch OLED");
            switchN.setEstado("Disponible");
            switchN.setSede(sede2);

            consolaRepository.save(ps5);
            consolaRepository.save(xbox);
            consolaRepository.save(switchN);
        }

        // --- Videojuegos ---
        if (videojuegoRepository.count() == 0) {
            VideoJuego gta = new VideoJuego();
            gta.setTitulo("GTA V");
            gta.setCategoria("Accion");
            gta.setValorHora(8000.0);

            VideoJuego fifa = new VideoJuego();
            fifa.setTitulo("FIFA 24");
            fifa.setCategoria("Deportes");
            fifa.setValorHora(4000.0);

            videojuegoRepository.save(gta);
            videojuegoRepository.save(fifa);
        }

        // --- Reservas ---
        if (reservaRepository.count() == 0) {
            Cliente cliente1 = clienteRepository.findById(1).orElse(null);
            Empleado empleado1 = empleadoRepository.findById(1).orElse(null);
            VideoJuego videojuego1 = videojuegoRepository.findById(1).orElse(null);
            Consola consola1 = consolaRepository.findById(1).orElse(null);

            Reserva reserva1 = new Reserva();
            reserva1.setFecha_inicio(LocalDateTime.of(2025, 1, 10, 14, 0));
            reserva1.setFecha_final(LocalDateTime.of(2025, 1, 10, 16, 0));
            reserva1.setHoras_jugadas(2);
            reserva1.setValor_final(30000f);
            reserva1.setCliente(cliente1);
            reserva1.setEmpleado(empleado1);
            reserva1.setVideojuego(videojuego1);
            reserva1.setConsola(consola1);

            reservaRepository.save(reserva1);
        }

        System.out.println("✅ Datos iniciales cargados correctamente.");
    }
}
