public class Main {
    public static void main(String[] args) {
        Heroi mago = new Heroi("Elminster",23, "mago");
        Heroi guerreiro = new Heroi("Robs",26, "guerreiro");
        Heroi monge = new Heroi("Jurandir",21, "monge");
        Heroi ninja  = new Heroi("Naruto ",19, "ninja");

        System.out.println("vamos heróis ataquem o vilão");
        mago.atacar();
        guerreiro.atacar();
        monge.atacar();
        ninja.atacar();
        System.out.println("O vilão foi derrotado !!!");
    }
}
