package controller;

import model.Personne;
import service.PersonneService;

import java.util.List;

public class PersonneController {

	private PersonneService personneService;

	public PersonneController() {
		personneService = new PersonneService();
	}

	public void creerPersonne(Personne personne) {
		personneService.creerPersonne(personne);
	}

	public void modifierPersonne(Personne personne) {
		personneService.modifierPersonne(personne);
	}

	public void desactiverPersonne(int id) {
		personneService.desactiverPersonne(id);
	}

	public List<Personne> getToutesLesPersonnes() {
		return personneService.getToutesLesPersonnes();
	}

	public Personne rechercherParId(int id) {
		return personneService.rechercherParId(id);
	}
}