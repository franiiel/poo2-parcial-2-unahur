package ar.edu.unahur.obj2.observer;

public class Alerta {
	private Double nivel;
	private String tipo;
	private Boolean critica;
	
	public Alerta (String tipo, Double nivel){
		this.setTipo(tipo);
		this.nivel = nivel;
		this.setCritica(nivel >= 8); 
		
	}

	public Double getNivel() {
		return nivel;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Boolean esCritica() {
		return critica;
	}

	public void setCritica(Boolean critica) {
		this.critica = critica;
	}

}
