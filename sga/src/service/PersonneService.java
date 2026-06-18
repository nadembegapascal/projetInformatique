package service;

import dao.PersonneDAO;
import model.Personne;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PersonneService {

	private PersonneDAO personneDAO;

	public PersonneService() {
		personneDAO = new PersonneDAO();
	}

	public boolean creerPersonne(Personne p) {
		try {
			return personneDAO.creer(p);
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<Personne> getToutesLesPersonnes() {
		try {
			return personneDAO.listerToutes();
		} catch (SQLException e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	public List<Personne> getPersonnesActives() {
		try {
			return personneDAO.listerActives();
		} catch (SQLException e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	public Personne rechercherParId(int id) {
		try {
			return personneDAO.trouverParId(id);
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

	public List<Personne> rechercher(String critere) {
		try {
			return personneDAO.rechercher(critere);
		} catch (SQLException e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	public boolean modifierPersonne(Personne p) {
		try {
			return personneDAO.modifier(p);
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean desactiverPersonne(int id) {
		try {
			return personneDAO.desactiver(id);
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
}