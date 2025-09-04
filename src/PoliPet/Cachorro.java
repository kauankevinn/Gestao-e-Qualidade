package PoliPet;

public class Cachorro extends Animal implements Domesticavel{
    private boolean adestrado = false;
    private boolean precisaPasseio = true;
    private double diaria = 50.0;

    public Cachorro(String nome, Double peso, Boolean adestrado, Boolean precisaPasseio){
        super(nome, peso);
        this.adestrado = adestrado;
        this.precisaPasseio = precisaPasseio;
    }

    @Override
    public Double calcularDiariaCuidado() {
        double soma = 0.0;
        if (adestrado = true) {
            soma = diaria + 10 +(0.5*getPeso());
        } else {
           soma = diaria +(0.5*getPeso()); 
        }
        return soma;
    }

    @Override
    public String emitirSom() {
        return "Au-Au";
    }

    @Override
    public String interagir(){
        return "O cachorro senta!";
    }

    @Override
    public boolean passear(){
        if (precisaPasseio = true) {
            System.out.println("Você foi passear com o cachorro!");    
            return false;
        } else {
            System.out.println("Seu cachorro não foi passear!");
            return false;
        }
    }
}
