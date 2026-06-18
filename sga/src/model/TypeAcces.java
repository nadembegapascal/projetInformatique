package model;

/**
 * Modèle représentant un type d'accès (Porte, Barrière, Portillon...). Sujet 1
 * — correspond à la table T_TYPE_ACCES.
 *
 * @author Binôme SGA
 * @version 1.0
 */
public class TypeAcces {

	private int idType;
	private String libelle;
	private String description;

	public TypeAcces() {
	}

	public TypeAcces(int idType, String libelle, String description) {
		this.idType = idType;
		this.libelle = libelle;
		this.description = description;
	}

	public int getIdType() {
		return idType;
	}

	public void setIdType(int id) {
		this.idType = id;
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

	@Override
	public String toString() {
		return libelle;
	}
}
