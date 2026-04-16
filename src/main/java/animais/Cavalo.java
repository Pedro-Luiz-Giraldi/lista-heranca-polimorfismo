package animais;

public class Cavalo extends AnimalTerrestre {

    public Cavalo() {
    }

    public Cavalo(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public void emitirSom() {
        System.out.println("hiiii");
    }

    @Override
    public void correr() {
        System.out.println("*cavalo correndo*");
    }
}