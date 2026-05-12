package ar.edu.unahur.obj2.observer;

import java.util.List;

public class Acumulativo extends ComportamientoEntidad {

	@Override
	protected Double getRiesgo(List<Alerta> alertasRecibidas) {
		riesgo = alertasRecibidas.stream().filter(a -> a.esCritica()).mapToDouble(a -> a.getNivel()).sum();
		return riesgo;
	}

}
