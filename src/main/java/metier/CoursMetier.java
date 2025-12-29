package metier;

import java.util.List;

import dao.CoursDAO;
import data.Cours;

public class CoursMetier {
	
	CoursDAO coursDAO;
	
	public Cours rechercher(int id) {
		
		return coursDAO.findById(id);
		
	}
	
	public List<Cours> lister(){
		
		return coursDAO.findAll();
	}
	
	public boolean ajouter(Cours c) {
		
		return coursDAO.insert(c);
	}
	
	public boolean modifier(Cours c) {
		
		return coursDAO.update(c);
	}
	
	public boolean supprimer(Cours c) {
		
		return coursDAO.delete(c);
	}

}
