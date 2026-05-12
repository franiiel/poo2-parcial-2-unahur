package ar.edu.unahur.obj2.observer;

import java.util.List;

public class Promedio extends ComportamientoEntidad {
	
	public Promedio() {}
	
	@Override
	protected Double getRiesgo(List<Alerta> alertasRecibidas) {
		riesgo = alertasRecibidas.stream().mapToDouble(a -> a.getNivel()).sum()/alertasRecibidas.size();
		return riesgo;
	}
}
