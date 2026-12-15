package cl.duoc.sympho_lab.model;

public class ReservaEnsayo extends Reserva {
    private boolean estacionamiento;
    private int consumoFrigobar;

    public ReservaEnsayo(int id, String codigo, Cliente cliente, String nombreSala,
                         int horas, int tarifaHora, String instrumento,
                         boolean estacionamiento, int consumoFrigobar) {
        super(id, codigo, cliente, nombreSala, horas, tarifaHora, instrumento);
        this.estacionamiento = estacionamiento;
        this.consumoFrigobar = consumoFrigobar;
    }

    @Override
    public int calcularTotal() {
        return (getHoras() * getTarifaHora()) + consumoFrigobar + getCostoInstrumento();
    }

    @Override
    public String getTipo() {
        return "Ensayo";
    }

    @Override
    public String getDetalle() {
        String texto = getNombreSala();
        if (getInstrumento() != null) {
            texto = texto + " + " + getInstrumento();
        }
        if (estacionamiento) {
            texto = texto + " + Estac.";
        }
        if (consumoFrigobar > 0) {
            texto = texto + " + Frigobar $" + consumoFrigobar;
        }
        return texto;
    }

    public boolean isEstacionamiento() {
        return estacionamiento;
    }

    public void setEstacionamiento(boolean estacionamiento) {
        this.estacionamiento = estacionamiento;
    }

    public int getConsumoFrigobar() {
        return consumoFrigobar;
    }

    public void setConsumoFrigobar(int consumoFrigobar) {
        this.consumoFrigobar = consumoFrigobar;
    }
}