public class Principal {

    public static void main(String[] args) {

        Cabecalho.mostrar();

        int acertos = 0;

        Questao[] questoes = new Questao[15];

        // QUESTÃO 1
        questoes[0] = new Questao();
        questoes[0].pergunta = "Qual linguagem é usada para Android?";
        questoes[0].opcaoA = "A) Python";
        questoes[0].opcaoB = "B) Java";
        questoes[0].opcaoC = "C) HTML";
        questoes[0].opcaoD = "D) CSS";
        questoes[0].opcaoE = "E) SQL";
        questoes[0].correta = "B";

        // QUESTÃO 2
        questoes[1] = new Questao();
        questoes[1].pergunta = "O que significa CPU?";
        questoes[1].opcaoA = "A) Unidade Central de Processo";
        questoes[1].opcaoB = "B) Unidade Pessoal do Computador";
        questoes[1].opcaoC = "C) Unidade Central de Processamento";
        questoes[1].opcaoD = "D) Unidade de Controle de Processo";
        questoes[1].opcaoE = "E) Unidade de Processamento de Núcleo";
        questoes[1].correta = "C";

        // QUESTÃO 3
        questoes[2] = new Questao();
        questoes[2].pergunta = "Qual linguagem estrutura páginas web?";
        questoes[2].opcaoA = "A) HTML";
        questoes[2].opcaoB = "B) CSS";
        questoes[2].opcaoC = "C) Java";
        questoes[2].opcaoD = "D) Python";
        questoes[2].opcaoE = "E) C++";
        questoes[2].correta = "A";

        // QUESTÃO 4
        questoes[3] = new Questao();
        questoes[3].pergunta = "Qual linguagem estiliza páginas web?";
        questoes[3].opcaoA = "A) HTML";
        questoes[3].opcaoB = "B) Java";
        questoes[3].opcaoC = "C) CSS";
        questoes[3].opcaoD = "D) Python";
        questoes[3].opcaoE = "E) SQL";
        questoes[3].correta = "C";

        // QUESTÃO 5
        questoes[4] = new Questao();
        questoes[4].pergunta = "Qual estrutura repete um bloco de código?";
        questoes[4].opcaoA = "A) if";
        questoes[4].opcaoB = "B) for";
        questoes[4].opcaoC = "C) class";
        questoes[4].opcaoD = "D) import";
        questoes[4].opcaoE = "E) package";
        questoes[4].correta = "B";

        // QUESTÃO 6
        questoes[5] = new Questao();
        questoes[5].pergunta = "Qual dispositivo armazena dados permanentemente?";
        questoes[5].opcaoA = "A) RAM";
        questoes[5].opcaoB = "B) HD";
        questoes[5].opcaoC = "C) Cache";
        questoes[5].opcaoD = "D) CPU";
        questoes[5].opcaoE = "E) Registrador";
        questoes[5].correta = "B";

        // QUESTÃO 7
        questoes[6] = new Questao();
        questoes[6].pergunta = "Qual empresa criou o Java?";
        questoes[6].opcaoA = "A) Microsoft";
        questoes[6].opcaoB = "B) Sun Microsystems";
        questoes[6].opcaoC = "C) Apple";
        questoes[6].opcaoD = "D) Google";
        questoes[6].opcaoE = "E) IBM";
        questoes[6].correta = "B";

        // QUESTÃO 8
        questoes[7] = new Questao();
        questoes[7].pergunta = "Qual comando é usado para decisão?";
        questoes[7].opcaoA = "A) for";
        questoes[7].opcaoB = "B) while";
        questoes[7].opcaoC = "C) if";
        questoes[7].opcaoD = "D) loop";
        questoes[7].opcaoE = "E) class";
        questoes[7].correta = "C";

        // QUESTÃO 9
        questoes[8] = new Questao();
        questoes[8].pergunta = "Qual é o cérebro do computador?";
        questoes[8].opcaoA = "A) RAM";
        questoes[8].opcaoB = "B) HD";
        questoes[8].opcaoC = "C) CPU";
        questoes[8].opcaoD = "D) Fonte";
        questoes[8].opcaoE = "E) GPU";
        questoes[8].correta = "C";

        // QUESTÃO 10
        questoes[9] = new Questao();
        questoes[9].pergunta = "Qual linguagem é orientada a objetos?";
        questoes[9].opcaoA = "A) Java";
        questoes[9].opcaoB = "B) HTML";
        questoes[9].opcaoC = "C) CSS";
        questoes[9].opcaoD = "D) SQL";
        questoes[9].opcaoE = "E) XML";
        questoes[9].correta = "A";

        // QUESTÃO 11
        questoes[10] = new Questao();
        questoes[10].pergunta = "Qual comando imprime na tela em Java?";
        questoes[10].opcaoA = "A) print()";
        questoes[10].opcaoB = "B) echo()";
        questoes[10].opcaoC = "C) System.out.println()";
        questoes[10].opcaoD = "D) write()";
        questoes[10].opcaoE = "E) show()";
        questoes[10].correta = "C";

        // QUESTÃO 12
        questoes[11] = new Questao();
        questoes[11].pergunta = "Qual símbolo inicia comentário em Java?";
        questoes[11].opcaoA = "A) //";
        questoes[11].opcaoB = "B) #";
        questoes[11].opcaoC = "C) --";
        questoes[11].opcaoD = "D) **";
        questoes[11].opcaoE = "E) !!";
        questoes[11].correta = "A";

        // QUESTÃO 13
        questoes[12] = new Questao();
        questoes[12].pergunta = "Qual estrutura executa enquanto condição é verdadeira?";
        questoes[12].opcaoA = "A) if";
        questoes[12].opcaoB = "B) for";
        questoes[12].opcaoC = "C) while";
        questoes[12].opcaoD = "D) class";
        questoes[12].opcaoE = "E) switch";
        questoes[12].correta = "C";

        // QUESTÃO 14
        questoes[13] = new Questao();
        questoes[13].pergunta = "Qual linguagem é usada para banco de dados?";
        questoes[13].opcaoA = "A) Java";
        questoes[13].opcaoB = "B) Python";
        questoes[13].opcaoC = "C) SQL";
        questoes[13].opcaoD = "D) HTML";
        questoes[13].opcaoE = "E) CSS";
        questoes[13].correta = "C";

        // QUESTÃO 15
        questoes[14] = new Questao();
        questoes[14].pergunta = "Qual componente executa instruções?";
        questoes[14].opcaoA = "A) RAM";
        questoes[14].opcaoB = "B) HD";
        questoes[14].opcaoC = "C) CPU";
        questoes[14].opcaoD = "D) Teclado";
        questoes[14].opcaoE = "E) Monitor";
        questoes[14].correta = "C";

        // LOOP PARA EXECUTAR TODAS
        for(int i = 0; i < questoes.length; i++) {

            questoes[i].escrevaQuestao();

            String resposta = questoes[i].leiaResposta();

            if(questoes[i].isCorreta(resposta)) {
                acertos++;
            }
        }

        // RESULTADO FINAL
        System.out.println("=================================");
        System.out.println("Você acertou: " + acertos);

        double media = (acertos / 15.0) * 100;
        System.out.printf("Média: %.2f%%\n", media);

        System.out.println("Obrigado por participar!");
    }
}