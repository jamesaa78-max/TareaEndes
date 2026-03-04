package endes;

public class Cliente extends Persona {
	
	private String numTarjeta;
	
	public Cliente() {
        
    }
	
	public Cliente(int id, String nombre, String dni, String telefono,String numTarjeta) {
		super(id, nombre, dni, telefono);
		this.numTarjeta = numTarjeta;
	}

	public String getNumTarjeta() {
		return numTarjeta;
	}

	public void setNumTarjeta(String numTarjeta) {
		this.numTarjeta = numTarjeta;
	}

	
	 public void alquilarVehiculo() {
	        // Sin lógica
	    }

	    public void devolverVehiculo() {
	        // Sin lógica
	    }
	    
	    public String listarDatos() {
			return "Persona [id=" + this.id + ", nombre=" + this.nombre + ", dni=" + this.dni + ", telefono=" + this.telefono + ", Tarjeta=" + numTarjeta +"]";
		}
	

}
