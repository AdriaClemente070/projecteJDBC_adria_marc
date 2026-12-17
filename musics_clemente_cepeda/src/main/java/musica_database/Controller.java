package musica_database;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Controller {
	public static void main(String[] args) { 
		Controller controller = new Controller();
		controller.init();
	}

	private void init() {
		MainView mainView = new MainView();

		 SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Usuari.class)
                .buildSessionFactory();

		UsuariHibernatePgDAO userDAO = new UsuariHibernatePgDAO(sessionFactory);

		// mainView.mainMenu()
		String option = mainView.mainMenu();
		// switch option
		switch (option) {
			case "#":
					mainView.llistaUsuaris(userDAO.getAll());
				break;
			
			case "1":
					String[] nouUser = mainView.login();
					boolean correcte = userDAO.login(nouUser[0], nouUser[1]);
					if (correcte == true){
						System.out.println("Login correcte");
					}else{
						System.out.println("Login incorrecte");
					}
				break;
			case "2":
					Usuari nouUserR = mainView.registre();
					boolean nou = userDAO.add(nouUserR);
					if (nou == true){
						System.out.println("Usuari registrat correctament");
					}else{
						System.out.println("Registre incorrecte");
					}
				break;
			default:
				break;
		}

	}
}
