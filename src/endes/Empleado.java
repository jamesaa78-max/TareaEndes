package endes;

public class Empleado extends Persona{
	
	private String puesto;
	
	 public Empleado() {
	        
	    }
	
	public Empleado(int id, String nombre, String dni, String telefono,String puesto) {
		super(id, nombre, dni, telefono);
		this.puesto = puesto;
	}

	public String getPuesto() {
		return puesto;
	}

	public void setPuesto(String puesto) {
		this.puesto = puesto;
	}

	
	 public void registrarAlquiler() {
	       
	    }

	    public void registrarDevolucion() {
	       
	    }

		
		public String listarDatos() {
			return "Persona [id=" + this.id + ", nombre=" + this.nombre + ", dni=" + this.dni + ", telefono=" + this.telefono + ", puesto"+puesto +"]";
		}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
