package model;

import java.util.Date;

/**
 * Modèle représentant une personne utilisatrice du système SGA. Partie commune
 * — correspond à la table T_PERSONNE.
 *
 * @author Binôme SGA
 * @version 1.0
 */
public class Personne {

	public static final String FONCTION_ETUDIANT = "ETUDIANT";
	public static final String FONCTION_ENSEIGNANT = "ENSEIGNANT";
	public static final String FONCTION_PERSONNEL = "PERSONNEL";
	public static final String FONCTION_VISITEUR = "VISITEUR";
	public static final String FONCTION_SECURITE = "SECURITE";

	private int idPersonne;
	private String nom;
	private String prenom;
	private Date dateNaissance;
	private String fonction;
	private int statut; // 1 = actif, 0 = inactif

	public Personne() {
	}

	public Personne(int idPersonne, String nom, String prenom, Date dateNaissance, String fonction, int statut) {
		this.idPersonne = idPersonne;
		this.nom = nom;
		this.prenom = prenom;
		this.dateNaissance = dateNaissance;
		this.fonction = fonction;
		this.statut = statut;
	}

	// ---- Getters & Setters ----

	public int getIdPersonne() {
		return idPersonne;
	}

	public void setIdPersonne(int id) {
		this.idPersonne = id;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	public Date getDateNaissance() {
		return dateNaissance;
	}

	public void setDateNaissance(Date d) {
		this.dateNaissance = d;
	}

	public String getFonction() {
		return fonction;
	}

	public void setFonction(String fonction) {
		this.fonction = fonction;
	}

	public int getStatut() {
		return statut;
	}

	public void setStatut(int s) {
		this.statut = s;
	}

	public boolean isActif() {
		return statut == 1;
	}

	/** Retourne le nom complet "PRENOM Nom" pour l'affichage IHM. */
	public String getNomComplet() {
		return prenom + " " + nom;
	}

	@Override
	public String toString() {
		return getNomComplet() + " [" + fonction + "]";
	}
}
