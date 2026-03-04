package endes;

public abstract class Persona {

	
	protected int id;
    protected String nombre;
    protected String dni;
    protected String telefono;
    
    public Persona() {
    }
	
    public Persona(int id, String nombre, String dni, String telefono) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.dni = dni;
		this.telefono = telefono;
	}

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

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	
	public String listarDatos() {
		return "Persona [id=" + id + ", nombre=" + nombre + ", dni=" + dni + ", telefono=" + telefono + "]";
	}
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
	
}
