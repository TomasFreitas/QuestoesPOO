package Lista07;

class IdadeInvalidaException extends Exception {
    public IdadeInvalidaException(String mensagem) {
        super(mensagem);
    }
}

class Pessoa {
    private int idade;

    public void definirIdade(int idade) throws IdadeInvalidaException {
        if (idade < 0 || idade > 150) {
            throw new IdadeInvalidaException("Idade inválida: " + idade + ". Deve estar entre 0 e 150.");
        }
        this.idade = idade;
    }

    public int getIdade() {
        return idade;
    }
}

public class ValidadorIdade {
    public static void main(String[] args) {
        Pessoa p = new Pessoa();

        try {
            p.definirIdade(20);
            System.out.println("Idade válida definida: " + p.getIdade());

            p.definirIdade(-3);
        } catch (IdadeInvalidaException e) {
            System.out.println("Falha ao definir idade: " + e.getMessage());
        }
    }
}
