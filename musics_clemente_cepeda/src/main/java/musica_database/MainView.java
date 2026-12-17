package musica_database;

import java.util.List;
import java.util.Scanner;

public class MainView {

    /**
     * @return
     */
    public String mainMenu() {
        // TODO Auto-generated method stub
        System.out.println("(1) Login");
        System.out.println("(2) Registre");
        System.out.println("(#) Opcio Secreta");
        Scanner sc = new Scanner(System.in);
        String option = sc.nextLine();
        return option;
        //throw new UnsupportedOperationException("Unimplemented method 'mainMenu'");
    }

    public void llistaUsuaris(List<Usuari> list) {
        // Llistat atletas
        System.out.println("Llistat d'atletas: ");
        for (Usuari users : list) {
            System.out.println(users);
        }
    }

    public int codEsport() {
        Scanner llegir = new Scanner(System.in);
        System.out.println("Introdueix l'ID de l'esport per filtrar: ");
        int codi = llegir.nextInt();
        return codi;
    }

    public String[] login(){
        // Formulari atletres,
        System.out.println("Login: ");
        Scanner llegir = new Scanner(System.in);
        System.out.println("DNI: ");
        String dni = llegir.nextLine();
        System.out.println("Contrasenya: ");
        String contra = llegir.nextLine();
        String[] logins = {dni,contra};

        return logins;
    }

    public Usuari registre(){
        // Formulari atletres,
        System.out.println("Registre de nou Usuari: ");
        Scanner llegir = new Scanner(System.in);
        System.out.println("DNI: ");
        String dni = llegir.nextLine();
        System.out.println("Nom: ");
        String nom = llegir.nextLine();
        System.out.println("Cognom: ");
        String cognom = llegir.nextLine();
        System.out.println("Contrasenya: ");
        String contra = llegir.nextLine();

        return new Usuari(dni,nom,cognom,contra);
    }


}
