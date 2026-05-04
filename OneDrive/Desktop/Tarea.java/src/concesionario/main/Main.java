package concesionario.main;

import concesionario.vehiculos.Auto;
import concesionario.vehiculos.Camioneta;
import concesionario.vehiculos.Motocicleta;
import concesionario.ventas.Comprador;
import concesionario.ventas.Concesionario;

/**
 * Clase principal — demuestra el funcionamiento del sistema del concesionario.
 */
public class Main {

    public static void main(String[] args) {

        // Crear el concesionario
        Concesionario concesionario = new Concesionario("AutoMax S.A.");

        // ── Cargar vehículos al inventario ───────────────────────────────────
        System.out.println("=== Carga de vehículos ===");

        Auto auto1 = new Auto("A001", "Toyota",     2022, 15000, 4);
        Auto auto2 = new Auto("A002", "Ford",        2021, 32000, 2);

        Camioneta cam1 = new Camioneta("C001", "Chevrolet",  2023,  5000, 1.5);
        Camioneta cam2 = new Camioneta("C002", "Volkswagen", 2020, 48000, 1.0);

        Motocicleta moto1 = new Motocicleta("M001", "Honda",  2023,  3000, 150);
        Motocicleta moto2 = new Motocicleta("M002", "Yamaha", 2022, 12000, 250);

        concesionario.agregarVehiculo(auto1);
        concesionario.agregarVehiculo(auto2);
        concesionario.agregarVehiculo(cam1);
        concesionario.agregarVehiculo(cam2);
        concesionario.agregarVehiculo(moto1);
        concesionario.agregarVehiculo(moto2);

        // ── Inventario inicial ───────────────────────────────────────────────
        concesionario.mostrarInventario();

        // ── Registrar ventas ─────────────────────────────────────────────────
        System.out.println("\n=== Procesando ventas ===");

        concesionario.registrarVenta("A001", 18500.00,
                new Comprador("García",   "Carlos", "28456789"));

        concesionario.registrarVenta("M002",  4200.00,
                new Comprador("López",    "María",  "35123456"));

        concesionario.registrarVenta("C001", 27000.00,
                new Comprador("Martínez", "Juan",   "41987654"));

        // Intento con código inexistente
        concesionario.registrarVenta("X999",  5000.00,
                new Comprador("Pérez",    "Ana",    "30000001"));

        // ── Inventario actualizado ───────────────────────────────────────────
        concesionario.mostrarInventario();

        // ── Reporte de ventas ────────────────────────────────────────────────
        concesionario.mostrarVentas();
    }
}
