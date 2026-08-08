import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FIFOCacheAsserts {
  
    private FIFOCache cache;

    @BeforeEach 
    public void setUp() {
        cache = new FIFOCache(2);
    }
       
    @Test
    public void testeSequenciaGet() {
        Pair teste1 = cache.get("x");
        assertNotNull(teste1);
        assertEquals("valor x", teste1.getValue());

        Pair teste2 = cache.get("y");
        assertNotNull(teste2);
        assertEquals("valor y", teste2.getValue());
             
        Pair teste3 = cache.get("x");
        assertNotNull(teste3);
      
        Pair teste4 = cache.get("z");
        assertNotNull(teste4);
     
        Pair teste5 = cache.get("y");
        assertNotNull(teste5);
    }

    @Test
    public void testeRemocaoFifo() {
        cache.get("x");
        cache.get("y");
        cache.get("z");
          
        Pair par = cache.get("x");
        assertNotNull(par);
    }
}