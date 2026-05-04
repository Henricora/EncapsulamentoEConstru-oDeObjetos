import com.dadosAlunos.ententy.Aluno;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a quantidade de alunos deseja cadastrar: ");
        int n = sc.nextInt();
        sc.nextInt();

        Aluno[] alunos = new Aluno[n];

        System.out.print("Quantas provas foram feitas no ano?: ");
        int qntdNotas = sc.nextInt();
        sc.nextLine();


        for (int i = 0; i < n; i++) {
            System.out.println("\n Aluno " + (i + 1));

            System.out.println("Nome: ");
            String nome = sc.nextLine();

            System.out.println("Idade: ");
            int idade = sc.nextInt();

            double[] notas = new double[qntdNotas];
            for (int j = 0; j < qntdNotas; j++) {
                do {
                    System.out.println("Digite a nota: " + (j + 1) + ": ");
                    notas[j] = sc.nextDouble();

                    if (notas[j] < 0 || notas[j] > 10) ;
                    {
                        System.out.println("Nota invalida!Por favor tente novamente!");
                    }

                } while (notas[j] < 0 || notas[j] > 10);

                alunos[i] = new Aluno(nome, idade, notas);
                sc.nextLine();
            }

            System.out.println("\n---- RESULTADOS ----");

            for (Aluno aluno : alunos) {
                aluno.exibirNotas();
        }
                System.out.println("------------");

        }

    sc.close();
    }
}