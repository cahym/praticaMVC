package model;

public class Empregado {
    private final int id;
    private final String nome;
    private final String cargo;
    private final double salario;

    public Empregado(int id, String nome, String cargo, double salario) {
        this.id = id;
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
    }

    public int getId(){return id;}
    public String getNome(){return nome;}
    public String getCargo(){return cargo;}
    public double getSalario(){return salario;}
}
