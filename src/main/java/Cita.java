import java.time.LocalDateTime;

public class Cita {
    private long id;
    private Paciente paciente;
    private Dueno dueno;
    private LocalDateTime fechaHora;
    private String motivo;
    private estadoCita estado;

    public void setId(long id) {this.id = id;}
    public long getId() {return id;}
    public void setPaciente(Paciente paciente) {this.paciente = paciente;}
    public Paciente getPaciente() {return paciente;}
    public void setDueno(Dueno dueno) {this.dueno = dueno;}
    public Dueno getDueno() {return dueno;}
    public void setFechaHora(LocalDateTime fechaHora) {this.fechaHora = fechaHora;}
    public LocalDateTime getFechaHora() {return fechaHora;}
    public void setMotivo(String motivo) {this.motivo = motivo;}
    public String getMotivo() {return motivo;}
    public void setEstadoCita(estadoCita estado) {this.estado = estado;}
    public estadoCita getEstadoCita() {return estado;}

    public Cita(long id, Paciente paciente, Dueno dueno, java.time.LocalDateTime fechaHora) {
        this.id = id;
        this.paciente = paciente;
        this.dueno = dueno;
        this.fechaHora = fechaHora;
        this.estado = estadoCita.PROGRAMADA;
    }

    public void cancelar(String motivo) {
        if (this.estado == estadoCita.PROGRAMADA || this.estado == estadoCita.REAGENDADA) {
            this.estado = estadoCita.CANCELADA;
            this.motivo = motivo;
        } else {
            System.out.println("No se puede cancelar una cita que ya ha sido atendida o cancelada. 🚫");
        }
    }

    public void reagendar(java.time.LocalDateTime nuevaFecha) {
        if (this.estado == estadoCita.PROGRAMADA) {
            this.fechaHora = nuevaFecha;
        } else {
            System.out.println("No se puede reagendar una cita que no está programada. 😟");
        }
    }

    public void marcarAtendida() {
        this.estado = estadoCita.ATENDIDA;
    }

    public String resumen() {
        // Con el ? : revisamos si el paciente o el dueño no son nulos para evitar errores.
        String nombrePaciente = (this.paciente != null) ? this.paciente.getNombre() : "N/A";
        String nombreDueno = (this.dueno != null) ? this.dueno.getNombreCompleto() : "N/A";
        return "ID: " + this.id + ", Fecha: " + this.fechaHora + ", Paciente: " + nombrePaciente + ", Dueño: " + nombreDueno + ", Estado: " + this.estado;
    }


}
