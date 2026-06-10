package Sistema_conta_usuario.Entities;

public enum TipoPlano {
    PADRAO(30.00, 2, "Full HD"),
    PREMIUM(50.00, 4, "4K Ultra HD");

    private final double precoBase;
    private final int limiteTelas;
    private final String qualidadeVideo;


    TipoPlano(double precoBase, int limiteTelas, String qualidadeVideo) {
        this.precoBase = precoBase;
        this.limiteTelas = limiteTelas;
        this.qualidadeVideo = qualidadeVideo;
    }


    public double getPrecoBase() { return precoBase; }
    public int getLimiteTelas() { return limiteTelas; }
    public String getQualidadeVideo() { return qualidadeVideo; }
}

