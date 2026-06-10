package Sistema_conta_usuario.Entities;

public class PlanoPremium extends ContaStreaming {
    private String qualidadeVideo;
    private int limiteTelas;
    private boolean permiteDownload;

    public PlanoPremium(String nomeUsuario, String email) {
        super(nomeUsuario, email, TipoPlano.PREMIUM.getPrecoBase());
        this.qualidadeVideo = TipoPlano.PREMIUM.getQualidadeVideo();
        this.limiteTelas = TipoPlano.PREMIUM.getLimiteTelas();
        this.permiteDownload = true; // Bônus padrão do Premium
    }

    @Override
    public String toString() {
        String downloadStatus = permiteDownload ? "Ativo" : "Inativo";
        return super.toString() + "\n" +
                "Plano: Premium\n" +
                "Qualidade Máxima: " + qualidadeVideo + "\n" +
                "Limite de Telas: " + limiteTelas + "\n" +
                "Download Offline: " + downloadStatus;
    }
}

