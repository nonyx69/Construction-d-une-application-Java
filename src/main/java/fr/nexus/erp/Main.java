package fr.nexus.erp;

public class Main {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println("Demarage");
        System.out.println("=====================================");

        int niveauUser = 6;

        if (!SystemBoot.checkAccess(niveauUser)) {
            System.out.println("Arrêt du programme.");
            return;
        }

        SystemBoot.Etapes();

        System.out.println("=====================================");
        System.out.println("Lancement Spark");
        System.out.println("=====================================");

        DataEngine.runPipeline();
    }
}