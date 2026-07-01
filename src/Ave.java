public class Ave extends Animal {

    private String corPena;


    @Override
    public String toString() {
        return "Ave" +
                "\ncor do Pelo ='" + this.getCorPena() + '\'' +
                "\npeso = " + peso +
                "\nidade = " + idade +
                "\nmembros = " + membros;

    }


    public void fazerNinho() {
        System.out.println("Fazendo ninho");
    }

    @Override
    public void locomover() {
        System.out.println("Voando");
    }

    @Override
    public void alimentar() {
        System.out.println("Bicando minhocas");
    }

    @Override
    public void emitirSom() {
        System.out.println("Piando");
    }

    public String getCorPena() {
        return corPena;
    }

    public void setCorPena(String corPena) {
        this.corPena = corPena;
    }
}
