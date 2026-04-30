public class Main {
    public static void main(String[] args) {
        Funcionario gerente = new Gerente("Carlos", 8000);
        Funcionario Desenvolvedor =
                new Desenvolvedor("Ana", 5000);
        Funcionario Designer =
                new Designer("Jean", 10000);
        System.out.println("===== GERENTE =====");
        gerente.exibirDados();
        gerente.trabalhar();
        System.out.println();
        System.out.println("===== DESENVOLVEDOR =====");
        Desenvolvedor.exibirDados();
        Desenvolvedor.trabalhar();
        System.out.println("===== DESIGNER =====");
        Designer.exibirDados();
        Designer.trabalhar();
    }
}
