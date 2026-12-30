//===========================
//Define o pacote ao qual esta classe pertence
//Pacotes são usados para organizar classes relacionadas em grupos lógicos
//Neste caso, o nome do pacote é "if_2"
package if_2;

//===========================
//Declaração da classe pública chamada "IF_Exemplo_1"
//A palavra-chave "public" indica que a classe pode ser acessada por outras classes em qualquer lugar do programa
//O nome da classe "IF_Exemplo_1" deve coincidir exatamente com o nome do arquivo Java (IF_Exemplo_1.java)
public class IF_Exemplo_1 {

 // ===========================================
 // Método principal "main"
 // Este é o ponto de entrada do programa Java
 // A execução do programa começa por este método
 // "public" permite que qualquer sistema externo possa executá-lo
 // "static" significa que não é necessário instanciar a classe para executá-lo
 // "void" indica que este método não retorna nenhum valor
 // "String[] args" permite receber argumentos da linha de comando, se fornecidos
 public static void main(String[] args) {

     // ===========================================
     // Declara e inicializa uma variável inteira chamada "idade"
     // O valor atribuído à variável é 20
     // Esta variável será usada para verificar se a pessoa é maior de idade
     int idade = 20;

     // ===========================================
     // Início de uma estrutura condicional if - Se
     // A condição "idade >= 18" verifica se a idade é maior ou igual a 18
     // Se essa condição for verdadeira, o bloco dentro do if será executado
     if (idade >= 18) {

         // ===========================================
         // Imprime no console a mensagem "Você é maior de idade."
         // Este comando será executado **somente** se a condição anterior (idade >= 18) for verdadeira
         System.out.println("Você é maior de idade.");
         
     }

     // ===========================================
     // Fim do bloco if
     // Caso a condição (idade >= 18) fosse falsa, o bloco acima seria ignorado
     // Nenhum comando será executado neste caso, pois não existe um bloco "else"
     
 }
}

