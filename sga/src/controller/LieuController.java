package controller;

import model.Lieu;
import service.LieuService;

import java.util.List;

public class LieuController {

	private LieuService lieuService;

	public LieuController() {
		lieuService = new LieuService();
	}

	public void ajouterLieu(Lieu lieu) {
		lieuService.ajouterLieu(lieu);
	}

	public void modifierLieu(Lieu lieu) {
		lieuService.modifierLieu(lieu);
	}

	public boolean supprimerLieu(int id) {
		return lieuService.supprimerLieu(id);
	}

	public List<Lieu> getTousLesLieux() {
		try {
			return lieuService.getTousLesLieux();
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
}
