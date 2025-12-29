package data;

public class Cours {
	
	private int idCours;
	private String intitule;
	private int coef;
	private int duree;
	
	
	public Cours() {
		super();
	}
	public Cours(int idCours, String intitule, int coef, int duree) {
		super();
		this.idCours = idCours;
		this.intitule = intitule;
		this.coef = coef;
		this.duree = duree;
	}
	
	
	public int getIdCours() {
		return idCours;
	}
	public void setIdCours(int idCours) {
		this.idCours = idCours;
	}
	public String getIntitule() {
		return intitule;
	}
	public void setIntitule(String intitule) {
		this.intitule = intitule;
	}
	public int getCoef() {
		return coef;
	}
	public void setCoef(int coef) {
		this.coef = coef;
	}
	public int getDuree() {
		return duree;
	}
	public void setDuree(int duree) {
		this.duree = duree;
	}
	
	

}
