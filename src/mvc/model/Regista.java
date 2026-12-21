package mvc.model;

public class Regista {

    private int codice;
    private String nome, cognome, nazionalita, anno_di_nascita;

    public Regista(int codice, String nome, String cognome, String nazionalita, String anno_di_nascita) {
        this.codice = codice;
        this.nome = nome;
        this.cognome = cognome;
        this.nazionalita = nazionalita;
        this.anno_di_nascita = anno_di_nascita;
    }

    public int getCodice() {
        return codice;
    }

    public void setCodice(int codice) {
        this.codice = codice;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getNazionalita() {
        return nazionalita;
    }

    public void setNazionalita(String nazionalita) {
        this.nazionalita = nazionalita;
    }

    public String getAnno_di_nascita() {
        return anno_di_nascita;
    }

    public void setAnno_di_nascita(String anno_di_nascita) {
        this.anno_di_nascita = anno_di_nascita;
    }
}
