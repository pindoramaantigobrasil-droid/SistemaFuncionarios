public class Desenvolvedor extends Funcionario {
    public Desenvolvedor(String nome, double salario) {
        super(nome, salario);
    }
    @Override
    public void trabalhar() {
        System.out.println(nome + " está programando em Java.");
    }
}
