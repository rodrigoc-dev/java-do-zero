1.O esqueleto do Java (classe + main) e a regra do nome do arquivo
public class Main {
    public static void main(String[] args){
        System.out.println("Ola Java");
    }
}

o nome do arquivo tem que ser igual ao nome da classe e vice versa
o main é a porta de entrada e o programa começa por ele.

2.O ; no Java
diferente do ponto e vírgula do JS que é opcional, ou seja, você pode colcoar ou não que funcinoa mesmo assim, no java é obrigatório

3.Os 4 tipos que você viu
int(numero inteiro), double(numero com ponto flutuante), String(texto) e boolean(verdadeiro ou falso)

4.A regra do Guardião (o que acontece quando o tipo não bate)
o intellij já identifica o bug antes mesmo de rodar o programa, ou seja, quando tentamos mudar uma variável já declarada atribuindo outro tipo a ela, o probrama dá erro