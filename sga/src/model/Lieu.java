package model;

/**
 * Modèle représentant un lieu (zone physique du bâtiment). Partie commune —
 * correspond à la table T_LIEU.
 *
 * @author Binôme SGA
 * @version 1.0
 */
public class Lieu {

	public static final String STATUT_OUVERT = "OUVERT";
	public static final String STATUT_FERME = "FERME";

	private int idLieu;
	private String libelle;
	private String emplacement;
	private String horaireOuverture;
	private int maxSimultane;
	private String statut;

	public Lieu() {
	}

	public Lieu(int idLieu, String libelle, String emplacement, String horaireOuverture, int maxSimultane,
			String statut) {
		this.idLieu = idLieu;
		this.libelle = libelle;
		this.emplacement = emplacement;
		this.horaireOuverture = horaireOuverture;
		this.maxSimultane = maxSimultane;
		this.statut = statut;
	}

	public int getIdLieu() {
		return idLieu;
	}

	public void setIdLieu(int id) {
		this.idLieu = id;
	}

	public String getLibelle() {
		return libelle;
	}

	public void setLibelle(String l) {
		this.libelle = l;
	}

	public String getEmplacement() {
		return emplacement;
	}

	public void setEmplacement(String e) {
		this.emplacement = e;
	}

	public String getHoraireOuverture() {
		return horaireOuverture;
	}

	public void setHoraireOuverture(String h) {
		this.horaireOuverture = h;
	}

	public int getMaxSimultane() {
		return maxSimultane;
	}

	public void setMaxSimultane(int m) {
		this.maxSimultane = m;
	}

	public String getStatut() {
		return statut;
	}

	public void setStatut(String s) {
		this.statut = s;
	}

	public boolean isOuvert() {
		return STATUT_OUVERT.equals(statut);
	}

	@Override
	public String toString() {
		return libelle;
	}
}
