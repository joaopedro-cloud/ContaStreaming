package Sistema_conta_usuario.Entities;

public abstract class ContaStreaming {
    private String nomeUsuario;
    private String email;
    private double precoBase;


    public ContaStreaming(String nomeUsuario, String email, double precoBase) {
        this.nomeUsuario = nomeUsuario;
        this.email = email;
        this.precoBase = precoBase;
    }


    public String getNomeUsuario() { return nomeUsuario; }
    public void setNomeUsuario(String nomeUsuario) { this.nomeUsuario = nomeUsuario; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public double getPrecoBase() { return precoBase; }
    public void setPrecoBase(double precoBase) { this.precoBase = precoBase; }

    @Override
    public String toString() {
        return "=== RECIBO DE ASSINATURA ===\n" +
                "Usuário: " + nomeUsuario + "\n" +
                "E-mail: " + email + "\n" +
                "Valor Mensal: R$ " + String.format("%.2f", precoBase);
    }
}

