/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

import com.mycompany.smartocupation.AlquilerDAO;
import com.mycompany.smartocupation.TablaViviendaAlquiler;
import java.util.List;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author javie
 */
public class TestSmartOcupation {

    public TestSmartOcupation() {
    }

    @BeforeClass
    public static void setUpClass() {
    }

    @AfterClass
    public static void tearDownClass() {
    }

    @Before
    public void setUp() {
    }

    @After
    public void tearDown() {
    }

    // TODO add test methods here.
    // The methods must be annotated with annotation @Test. For example:
    //
    @Test
    public void comprobarAlquiler() {

        AlquilerDAO alquiler = new AlquilerDAO();

        int codRef = 401345;
        int numExp = 3500;
        java.sql.Date fechaEnt = java.sql.Date.valueOf("2025-04-24");
        java.sql.Date tiempoEst = java.sql.Date.valueOf("2026-04-25");
        String estadoCobro = "Pagado";
        
        List<TablaViviendaAlquiler> test = alquiler.listaAlquiler(codRef, numExp, fechaEnt, tiempoEst, estadoCobro);
        
        for(TablaViviendaAlquiler resultado:test){
        
        assertEquals("Código de referencia = 401345", 401345, resultado.getCodRef());
        assertEquals("Número de expediente = 3500", 3500, resultado.getNumExp());
        assertEquals("Fecha de inicio = 2025-04-25",java.sql.Date.valueOf("2025-04-25"), resultado.getFechaEnt());
        assertEquals("Estado del cobro = Pagado", "Pagado", resultado.getEstadoCobro());
        
        }

    }
}
