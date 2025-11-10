package model;

public class Usuarios {
    private Integer id;
    private String nombre;
    private String precio;
    private String descripcion;

    // Campos para login
    private String login;        // usuario o correo
    private String passwordHash; // hash de la contraseña (no en claro)

    public Usuarios() {
    }

    // Constructor sin login (para compatibilidad actual)
    public Usuarios(Integer id, String nombre, String precio, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
    }

    // Constructor completo (incluye login)
    public Usuarios(Integer id, String nombre, String precio, String descripcion, String login, String passwordHash) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
        this.login = login;
        this.passwordHash = passwordHash;
    }

    // Getters y setters existentes
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getPrecio() { return precio; }
    public void setPrecio(String precio) { this.precio = precio; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    // Getters/setters para login (si usas)
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
}
