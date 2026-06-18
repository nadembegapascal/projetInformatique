package model;

/**
 * Modèle représentant un point d'accès physique. Sujet 1 — correspond à la
 * table T_ACCES. Règle métier : 1 accès n'appartient qu'à 1 seul lieu.
 *
 * @author Binôme SGA
 * @version 1.0
 */
public class Acces {

	private int idAcces;
	private String libelle;
	private String description;
	private int idType;
	private int idLieu;

	// Champs de jointure pour l'affichage IHM (évite des DAO supplémentaires)
	private String libelleType;
	private String libelleLieu;

	public Acces() {
	}

	public Acces(int idAcces, String libelle, String description, int idType, int idLieu) {
		this.idAcces = idAcces;
		this.libelle = libelle;
		this.description = description;
		this.idType = idType;
		this.idLieu = idLieu;
	}

	public int getIdAcces() {
		return idAcces;
	}

	public void setIdAcces(int id) {
		this.idAcces = id;
	}

	public String getLibelle() {
		return libelle;
	}

	public void setLibelle(String l) {
		this.libelle = l;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String d) {
		this.description = d;
	}

	public int getIdType() {
		return idType;
	}

	public void setIdType(int id) {
		this.idType = id;
	}

	public int getIdLieu() {
		return idLieu;
	}

	public void setIdLieu(int id) {
		this.idLieu = id;
	}

	public String getLibelleType() {
		return libelleType;
	}

	public void setLibelleType(String t) {
		this.libelleType = t;
	}

	public String getLibelleLieu() {
		return libelleLieu;
	}

	public void setLibelleLieu(String l) {
		this.libelleLieu = l;
	}

	@Override
	public String toString() {
		return libelle + " [" + libelleType + " — " + libelleLieu + "]";
	}
}
