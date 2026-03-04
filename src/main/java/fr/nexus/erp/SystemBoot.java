package fr.nexus.erp;

public class SystemBoot {

    public static boolean checkAccess(int accreditationLevel) {

        if (accreditationLevel < 5) {
            System.out.println("Accès refusé. Niveau insuffisant.");
            return false;
        } else {
            System.out.println("Accès autorisé.");
            return true;
        }
    }

    public static void Etapes() {

        String[] etapes = {
                "Initialisation",
                "Connexion DB",
                "Nettoyage",
                "Export"
        };

        for (String step : etapes) {
            System.out.println("Étape : " + etapes);
        }
    }
}