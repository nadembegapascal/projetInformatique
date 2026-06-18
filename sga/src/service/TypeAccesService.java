package service;

import dao.TypeAccesDAO;
import model.TypeAcces;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TypeAccesService {

	private TypeAccesDAO dao;

	public TypeAccesService() {
		dao = new TypeAccesDAO();
	}

	public boolean creer(TypeAcces t) {
		try {
			return dao.creer(t);
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<TypeAcces> listerTous() {
		try {
			return dao.listerTous();
		} catch (SQLException e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	public TypeAcces trouverParId(int id) {
		try {
			return dao.trouverParId(id);
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

	public boolean modifier(TypeAcces t) {
		try {
			return dao.modifier(t);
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