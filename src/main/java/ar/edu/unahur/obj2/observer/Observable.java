package ar.edu.unahur.obj2.observer;


public interface Observable {
	void agregarObserver(Observer observer);
	void quitarObserver(Observer observer);
	void notificar();

}
