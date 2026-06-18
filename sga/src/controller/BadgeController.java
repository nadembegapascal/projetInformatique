package controller;

import model.Badge;
import service.BadgeService;

import java.util.List;

public class BadgeController {

	private BadgeService badgeService;

	public BadgeController() {
		badgeService = new BadgeService();
	}

	public boolean creerBadge(Badge badge) {
		return badgeService.creerBadge(badge);
	}

	public boolean supprimerBadge(String numero, String motif) {
		return badgeService.supprimerBadge(numero, motif);
	}

	public List<Badge> getTousLesBadges() {
		return badgeService.getTousLesBadges();
	}

	public List<Badge> getBadgesActifs() {
		return badgeService.getBadgesActifs();
	}

	public Badge rechercherBadge(String numero) {
		return badgeService.rechercherBadge(numero);
	}

	public boolean changerStatut(String numero, String statut) {
		return badgeService.changerStatut(numero, statut);
	}
}