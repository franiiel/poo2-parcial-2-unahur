package ar.edu.unahur.obj2.observer;

public class RegistroAlerta {
	private Alerta alerta;
	private int cantEntidadesNotificadas;
	
	public RegistroAlerta(Alerta alerta, Integer cantEntidadesNotificadas) {
		this.alerta = alerta;
		this.cantEntidadesNotificadas = cantEntidadesNotificadas;
	}

	public Alerta getAlerta() {
		return alerta;
	}

	public Integer getCantEntidadesNotificadas() {
		return cantEntidadesNotificadas;
	}
	

}
