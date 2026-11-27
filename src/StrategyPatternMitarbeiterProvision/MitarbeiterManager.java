package StrategyPatternMitarbeiterProvision;

import java.util.ArrayList;

public class MitarbeiterManager {
    private ArrayList<Mitarbeiter> mitarbeiter;
    private ProvisionsStragegie provisionsStragegie; //der Manager HAT eine Provisionsstrategie

    public MitarbeiterManager(ProvisionsStragegie provisionsStragegie) {
        this.mitarbeiter = new ArrayList<Mitarbeiter>();
        this.provisionsStragegie = provisionsStragegie;
    }
    //im Konstruktor wird eine Strategie mitgegeben, die Liste wird neu erstellt

    public ArrayList<Mitarbeiter> getMitarbeiter() {
        return mitarbeiter;
    }

    public void setMitarbeiter(ArrayList<Mitarbeiter> mitarbeiter) {
        this.mitarbeiter = mitarbeiter;
    }

    public ProvisionsStragegie getProvisionsStragegie() {
        return provisionsStragegie;
    }

    public void setProvisionsStragegie(ProvisionsStragegie provisionsStragegie) {
        this.provisionsStragegie = provisionsStragegie;
    }
    //über den Setter kann ich die Provisionsstrategie auch ändern!

    public void addMitarbeiterToList(Mitarbeiter m) {
        mitarbeiter.add(m);
    }

    public void ausgabeAllerProvisionen() {
        for (Mitarbeiter m : mitarbeiter) {
            if (provisionsStragegie != null) {
                System.out.println(m.name+" hat Provision bekommen: "+provisionsStragegie.provisionsBerechnung(m));
            } else {
                return;
            }
        }
    }
}
