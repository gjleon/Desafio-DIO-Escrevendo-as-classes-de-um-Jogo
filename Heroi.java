public class Heroi {
    private String nome;
    private int idade;
    private String classe;

    public Heroi() {
    }

    public Heroi(String nome, int idade, String classe) {
        this.nome = nome;
        this.idade = idade;
        this.classe = classe;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    public void atacar(){
        switch (this.classe) {
            case "mago" -> System.out.println("o " + this.classe + " atacou usando magia");
            case "guerreiro" -> System.out.println("o " + this.classe + " atacou usando espada");
            case "monge" -> System.out.println("o " + this.classe + " atacou usando artes marciais");
            case "ninja" -> System.out.println("o " + this.classe + " atacou usando shuriken");
        }
    }
}
