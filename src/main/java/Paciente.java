public class Paciente {
    private long id;
    private String nombre;
    private String especie;
    private String raza;
    private int edadMeses;
    private double pesoKg;
    private Dueno dueno;


    public void setId(long id) {this.id = id;}
    public long getId() {return id;}
    public void setNombre(String nombre) {
        //Validación para que el nombre del paciente no este nullo ni vacío
        //Aprendí que .trim().isEmpty() es una combinación para restar los espacios en blanco y verificar si esta vacío
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        }  else {
            System.out.println("El nombre del paciente no puede estar vacío 😅");
        }
    }
    public String getNombre() {return nombre;}
    public void setEspecie(String especie) {
        //Validación para que la especie del paciente no este nullo ni vacía
        if (especie != null && !especie.trim().isEmpty()) {
            this.especie = especie;
        }   else {
            System.out.println("La especie no puede estar vacía 😅");
        }
    }
    public String getEspecie() {return especie;}
    public void setRaza(String raza) {
        //Validación para que la raza del paciente no este nullo ni vacía
        if (raza != null && !raza.trim().isEmpty()) {
            this.raza = raza;
        }    else {
            System.out.println("La raza no puede estar vacía 😅");
        }
    }
    public String getRaza() {return raza;}
    public void setEdadMeses(int edadMeses) {
        //Validación para que la edad en meses del paciente no sea negativa
        if (edadMeses >= 0) {
            this.edadMeses = edadMeses;
        }
    }
    public int getEdadMeses() {return edadMeses;}
    public void setPesoKg(double pesoKg) {
        //Validación para que el peso del paciente no sea un peso negativo y mayor a 0
        if (pesoKg > 0) {
            this.pesoKg = pesoKg;
        }
    }
    public double getPesoKg() {return pesoKg;}
    //Atributo para asignarle el dueño al paciente
    public void setDueno(Dueno dueno) {this.dueno = dueno;}
    public Dueno getDueno() {return this.dueno;}

    //Constructores y constructores sobrecargados
    public Paciente(long id, String nombre, String especie, String raza, int edadMeses, double pesoKg) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edadMeses = edadMeses;
        this.pesoKg = pesoKg;
    }

    public Paciente(long id, String nombre, String especie) {
        this(id, nombre, especie, "Mestizo", 1, 1.0);
    }

    public String resumen() {
        String nombreDueno = (this.dueno != null) ? this.dueno.getNombreCompleto() : "Dueño no asignado";

        return "ID: " + this.id + ", Nombre: " + this.nombre + ", Especie: " + this.especie + ", Edad: " + this.edadMeses + " meses, Peso: " + this.pesoKg + " kg, Dueño: " + nombreDueno;
    }

    public boolean esCachorro() {
        return this.edadMeses < 12;
    }

   /* public void actualizarpeso(double nuevoPeso){
        this.pesoKg = nuevoPeso;

    }

    public void cumplirMes(){
        this.edadMeses = this.edadMeses + 1;

    }
*/

}
