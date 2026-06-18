package model;

import java.util.Date;

/**
 * Modèle représentant un badge (carte Léo). Partie commune — correspond à la
 * table T_BADGE.
 *
 * @author Binôme SGA
 * @version 1.0
 */
public class Badge {

	public static final String STATUT_ACTIF = "ACTIF";
	public static final String STATUT_SUSPENDU = "SUSPENDU";
	public static final String STATUT_EXPIRE = "EXPIRE";
	public static final String STATUT_REVOQUE = "REVOQUE";

	private String numBadge;
	private Date dateEmission;
	private Date dateExpiration;
	private String statut;
	private int idPersonne;
	private Date dateSuppression;
	private String motifSuppression;

	// Jointure : nom complet de la personne (utilisé dans les vues)
	private String nomPersonne;

	public Badge() {
	}

	public Badge(String numBadge, Date dateEmission, Date dateExpiration, String statut, int idPersonne) {
		this.numBadge = numBadge;
		this.dateEmission = dateEmission;
		this.dateExpiration = dateExpiration;
		this.statut = statut;
		this.idPersonne = idPersonne;
	}

	// ---- Getters & Setters ----

	public String getNumBadge() {
		return numBadge;
	}

	public void setNumBadge(String n) {
		this.numBadge = n;
	}

	public Date getDateEmission() {
		return dateEmission;
	}

	public void setDateEmission(Date d) {
		this.dateEmission = d;
	}

	public Date getDateExpiration() {
		return dateExpiration;
	}

	public void setDateExpiration(Date d) {
		this.dateExpiration = d;
	}

	public String getStatut() {
		return statut;
	}

	public void setStatut(String s) {
		this.statut = s;
	}

	public int getIdPersonne() {
		return idPersonne;
	}

	public void setIdPersonne(int id) {
		this.idPersonne = id;
	}

	public Date getDateSuppression() {
		return dateSuppression;
	}

	public void setDateSuppression(Date d) {
		this.dateSuppression = d;
	}

	public String getMotifSuppression() {
		return motifSuppression;
	}

	public void setMotifSuppression(String m) {
		this.motifSuppression = m;
	}

	public String getNomPersonne() {
		return nomPersonne;
	}

	public void setNomPersonne(String n) {
		this.nomPersonne = n;
	}

	public boolean isActif() {
		return STATUT_ACTIF.equals(statut);
	}

	@Override
	public String toString() {
		return numBadge + " (" + statut + ")";
	}
}
