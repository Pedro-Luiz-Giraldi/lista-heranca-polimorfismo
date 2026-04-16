package animais;

public class Cachorro extends AnimalTerrestre {

    public Cachorro() {
    }

    public Cachorro(String nome, int idade) {
        super(nome, idade);
    }


    @Override
    public void correr() {
        System.out.println("*cachorro correndo*");
    }

    @Override
    public void emitirSom() {
        System.out.println("auau");
    }
}
