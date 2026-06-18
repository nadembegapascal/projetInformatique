package service;

import dao.AccesDAO;
import model.Acces;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AccesService {

	private AccesDAO dao;

	public AccesService() {
		dao = new AccesDAO();
	}

	public boolean creer(Acces acces) {
		try {
			return dao.creer(acces);
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<Acces> listerTous() {
		try {
			return dao.listerTous();
		} catch (SQLException e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	public List<Acces> listerParLieu(int idLieu) {
		try {
			return dao.listerParLieu(idLieu);
		} catch (SQLException e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	public List<Acces> listerParType(int idType) {
		try {
			return dao.listerParType(idType);
		} catch (SQLException e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	public List<Acces> rechercher(String critere) {
		try {
			return dao.rechercher(critere);
		} catch (SQLException e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	public Acces trouverParId(int id) {
		try {
			return dao.trouverParId(id);
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

	public boolean modifier(Acces acces) {
		try {
			return dao.modifier(acces);
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean supprimer(int id) {
		try {
			return dao.supprimer(id);
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
}