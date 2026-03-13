public class ExemploAluno {

           //metodo main
    public static void main(String[] args) {

          //Criar um objeto do tipo aluno

        Aluno estudante = new Aluno();
        //Atribuir valores para todos os atributos dos alunos

        estudante.id = 1503;
        estudante.matriculado = true;
        estudante.idade = 17;
        estudante.nomeCurso = "Analise e Desenvolvimento de Sistemas";
        estudante.turma = 'V';
        estudante.nome = "Lucas";
        estudante.valorMensalidade = 2600;

        //Exibir os valores dos atributos do objeto aluno

        System.out.println("Nome do estudante:  " + estudante.nome) ;
        System.out.println("ID:  " + estudante.id);
        System.out.println("Estado da matrícula:  " +estudante.matriculado);
        System.out.println("Idade do estudante:  " + estudante.idade);
        System.out.println("Curso:  " +estudante.nomeCurso + ", Turma 1TDSP" + estudante.turma);
        System.out.println("Valor da Mensalidade:  " + estudante.valorMensalidade);

        //Criar um OUTRO objeto aluno, atribuir valores para 2 propriedades e exibir os valores

        Aluno formando = new Aluno();
        //Atribuir valores para todos os atributos dos alunos
        formando.nome = "Robson";
        formando.valorMensalidade = 3500;

        //Exibir os valores dos atributos do objeto aluno
        System.out.println("Nome do formando:  " + formando.nome);
        System.out.println("Valor da mensalidade do formando:  " + formando.valorMensalidade);

    }

}
