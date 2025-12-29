package metier;

import java.util.List;

import dao.CoursDAO;
import data.Cours;

public class CoursMetier {
	
	public Cours rechercher(int id) {
		
		return CoursDAO.findById(id);
		
	}
	
	public List<Cours> lister(){
		
		return CoursDAO.findAll();
	}
	
	public boolean ajouter(Cours c) {
		
		return CoursDAO.insert(c);
	}
	
	public boolean modifier(Cours c) {
		
		return CoursDAO.update(c);
	}
	
	public boolean supprimer(Cours c) {
		
		return CoursDAO.delete(c);
	}

}
