package ar.edu.unahur.obj2.observer;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Central implements Observable {
	private Set<Observer> entidades = new HashSet<>();
	private List<RegistroAlerta> registroAlertas = new ArrayList<>(); 
	
	public void agregarAlerta(Alerta nuevaAlerta) {
		if(  nuevaAlerta.getNivel() > 10 || nuevaAlerta.getNivel() < 1) {
			throw new NivelAlertaException("Nivel de alerta incorrecto");
		}
		registroAlertas.add(new RegistroAlerta(nuevaAlerta, entidades.size()));
		this.notificar();
		
	}
	public Alerta getUltimaAlerta() {
		return registroAlertas.get(registroAlertas.size()-1).getAlerta();
		
	}
	public Integer cantNotificaciones() {
		return registroAlertas.stream().mapToInt(registro -> registro.getCantEntidadesNotificadas()).sum();
	}
	@Override
	public void agregarObserver(Observer observer) {
		entidades.add(observer);
		
	}

	@Override
	public void quitarObserver(Observer observer) {
		entidades.remove(observer);
		
	}

	@Override
	public void notificar() {
		entidades.forEach(e -> e.actualizar(this.getUltimaAlerta()));
	}
    

}
