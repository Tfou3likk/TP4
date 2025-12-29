package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import data.Cours;

public class CoursDAO {

	private Connection cn;

	public CoursDAO(String url, String user, String password) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			cn = DriverManager.getConnection(url, user, password);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public CoursDAO() {
		// TODO Auto-generated constructor stub
	}

	public  Cours findById(int id) {
		Cours cour = new Cours();
		
		try {
			String requete = "SELECT * FROM cours WHERE cours_id = ?";
			PreparedStatement pst = cn.prepareStatement(requete);
			pst.setInt(1, id);
			ResultSet rs = pst.executeQuery();
			rs.next();
			cour.setIdCours(rs.getInt("cours_id"));
			cour.setIntitule(rs.getString("intitule"));
			cour.setDuree(rs.getInt("duree"));
			cour.setCoef(rs.getInt("coef"));
			
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		return cour;
	}

	public List<Cours> findAll() {
		
		List<Cours> cours = new ArrayList<>();
		
		try {
			String requete = "SELECT * FROM cours";
			Statement st = cn.createStatement();
			ResultSet rs = st.executeQuery(requete);
			while(rs.next()) {
				Cours cour = new Cours(rs.getInt("cours_id"), rs.getString("intitule"), rs.getInt("coef"), rs.getInt("duree"));
				cours.add(cour);
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
			
		return cours;
		
	}	
	
	public boolean insert(Cours c) {
		int insert = 0;
		
		try {
			String requete = "INSERT INTO cours(intitule, coef, duree) VALUES (?, ?, ?)";
			PreparedStatement pst = cn.prepareStatement(requete);
			pst.setString(1, c.getIntitule());
			pst.setInt(2, c.getCoef());
			pst.setInt(3, c.getDuree());
			insert = pst.executeUpdate();
			
			
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		if(insert ==0) {
			return false;
		}else {
			return true;
		}
	}
	
	public boolean update(Cours c) {
		int update = 0;
		
		try {
			String requete = "UPDATE cours SET intitule = ?, coef = ?, duree = ? WHERE cours_id = ?";
			PreparedStatement pst = cn.prepareStatement(requete);
			pst.setString(1, c.getIntitule());
			pst.setInt(2, c.getCoef());
			pst.setInt(3, c.getDuree());
			pst.setInt(4, c.getIdCours());
			
			
			update = pst.executeUpdate();
			
			
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		if(update ==0) {
			return false;
		}else {
			return true;
		}
	}
	
	public boolean delete(Cours c) {
		int delete = 0;
		
		try {
			String requete = "DELETE FROM cours WHERE cours_id = ?";
			PreparedStatement pst = cn.prepareStatement(requete);
			pst.setInt(1, c.getIdCours());
			delete = pst.executeUpdate();
			
			
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		if(delete ==0) {
			return false;
		}else {
			return true;
		}
	}
	

}
