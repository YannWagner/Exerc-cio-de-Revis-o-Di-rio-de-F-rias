public class AtividadeDeFerias {

    private String descricao;
    private double nota;
    private String tag;

    public AtividadeDeFerias(String descricao, double nota, String tag) {
        this.descricao = descricao;
        this.nota = nota;
        this.tag = tag;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getNota() {
        return nota;
    }

    public String getTag() {
        return tag;
    }

    public String toString() {
        return descricao + " | Nota: " + nota + " | Tag: " + tag;
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof AtividadeDeFerias)) return false;

        AtividadeDeFerias a = (AtividadeDeFerias) obj;

        return descricao.equals(a.descricao) &&
                tag.equals(a.tag) &&
                nota == a.nota;
    }

    public int hashCode() {
        return descricao.hashCode() + tag.hashCode();
    }
}