public class Cliente {

    private String nome;
    private String cpf;
    private String email;
    private int idade;

    public Cliente(String nome, String cpf, String email, int idade) {

        if (nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        }
        if (nome.trim().length() < 3) {
            throw new IllegalArgumentException("Nome deve ter ao menos 3 caracteres.");
        }

        if (!validarCpf(cpf)) {
            throw new IllegalArgumentException("CPF inválido.");
        }
        if (!validarEmail(email)) {
            throw new IllegalArgumentException("E-mail inválido.");
        }

        if (idade < 18) {
            throw new IllegalArgumentException("O cliente deve ser maior de 18 anos.");
        }

        this.nome  = nome.trim();
        this.cpf   = cpf.replaceAll("[^0-9]", "");
        this.email = email.toLowerCase().trim();
        this.idade = idade;
    }

    private boolean validarCpf(String cpf) {
        if (cpf == null) return false;
        String apenasDigitos = cpf.replaceAll("[^0-9]", "");

        return apenasDigitos.length() == 11;
    }

    private boolean validarEmail(String email) {
        if (email == null) return false;
        return email.matches("^[\\w. +-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    }

    public String getNome()  { return nome;  }
    public String getCpf()   { return cpf;   }
    public String getEmail() { return email; }
    public int    getIdade() { return idade; }

    @Override
    public String toString() {
        return String.format("Cliente[nome=%s, cpf=%s, email=%s, idade=%d]",
                nome, cpf, email, idade);
    }
}
