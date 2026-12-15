package cl.duoc.sympho_lab.model;

public abstract class Reserva implements Factura {
    private int id;
    private String codigo;
    private Cliente cliente;
    private String nombreSala;
    private int horas;
    private int tarifaHora;
    private String instrumento;

    public Reserva(int id, String codigo, Cliente cliente, String nombreSala,
                   int horas, int tarifaHora, String instrumento) {
        this.id = id;
        this.codigo = codigo;
        this.cliente = cliente;
        this.nombreSala = nombreSala;
        this.horas = horas;
        this.tarifaHora = tarifaHora;
        this.instrumento = instrumento;
    }

    public int getCostoInstrumento() {
        if (instrumento != null) {
            return 8000;
        }
        return 0;
    }

    public int calcularTotal(int descuento) {
        int total = calcularTotal();
        if (descuento > 0 && descuento <= 50) {
            int rebaja = (total * descuento) / 100;
            return total - rebaja;
        }
        return total;
    }

    public abstract String getTipo();
    public abstract String getDetalle();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getNombreSala() {
        return nombreSala;
    }

    public void setNombreSala(String nombreSala) {
        this.nombreSala = nombreSala;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public int getTarifaHora() {
        return tarifaHora;
    }

    public void setTarifaHora(int tarifaHora) {
        this.tarifaHora = tarifaHora;
    }

    public String getInstrumento() {
        return instrumento;
    }

    public void setInstrumento(String instrumento) {
        this.instrumento = instrumento;
    }

    public String getNombreCliente() {
        if (cliente != null) {
            return cliente.getNombre();
        }
        return "";
    }
}