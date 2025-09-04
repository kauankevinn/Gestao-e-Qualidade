package PoliPet;

public class Passaro extends Animal implements Domesticavel{
    private boolean raro = false;
    private double diaria = 30;

    public Passaro(String nome, Double peso, boolean raro){
        super(nome, peso);
        this.raro = raro;
    }

    @Override
    public Double calcularDiariaCuidado() {
        double soma = 0.0;
        if (raro = true) {
            soma = diaria + 5 +(0.1*getPeso());
        } else {
           soma = diaria +(0.1*getPeso()); 
        }
        return soma;
    }

    @Override
    public String emitirSom() {
        return "Piu";
    }

    @Override
    public String interagir(){
        return "O pássaro cantarola!";
    }

    @Override
    public boolean passear(){
        return true;
    } 
}
