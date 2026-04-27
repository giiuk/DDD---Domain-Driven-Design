package classe_atributo;

import java.util.Objects;
import java.util.Scanner;

public class ProgramaAluno {
    static void main() {
        Scanner ler = new Scanner(System.in);

        Aluno[] listaAluno = new Aluno[10];

        for(int i = 0; i < 5; i++){
            Aluno a = new Aluno();

            System.out.printf("Digite o RA do %d aluno:  " ,i+1);
            a.ra = ler.nextInt();

            System.out.printf("Digite o nome do %d aluno:  ",i+1);
            a.nome = ler.next();

            for (int m = 0; m < 6; m++) {
                System.out.printf("Digite a sigla da %d matéria:  ", m + 1);
                a.materias = ler.next();
            }

            System.out.printf("Digite o periodo do %d aluno:  ",i+1);
            a.periodo = ler.next();

            listaAluno[i] = a;

        }

        for (int i = 0; i < 5; i++){
            if (Objects.equals(listaAluno[i].periodo, "Noite") || Objects.equals(listaAluno[i].periodo, "noite")){
                System.out.printf(listaAluno[i].nome);
            }
        }

    }
}
