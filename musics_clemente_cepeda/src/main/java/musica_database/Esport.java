package musica_database;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "deportes")
public class Esport {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod")
    private int id;

    @Column(name = "nombre")
    private String esport;
	
	public Esport(String nesport, int nid) {
		this.esport=nesport;
        this.id = nid;
	}

	public Esport(String nesport){
		this.esport=nesport;
	}
    public Esport(){
        
    }

	@Override
    public String toString() {
        return "Esport: " + esport + ", ID: " + id;
    }

}
