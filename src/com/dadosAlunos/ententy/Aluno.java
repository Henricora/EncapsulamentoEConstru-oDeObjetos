package com.dadosAlunos.ententy;

public class Aluno {

    //atributos da classe aluno
    private String nome;
    private int idade;
    private double[] notas;

    //pojo dos atributos da classe aluno
    public Aluno(String nome, int idade, double[] notas) {
        this.nome = nome;
        this.idade = idade;
        this.notas = notas;
    }

    //calculo da média do aluno
    public double calcularMedia (){
        double soma = 0;

        for(int i = 0; i < this.notas.length; i++) {
            soma += this.notas[i];
        }

        return soma / notas.length;

    }

    //exibição dos dados dos alunos
    public void exibirNotas() {

        System.out.println("Nome do aluno: " + nome);
        System.out.println("idade do aluno: " + idade);

        System.out.println("notas do " + nome + ": ");
        for(double nota : notas) {
            System.out.println(nota + " ");
        }

        System.out.println("\nMédia: " + calcularMedia());

    }

}

