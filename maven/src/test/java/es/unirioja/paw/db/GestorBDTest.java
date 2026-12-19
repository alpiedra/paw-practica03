package es.unirioja.paw.db;

import java.util.List;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class GestorBDTest {

    public GestorBDTest() {
    }

    @Test
    public void testGetArticulosLike() throws Exception {
        System.out.println("getArticulosLike");
        String nombre = "Sci";
        GestorBD instance = new GestorBD();
        List<String> result = instance.getArticulosLike(nombre);
        assertNotNull(result);
        assertTrue(result.size() == 4);
    }

}
