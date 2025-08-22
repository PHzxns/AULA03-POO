public class Main {
    public static void main(String args[]) {

        Professor prof1 = new Professor("Marcio", 15, 15, 4700.00);
        prof1.fazAniversario();
        prof1.recebeSalario();
        System.out.println(prof1.getIdade());

        Aluno a1 = new Aluno("Joao", 23, "Arquitetura", 8.0, 200);
        a1.fazAniversario();
        a1.verificaAprovacao();
        a1.pagaMensalidade();
        System.out.println(a1.getIdade());

        Aluno a2 = new Aluno("Pietra", 19, "TADS", 10, 500);
        a2.fazAniversario();
        a2.verificaAprovacao();
        a2.pagaMensalidade();
        System.out.println(a2.getIdade());

    }

}