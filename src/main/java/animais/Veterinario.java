package animais;

public class Veterinario {

    private String nome;

    public Veterinario() {
    }

    public Veterinario(String nome) {
        this.nome = nome;
    }

    public void examinar(Animal animal) {
        animal.emitirSom();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
