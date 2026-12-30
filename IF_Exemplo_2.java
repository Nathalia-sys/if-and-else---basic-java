//===========================
//Define o pacote ao qual esta classe pertence
//Pacotes são usados para organizar classes em grupos lógicos, facilitando a manutenção do código
//Neste caso, o pacote é chamado "if_2"
package if_2;

/*
* ================================================
* BLOCO DE COMENTÁRIO EXPLICATIVO DO PROGRAMA
* Este programa tem como objetivo classificar a situação de um aluno com base em sua nota.
* As regras definidas são:
* - Se a nota for maior ou igual a 7, o aluno está "Aprovado".
* - Se a nota for maior ou igual a 5 e menor que 7, o aluno está "Em recuperação".
* - Se a nota for menor que 5, o aluno está "Reprovado".
* ================================================
*/

//===========================
//Declaração da classe pública chamada "IF_Exemplo_2"
//A palavra-chave "public" indica que esta classe pode ser acessada de qualquer outro lugar do programa
//O nome da classe deve coincidir com o nome do arquivo .java (no caso: IF_Exemplo_2.java)
public class IF_Exemplo_2 {

	 // ===========================================
	 // Método principal "main" — ponto de entrada do programa
	 // Toda aplicação Java inicia sua execução por este método
	 // public → pode ser chamado de fora da classe
	 // static → não precisa instanciar a classe para executá-lo
	 // void → não retorna nenhum valor
	 // String[] args → permite receber argumentos da linha de comando
	 public static void main(String[] args) {
	
	     // ===========================================
	     // Declaração e inicialização de uma variável do tipo double chamada "nota"
	     // Esta variável armazena a nota do aluno
	     // O valor atribuído aqui é 6.0, que será usado para verificar a situação do aluno
	     double nota = 6.0;
	
	     // ===========================================
	     // Início da estrutura condicional "if"
	     // Aqui verificamos se a nota do aluno é maior ou igual a 7
	     // Se esta condição for verdadeira, o aluno está aprovado
	     // if - SE
	     if (nota >= 7) {
	
	         // ========================================================
	         // Este bloco será executado apenas se a condição (nota >= 7) for verdadeira
	         // Imprime no console a mensagem "Aluno aprovado!"
	         System.out.println("Aluno aprovado!");
	
	     // ========================================================
	     // "else if" — Segunda verificação, feita apenas se a primeira condição (nota >= 7) for falsa
	     // Aqui verificamos se a nota é maior ou igual a 5
	     // Como a primeira condição já foi descartada, sabemos que a nota é menor que 7
	     // Então, se for maior ou igual a 5, o aluno está em recuperação
	     // else if - Senão se
	     } else if (nota >= 5) {
	
	         // ========================================================
	         // Este bloco será executado apenas se a nota for >= 5 E < 7
	         // Imprime no console a mensagem "Aluno em recuperação."
	         System.out.println("Aluno em recuperação.");
	
	     // ========================================================
	     // "else" — executado somente se todas as condições anteriores forem falsas
	     // Aqui, sabemos que a nota é menor que 5, pois:
	     // - A primeira verificação (nota >= 7) falhou
	     // - A segunda verificação (nota >= 5) também falhou
	     } else {
	
	         // ========================================================
	         // Este bloco será executado se a nota for menor que 5
	         // Imprime no console a mensagem "Aluno reprovado."
	         System.out.println("Aluno reprovado.");
	         
	     }
	
	     // ========================================================
	     // Fim do método main e do bloco de lógica condicional
	     
	 }
	
	 // ========================================================
	 // Fim da classe "IF_Exemplo_2"
}

