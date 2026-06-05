import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
        public static void main(String[] args) {
                    do {


                         switch (choix) {
                case 1:
                   
                    break;
                case 2:
           System.out.print("Entrez le titre de la tâche : ");
                    String titre = clavier.nextLine();
                    System.out.print("Entrez la description de la tâche : ");
                    String description = clavier.nextLine();
                    gestionnaire.ajouterTache(titre, description);

                    break;
                case 3:
           
                    break;
                 case 4:
           
                    break;
                case 5:
                    System.out.println("Merci d'avoir utilisé To Do List. Au revoir!");  
                    break;
                default:
                    System.out.println("Option invalide. Veuillez choisir un chiffre entre 1 et 5.");
                } while (choix != 5);
        clavier.close();
                }

}

}
public gestion_de_tache() {
        this.listeTaches = new ArrayList<>();
        this.compteurId = 1;
    }

    public void ajouterTache(String titre, String description) {
        Tache nouvelleTache = new Tache(compteurId, titre, description, false);
        listeTaches.add(nouvelleTache);
        System.out.println("Tache " + compteurId +" ajouté avec succes");
        compteurId++;
    }