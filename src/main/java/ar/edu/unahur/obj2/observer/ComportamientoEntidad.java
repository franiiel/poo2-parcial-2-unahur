package ar.edu.unahur.obj2.observer;

import java.util.List;

public abstract class ComportamientoEntidad {
	protected Double riesgo;

	protected abstract Double getRiesgo(List<Alerta> alertasRecibidas);
	
}
