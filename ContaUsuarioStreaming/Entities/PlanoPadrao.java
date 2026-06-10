package Sistema_conta_usuario.Entities;

public class PlanoPadrao extends ContaStreaming {
    private String qualidadeVideo;
    private int limiteTelas;

    public PlanoPadrao(String nomeUsuario, String email) {
        super(nomeUsuario, email, TipoPlano.PADRAO.getPrecoBase());
        this.qualidadeVideo = TipoPlano.PADRAO.getQualidadeVideo();
        this.limiteTelas = TipoPlano.PADRAO.getLimiteTelas();
    }

    @Override
    public String toString() {
        return super.toString() + "\n" +
                "Plano: Padrão\n" +
                "Qualidade Máxima: " + qualidadeVideo + "\n" +
                "Limite de Telas: " + limiteTelas;
    }
}

