package mg.scolarite.preinscription.service.ocr;

public class OcrResult 
{
    private String texte;
    private String texteNettoye;

    public OcrResult() {}

    public OcrResult(String texte) 
    {
        this.texte = texte;
        this.texteNettoye = nettoyer(texte);
    }

    private String nettoyer(String t) {
        if (t == null) return "";
        return t
            .replaceAll("\\s+", " ")
            .trim();
    }

    public String getTexte() { return texte; }
    public void setTexte(String texte) { this.texte = texte; }

    public String getTexteNettoye() { return texteNettoye; }
    public void setTexteNettoye(String t) { this.texteNettoye = t; }
}