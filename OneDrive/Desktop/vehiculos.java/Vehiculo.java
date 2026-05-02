public class Vehiculo {

    // ── Atributos ─────────────────────────────────────────────────────────────
    private String codigo;
    private String marca;
    private String tipo;       // auto, camioneta, motocicleta
    private int    modelo;     // año
    private int    kilometraje;

    // ── Constructor ───────────────────────────────────────────────────────────
    public Vehiculo(String codigo, String marca, String tipo, int modelo, int kilometraje) {
        this.codigo      = codigo;
        this.marca       = marca;
        this.tipo        = tipo;
        this.modelo      = modelo;
        this.kilometraje = kilometraje;
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public String getCodigo()      { return codigo;      }
    public String getMarca()       { return marca;       }
    public String getTipo()        { return tipo;        }
    public int    getModelo()      { return modelo;      }
    public int    getKilometraje() { return kilometraje; }

    // ── toString ──────────────────────────────────────────────────────────────
    @Override
    public String toString() {
        return String.format("%s | Código: %s | Marca: %s | Modelo: %d | Km: %,d",
                tipo.toUpperCase(), codigo, marca, modelo, kilometraje);
    }
}
