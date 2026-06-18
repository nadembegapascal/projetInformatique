package service;

import dao.BadgeDAO;
import model.Badge;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BadgeService {

	private BadgeDAO badgeDAO;

	public BadgeService() {
		badgeDAO = new BadgeDAO();
	}

	public boolean creerBadge(Badge badge) {
		try {
			return badgeDAO.creer(badge);
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<Badge> getTousLesBadges() {
		try {
			return badgeDAO.listerTous();
		} catch (SQLException e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	public List<Badge> getBadgesActifs() {
		try {
			return badgeDAO.listerActifs();
		} catch (SQLException e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	public Badge rechercherBadge(String numero) {
		try {
			return badgeDAO.trouverParNumero(numero);
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

	public boolean changerStatut(String numero, String statut) {
		try {
			return badgeDAO.changerStatut(numero, statut);
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean supprimerBadge(String numero, String motif) {
		try {
			return badgeDAO.supprimer(numero, motif);
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
}