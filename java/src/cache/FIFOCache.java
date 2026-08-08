import java.util.HashMap;
import java.util.NoSuchElementException;

public class FIFOCache {
       
    private String[] fila;    
    private int head; 
    private int tail;
    private int size; 
    private int capacidade;

    private HashMap<String, Pair> tabela; 
      
    public FIFOCache(int capacidade) {
        this.capacidade = capacidade;
        this.fila = new String[capacidade];
        this.head = -1;
        this.tail = -1;
        this.size = 0; 
        this.tabela = new HashMap<>();
    }
      
    public boolean isFull() {
        return this.size >= this.capacidade;
    }

    public boolean isEmpty() {
        return this.size == 0; 
    }

    private void addLast(String chave) {
        if (!isFull()) {
            this.size += 1;
        }
   
        if (isEmpty()) {
            this.head = 0;
        }
        
        if (isFull()) {
            this.head = (this.head + 1) % this.fila.length;
                      
        this.tail = (this.tail + 1) % this.fila.length;
        this.fila[this.tail] = chave;
        }
    }

    private String removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }

        String chave = this.fila[this.head];
                           
        if (this.head == this.tail) {
            this.head = -1;
            this.tail = -1;
        } else {
            this.head = (this.head + 1) % this.fila.length;
        }
   
        this.size -= 1;
        return chave;
    }

    public Pair get(String chave) {
      
        Pair par = this.tabela.get(chave);
   
        if (par != null) {
            return par;
        }
                
        par = getBancoDeDados(chave);

        if (par == null) {
            return null;
        }
  
        if (isFull()) {
            String chaveParaRemover = removeFirst();
            this.tabela.remove(chaveParaRemover);
        }
    
        addLast(chave);
        this.tabela.put(chave, par);
            
        return par;
    }

    private Pair getBancoDeDados(String chave) {
        return new Pair(chave, "valor " + chave);
    }
}