package br.org.catolicasc.empresa;

public class Funcionario {

    // Atributo estático para gerar o identificador único
    private static int proximoIdentificador = 1;

    // Atributos privados (Encapsulamento)
    private int identificador;
    private String nome;
    private String departamento;
    private double salario;
    private String dataEntrada;
    private String rg;
    private boolean estaNaEmpresa;

    // Construtor Padrão
    public Funcionario() {
        this.identificador = Funcionario.proximoIdentificador++;
        this.estaNaEmpresa = true;
    }

    // Construtor Opcional (recebendo o nome)
    public Funcionario(String nome) {
        this(); // Chama o construtor padrão para atribuir o identificador e status
        this.nome = nome;
    }

    // Métodos de Regra de Negócio
    public void bonifica(double aumento) {
        if (aumento > 0) {
            this.salario += aumento;
        }
    }

    public void demite() {
        this.estaNaEmpresa = false;
    }

    // --- Getters e Setters ---

    public int getIdentificador() {
        return identificador;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario >= 0) {
            this.salario = salario;
        }
    }

    public String getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(String dataEntrada) {
        this.dataEntrada = dataEntrada;
    }

    public String getRg() {
        return rg;
    }

    public void setRg(String rg) {
        this.rg = rg;
    }

    public boolean isEstaNaEmpresa() {
        return estaNaEmpresa;
    }
}