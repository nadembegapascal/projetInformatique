package service;

import java.sql.SQLException;

import dao.LieuDAO;

import model.Lieu;

import java.util.List;

public class LieuService {

	private LieuDAO lieuDAO;

	public LieuService() {
		lieuDAO = new LieuDAO();
	}

	public boolean ajouterLieu(Lieu lieu) {
		try {
			return lieuDAO.creer(lieu);
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<Lieu> getTousLesLieux() throws SQLException {
		return lieuDAO.listerTous();
	}

	public Lieu rechercherLieu(int id) throws SQLException {
		return lieuDAO.trouverParId(id);
	}

	public boolean modifierLieu(Lieu lieu) {
		try {
			return lieuDAO.modifier(lieu);
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean supprimerLieu(int id) {
		try {
			return lieuDAO.supprimer(id);
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
}