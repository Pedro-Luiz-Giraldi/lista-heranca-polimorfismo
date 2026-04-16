package animais;

public class MainAnimal {
    public static void main(String[] args) {

        Cachorro cachorro = new Cachorro("Dob", 4);
        Cavalo cavalo = new Cavalo("Juan", 67);
        Preguica preguica = new Preguica("Preguiso", 1);

        System.out.println("=============================================");

        cachorro.emitirSom();
        cavalo.emitirSom();
        preguica.emitirSom();

        System.out.println("=============================================");

        System.out.println("novo veterinário");
        Veterinario veterinario = new Veterinario("Nome");

        veterinario.examinar(cachorro);
        veterinario.examinar(cavalo);
        veterinario.examinar(preguica);

        System.out.println("=============================================");

        System.out.println("animais.Zoologico");

        Zoologico.animais[0] = new Cachorro();
        Zoologico.animais[1] = new Cavalo();
        Zoologico.animais[2] = new Preguica();
        Zoologico.animais[3] = new Cachorro();
        Zoologico.animais[4] = new Cavalo();
        Zoologico.animais[5] = new Preguica();
        Zoologico.animais[6] = new Cachorro();
        Zoologico.animais[7] = new Cavalo();
        Zoologico.animais[8] = new Preguica();
        Zoologico.animais[9] = new Cachorro();

        for (int i = 0; i < Zoologico.animais.length; i++) {
            Zoologico.animais[i].emitirSom();

            if (Zoologico.animais[i] instanceof AnimalTerrestre animalTerrestre) {
                animalTerrestre.correr();
            }
        }

        System.out.println("=============================================");


    }
}