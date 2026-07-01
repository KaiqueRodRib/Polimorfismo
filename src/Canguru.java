public class Canguru extends Mamifero {

    public void usarBolsa() {
        System.out.println("Usando a bolsa");
    }

    @Override
    public void locomover() {
        System.out.println("Pulando");
    }

    @Override
    public void alimentar() {
        System.out.println("Comendo grama e folhas");
    }

    @Override
    public void emitirSom() {
        System.out.println("Fazendo grunhidos");
    }


}
