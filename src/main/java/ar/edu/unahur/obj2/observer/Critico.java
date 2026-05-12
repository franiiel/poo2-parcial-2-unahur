package ar.edu.unahur.obj2.observer;

import java.util.List;

public class Critico extends ComportamientoEntidad {
	
	public Critico() {}
	
	@Override
	protected Double getRiesgo(List<Alerta> alertasRecibidas) {
		if(alertasRecibidas.get(alertasRecibidas.size()-1).esCritica()) {
			riesgo = 10.0;
		} else {
			riesgo = alertasRecibidas.get(alertasRecibidas.size()-1).getNivel();		}
		return riesgo;
	}
	

}
