package DTO;

public class EstudianteDTO {

    private int id;
    private String nombre;
    private String idTarjeta;

    // getters y setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdTarjeta() {
        return idTarjeta;
    }
    public void setIdTarjeta(String idTarjeta) {
        this.idTarjeta = idTarjeta;
    }

    // Constructores
    public EstudianteDTO(String nombre, String idTarjeta) {
        this.nombre = nombre;
        this.idTarjeta = idTarjeta;
    }
    
}