package endes;

public class Vehiculo {
	
	 private int idVehiculo;
	    private String matricula;
	    private String marca;
	    private String modelo;
	    private boolean disponible;
	    
	    public Vehiculo() {
	    }

		
	    public Vehiculo(int idVehiculo, String matricula, String marca, String modelo, boolean disponible) {
			super();
			this.idVehiculo = idVehiculo;
			this.matricula = matricula;
			this.marca = marca;
			this.modelo = modelo;
			this.disponible = disponible;
		}

		public int getIdVehiculo() {
			return idVehiculo;
		}

		public void setIdVehiculo(int idVehiculo) {
			this.idVehiculo = idVehiculo;
		}

		public String getMatricula() {
			return matricula;
		}

		public void setMatricula(String matricula) {
			this.matricula = matricula;
		}

		public String getMarca() {
			return marca;
		}

		public void setMarca(String marca) {
			this.marca = marca;
		}

		public String getModelo() {
			return modelo;
		}

		public void setModelo(String modelo) {
			this.modelo = modelo;
		}

		public boolean isDisponible() {
			return disponible;
		}

		public void setDisponible(boolean disponible) {
			this.disponible = disponible;
		}
	    
		public boolean comprobarDisponibilidad() {
	        return disponible;
	    }
	    
	    

}
