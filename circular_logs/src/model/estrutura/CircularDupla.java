package model.estrutura;

import java.util.concurrent.atomic.AtomicBoolean;

public class CircularDupla<T> {
    
    private final int MAX_ELEMENTS = 5; 
    
    private AtomicBoolean isPrinting = new AtomicBoolean(false); 
    
    private No<T> ultimo_elemento = null;
    private int totalElementos = 0;

    public void append(T elemento) throws RuntimeException {
        if (isPrinting.get()) {
            throw new RuntimeException("Adição de log bloqueada: A lista está sendo impressa.");
        }
        
        No<T> novo = new No<>(elemento);

        if (this.ultimo_elemento == null) {
            this.ultimo_elemento = novo;
            novo.setProximo(novo);
            novo.setAnterior(novo);
            this.totalElementos++;
        } else if (this.totalElementos < MAX_ELEMENTS) {
            No<T> primeiro = this.ultimo_elemento.getProximo();
            
            novo.setAnterior(this.ultimo_elemento);
            novo.setProximo(primeiro);
            
            this.ultimo_elemento.setProximo(novo);
            primeiro.setAnterior(novo);
            
            this.ultimo_elemento = novo;
            this.totalElementos++;
        } else {
            No<T> noSobrescrever = this.ultimo_elemento.getProximo();
            
            noSobrescrever.setValor(elemento); 
            
            this.ultimo_elemento = noSobrescrever; 
        }
    }

    public String imprimirLogsInvertidos() {
        isPrinting.set(true); 
        
        StringBuilder builder = new StringBuilder();
        
        if (this.ultimo_elemento == null) {
            isPrinting.set(false); 
            return "Lista de LOGs vazia.";
        }

        try {
            No<T> atual = this.ultimo_elemento;
            int contador = 0;
            
            do {
                builder.append(atual.getValor().toString()).append("\n");
                atual = atual.getAnterior();
                contador++;
            } while (contador < this.totalElementos); 
            
        } finally {
            isPrinting.set(false);
        }
        
        return builder.toString();
    }
}