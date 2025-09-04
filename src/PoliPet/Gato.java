package PoliPet;

public class Gato extends Animal implements Domesticavel{
    private double diaria = 40; 

    public Gato(String nome, Double peso){
        super(nome, peso);
    }

    @Override
    public Double calcularDiariaCuidado() {
        double soma = 0.0;
        soma = diaria +(0.3*getPeso()); 
        return soma;
    }

    @Override
    public String emitirSom() {
        return "Miau";
    }

    @Override
    public String interagir(){
        return "O gato rela em você!";
    }

    @Override
    public boolean passear(){
        return true;
    } 
}
