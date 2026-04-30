public abstract class Funcionario {
    protected String nome;
    protected double salario;
    // Construtor
    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }
    // Método abstrato
    public abstract void trabalhar();
    // Método comum
    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Salário: R$ " + salario);
    }
}