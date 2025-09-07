public class Dueno {
    private long id;
    private String nombreCompleto;
    private String telefono;
    private String direccion;
    private String email;

    public void setId(long id) {this.id = id;}
    public long getId() {return id;}
    public void setNombreCompleto(String nombreCompleto) {
        //Validación para que el nombre del dueño no este nullo ni vacío
        if (nombreCompleto != null && !nombreCompleto.trim().isEmpty()) {
            this.nombreCompleto = nombreCompleto;
        } else {
        System.out.println("El nombre no puede estar vacío 😅");}
    }
    public String getNombreCompleto() {return nombreCompleto;}
    public void setTelefono(String telefono) {
        //Validación para que el teléfono del dueño no este nullo ni vacío
        if (telefono != null && !telefono.trim().isEmpty()) {
            this.telefono = telefono;
        }  else {
            System.out.println("El teléfono no puede estar vacío 😅");
        }
    }
    public String getTelefono() {return telefono;}
    public void setDireccion(String direccion) {
        //Validación para que la dirección del dueño no este nullo ni vacía
        if (direccion != null && !direccion.trim().isEmpty()) {
            this.direccion = direccion;
        }  else {
            System.out.println("La dirección no puede estar vacía 😅");
        }
    }
    public String getDireccion() {return direccion;}
    public void setEmail(String email) {
        //Validación para que el correo del dueño no este nullo ni vacío y verifique que tenga @
        if (email != null && !email.trim().isEmpty() && email.contains("@")) {
            this.email = email;
        }   else {
            System.out.println("El email no puede estar vacío o necesita tener un @ para ser valido 😅");
        }
    }
    public String getEmail() {return email;}

    //Constructores y constructores sobrecargados
    public Dueno(long id, String nombreCompleto, String telefono, String direccion, String email) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.direccion = direccion;
        this.email = email;
    }

    public Dueno(Long id, String nombreCompleto, String telefono) {
        this(id, nombreCompleto, telefono, "Sin dirección", null);
    }

    public String resumen() {
        return "ID: " + this.id + ", Nombre: " + this.nombreCompleto + ", Teléfono: " + this.telefono;
    }

    public void actualizarTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void actualizarEmail(String email) {
        setEmail(email);
    }

}
