public class Peixe extends Animal {
    private String corEscama;


    @Override
    public String toString() {
        return "Peixe" +
                "\ncor do Pelo ='" + this.getCorEscama() + '\'' +
                "\npeso = " + peso +
                "\nidade = " + idade +
                "\nmembros = " + membros;

    }


    public void fazerBolhas() {
        System.out.println("Fazendo bolhas");

    }

    @Override
    public void locomover() {
        System.out.println("Nadando");
    }

    @Override
    public void alimentar() {
        System.out.println("Comendo");

    }

    @Override
    public void emitirSom() {
        System.out.println("Som de peixe");
    }

    public String getCorEscama() {
        return corEscama;
    }

    public void setCorEscama(String corEscama) {
        this.corEscama = corEscama;
    }
}
