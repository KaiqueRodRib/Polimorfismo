public class Main {
    public static void main(String[] args) {

        Mamifero m = new Mamifero();
        Reptil r = new Reptil();
        Peixe p = new Peixe();
        Ave a = new Ave();
        Cachorro dog = new Cachorro();


        m.setCorPelo("Caramelo");
        m.setIdade(9);
        m.setMembros(4);
        m.setPeso(17.5f);
        System.out.println(m.toString());

        m.alimentar();
        m.locomover();
        m.emitirSom();
        System.out.println("_____________________________");

        System.out.println("_____________________________");

        r.setCorEscama("Verde");
        r.setIdade(6);
        r.setMembros(5);
        r.setPeso(2.664f);
        System.out.println(r.toString());

        r.alimentar();
        r.locomover();
        r.emitirSom();
        System.out.println("_____________________________");


        p.setCorEscama("Laranja");
        p.setIdade(14);
        p.setMembros(4);
        p.setPeso(0.950f);
        System.out.println(p.toString());

        p.alimentar();
        p.locomover();
        p.emitirSom();

        p.fazerBolhas();

        System.out.println("_____________________________");

        a.setCorPena("Preta");
        a.setIdade(1);
        a.setMembros(4);
        a.setPeso(3.400f);
        System.out.println(a.toString());

        a.alimentar();
        a.locomover();
        a.emitirSom();

        a.fazerNinho();

        System.out.println("_____________________________");

        dog.setCorPelo("Caramelo");
        dog.setIdade(9);
        dog.setMembros(4);
        dog.setPeso(17.5f);
        System.out.println(dog.toString());

        dog.alimentar();
        dog.locomover();
        dog.emitirSom();
        dog.abanarRabo();
        dog.enterrarOsso();


    }


}