package musica_database;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuaris")


public class Usuari  {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "dni")
    private String dni;

    @Column(name = "nom")
    private String name;

    @Column(name = "cognom")
    private String surname;

    @Column(name = "contrasenya")
    private String contra;

    public String getDNI(){
        return dni;
    }

    public String getContra(){
        return contra;
    }
    public void setContra(String ncontra){
        this.contra = ncontra;
    }
	
	public Usuari(String ndni, String nname, String nsurname, String ncontra) {
		this.dni=ndni;
        this.name=nname;
        this.surname=nsurname;
        this.contra=ncontra;

	}
    public Usuari(String ndni, String ncontra) {
        this.dni=ndni;
        this.contra=ncontra;
    }
    public Usuari() {
    }
    @Override
    public String toString() {
        return "DNI: " + dni + "| Nom: " + name + " | Cognom: " + surname;
    }
}
