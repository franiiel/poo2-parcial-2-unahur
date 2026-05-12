package ar.edu.unahur.obj2.observer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CentralTest {

    Central central;
    Entidad e1;
    Entidad e2;
    
    @BeforeEach
    void setUp() {
        central = new Central();
        e1 = new Entidad("E1");
        e2 = new Entidad("E2");
        central.agregarObserver(e1);
        central.agregarObserver(e2);
    }

    @Test
    void dadoElSetUp_alAgregarAlertas_SeVerificaCorretamenteLasAlertasRecibidasYElRiesgo() {
        Alerta a1 = new Alerta("Calor", 6.0);
        Alerta a2 = new Alerta("Lluvia",8.0);
        central.emitirAlerta(a1);
        central.emitirAlerta(a2);
        
        assertTrue(e1.getAlertasRecibidas().contains(a1) && e1.getAlertasRecibidas().contains(a2));
        assertTrue(e2.getAlertasRecibidas().contains(a1)  && e2.getAlertasRecibidas().contains(a2));
    }
    
    @Test
    void dadoElSetUp_alCambiarElComportamientoYAgregarAlertas_SeVerificaCorretamenteLasAlertasRecibidasYElRiesgo() {
    	e1.setComportamientoActual(new Promedio());
    	Alerta a1 = new Alerta("Calor", 6.0);
        Alerta a2 = new Alerta("Lluvia",8.0);
        
        central.emitirAlerta(a1);
        central.emitirAlerta(a2);
        
        assertTrue(e1.getAlertasRecibidas().contains(a1) && e1.getAlertasRecibidas().contains(a2));
        assertTrue(e2.getAlertasRecibidas().contains(a1)  && e2.getAlertasRecibidas().contains(a2));
        
        assertEquals(7,e1.getRiesgo());
        assertEquals(10,e2.getRiesgo());
    }
    
    @Test
    void dadoElSetUp_alAgregarAlertasQuitarUnaEntidadYAgregaNuevaAlerta_SeVerificaCorretamenteLasAlertasRecibidasYElRiesgo() {
    	Alerta a1 = new Alerta("Calor", 6.0);
        Alerta a2 = new Alerta("Lluvia",8.0);
        Alerta a3 = new Alerta("Granizo", 7.0);
        central.emitirAlerta(a1);
        central.emitirAlerta(a2);
        
        central.quitarObserver(e1);
        central.emitirAlerta(a3);
        
        assertTrue(e1.getAlertasRecibidas().contains(a1) && e1.getAlertasRecibidas().contains(a2));
        assertTrue(e2.getAlertasRecibidas().contains(a1)  && e2.getAlertasRecibidas().contains(a2) && e2.getAlertasRecibidas().contains(a3));
        
        assertEquals(10,e1.getRiesgo());
        assertEquals(7,e2.getRiesgo());
        
        assertEquals(5, central.cantNotificaciones());
    
    }
    
    @Test 
    void Excepción() {
    	Alerta a1 = new Alerta("Calor Extremo", 25.0);
    	Exception e = assertThrows(RuntimeException.class, () -> {central.emitirAlerta(a1);});
    	
    	assertEquals(e.getMessage(), "Nivel de alerta incorrecto");
    	
    	
    	
    }
    
    
    

}