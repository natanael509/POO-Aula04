package br.org.catolicasc.empresa;

public class Main {

	public static void main(String[] args) {
		
        // Criando funcionário utilizando o construtor com nome
        Funcionario f1 = new Funcionario("João Silva");
        f1.setDepartamento("TI");
        f1.setSalario(3500.00);
        f1.setDataEntrada("01/02/2024");
        f1.setRg("12.345.678-9");

        // Criando segundo funcionário
        Funcionario f2 = new Funcionario("Maria Souza");
        f2.setSalario(5000.00);

        // Testando a bonificação
        f1.bonifica(500.00);

        // Exibindo dados de f1
        System.out.println("ID: " + f1.getIdentificador());
        System.out.println("Nome: " + f1.getNome());
        System.out.println("Salário Atualizado: " + f1.getSalario());
        System.out.println("Está na empresa? " + f1.isEstaNaEmpresa());

        System.out.println("-----------------------------");

        // Exibindo dados de f2
        System.out.println("ID: " + f2.getIdentificador());
        System.out.println("Nome: " + f2.getNome());
        System.out.println("Salário: " + f2.getSalario());
    }
}