package controller;

import model.TypeAcces;
import service.TypeAccesService;

import java.util.List;

public class TypeAccesController {

	private TypeAccesService service;

	public TypeAccesController() {
		service = new TypeAccesService();
	}

	public boolean creer(TypeAcces t) {
		return service.creer(t);
	}

	public List<TypeAcces> listerTous() {
		return service.listerTous();
	}

	public TypeAcces trouverParId(int id) {
		return service.trouverParId(id);
	}

	public boolean modifier(TypeAcces t) {
		return service.modifier(t);
	}

	public boolean supprimer(int id) {
		return service.supprimer(id);
	}
}