package controller;

import model.Acces;
import service.AccesService;

import java.util.List;

public class AccesController {

	private AccesService service;

	public AccesController() {
		service = new AccesService();
	}

	public boolean creer(Acces acces) {
		return service.creer(acces);
	}

	public List<Acces> listerTous() {
		return service.listerTous();
	}

	public List<Acces> listerParLieu(int idLieu) {
		return service.listerParLieu(idLieu);
	}

	public List<Acces> listerParType(int idType) {
		return service.listerParType(idType);
	}

	public List<Acces> rechercher(String critere) {
		return service.rechercher(critere);
	}

	public Acces trouverParId(int id) {
		return service.trouverParId(id);
	}

	public boolean modifier(Acces acces) {
		return service.modifier(acces);
	}

	public boolean supprimer(int id) {
		return service.supprimer(id);
	}
}