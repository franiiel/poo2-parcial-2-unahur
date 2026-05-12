package ar.edu.unahur.obj2.observer;

import java.util.ArrayList;
import java.util.List;

public class Entidad implements Observer {
	private String nombre;
	private List<Alerta> alertasRecibidas = new ArrayList<>();
	private ComportamientoEntidad comportamientoActual;
	private Double riesgo;
	
	public Entidad(String nombre) {
		this.nombre = nombre;
		this.setComportamientoActual(new Critico());
		
	}
	
	

	@Override
	public void actualizar(Alerta nuevaAlerta) {
		alertasRecibidas.add(nuevaAlerta);
		riesgo = comportamientoActual.getRiesgo(alertasRecibidas);
	}



	public String getNombre() {
		return nombre;
	}



	public ComportamientoEntidad getComportamientoActual() {
		return comportamientoActual;
	}



	public void setComportamientoActual(ComportamientoEntidad nuevoComportamiento) {
		this.comportamientoActual = nuevoComportamiento;
	}



	public Double getRiesgo() {
		return riesgo;
	}
	public List<Alerta> getAlertasRecibidas() {
		return alertasRecibidas;
	}

}
