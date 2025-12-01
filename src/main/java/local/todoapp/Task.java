package local.todoapp;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public class Task {
    private String title;
    private LocalDate deathLine;
    private boolean erledigt;
    private Prioritaet prioritaet;


    public void setTitle(String title){
        if(title.isEmpty()){
            throw new IllegalArgumentException("Bitte geben sie etwas ein!");
        } else if (title.length() > 50) {
            throw new IllegalArgumentException("Sie haben die maximale Länge von 50 Zeichen übbereschritten");
        }
        else{
            this.title = title;
        }
    }
    public String getTitle(){
        return title;
    }

    public void setErledigt(boolean erledigt){
        this.erledigt = erledigt;
    }
    public boolean getErledigt(){
        return erledigt;
    }

    public void setDeathLine(LocalDate deathLine) {
            this.deathLine = deathLine;
    }
    public LocalDate getDeathLine(){
        return deathLine;
    }
    public void setPrioritaet(Prioritaet prioritaet){
        this.prioritaet = prioritaet;
    }
    public Prioritaet getPrioritaet(){
        return prioritaet;
    }

    public String taskAusgeben(){
        StringBuilder sb = new StringBuilder();
        if(erledigt){

            sb.append(" ✓ " + " | " + getTitle() + " |" + "| " + getDeathLine() + " |" + getPrioritaet() + " |" );
                    }
        else{
            sb.append(" x " + " | " + getTitle() + " |" + "| " + getDeathLine() + " |" + getPrioritaet() + " |" );

        }
        return  sb.toString();
    }
}
