package vue;

import dao.BadgeDAO;
import model.Badge;
import model.Personne;
import service.PersonneService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

/**
 * Panel de gestion des Badges (cartes Léo).
 * Partie commune.
 *
 * @author  Binôme SGA
 * @version 1.0
 */
private static final long serialVersionUID=1L;

public class BadgePanel extends JPanel {

	private final BadgeDAO dao = new BadgeDAO();
	private final PersonneService pService = new PersonneService();
	private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

	private JTable table;
	private DefaultTableModel modeleTable;

	// Formulaire
	private JTextField txtNumBadge, txtDateEmission, txtDateExpiration;
	private JComboBox<PersonneItem> cbPersonne;
	private JComboBox<String> cbStatut;
	private JButton btnAjouter, btnChangerStatut, btnSupprimer;
	private JLabel lblMessage;

	private String numBadgeSelectionne = null;

	// Filtre
	private JComboBox<String> cbFiltreStatut;

	public BadgePanel() {
		setLayout(new BorderLayout(8, 8));
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		add(creerPanelFiltre(), BorderLayout.NORTH);
		add(creerTableau(), BorderLayout.CENTER);
		add(creerPanelFormulaire(), BorderLayout.EAST);
		chargerDonnees("TOUS");
	}

	private JPanel creerPanelFiltre() {
		JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		p.setBorder(BorderFactory.createTitledBorder("Filtre"));
		cbFiltreStatut = new JComboBox<>(new String[] { "TOUS", "ACTIF", "SUSPENDU", "EXPIRE", "REVOQUE" });
		JButton btnFiltrer = new JButton("🔍 Filtrer");
		p.add(new JLabel("Statut :"));
		p.add(cbFiltreStatut);
		p.add(btnFiltrer);
		btnFiltrer.addActionListener(e -> chargerDonnees((String) cbFiltreStatut.getSelectedItem()));
		return p;
	}

	private JScrollPane creerTableau() {
		String[] cols = { "N° Badge", "Personne", "Date émission", "Date expiration", "Statut" };
		modeleTable = new DefaultTableModel(cols, 0) {
			@Override
			public boolean isCellEditable(int r, int c) {
				return false;
			}
		};
		table = new JTable(modeleTable);
		table.setRowHeight(22);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.getColumnModel().getColumn(0).setPreferredWidth(120);
		table.getSelectionModel().addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting())
				remplirFormulaire();
		});
		return new JScrollPane(table);
	}

	private JPanel creerPanelFormulaire() {
		JPanel p = new JPanel(new GridBagLayout());
		p.setBorder(BorderFactory.createTitledBorder("Détail / Saisie"));
		p.setPreferredSize(new Dimension(290, 0));
		GridBagConstraints g = new GridBagConstraints();
		g.insets = new Insets(5, 6, 5, 6);
		g.fill = GridBagConstraints.HORIZONTAL;

		txtNumBadge = new JTextField(14);
		txtDateEmission = new JTextField(14);
		txtDateExpiration = new JTextField(14);
		cbPersonne = new JComboBox<>();
		cbStatut = new JComboBox<>(
				new String[] { Badge.STATUT_ACTIF, Badge.STATUT_SUSPENDU, Badge.STATUT_EXPIRE, Badge.STATUT_REVOQUE });
		lblMessage = new JLabel(" ");
		lblMessage.setFont(new Font("Arial", Font.ITALIC, 11));

		chargerPersonnes();

		ajouterLigne(p, g, 0, "N° Badge *", txtNumBadge);
		ajouterLigne(p, g, 1, "Personne *", cbPersonne);
		ajouterLigne(p, g, 2, "Date émission (dd/MM/yyyy)", txtDateEmission);
		ajouterLigne(p, g, 3, "Date expir. (dd/MM/yyyy)", txtDateExpiration);
		ajouterLigne(p, g, 4, "Statut", cbStatut);

		g.gridx = 0;
		g.gridy = 5;
		g.gridwidth = 2;
		g.insets = new Insets(8, 6, 2, 6);
		p.add(lblMessage, g);

		btnAjouter = new JButton("➕ Créer badge");
		btnChangerStatut = new JButton("🔄 Changer statut");
		btnSupprimer = new JButton("🗑 Supprimer (logique)");
		btnChangerStatut.setEnabled(false);
		btnSupprimer.setEnabled(false);

		JPanel btns = new JPanel(new GridLayout(3, 1, 0, 5));
		btns.add(btnAjouter);
		btns.add(btnChangerStatut);
		btns.add(btnSupprimer);
		g.gridy = 6;
		g.insets = new Insets(12, 6, 5, 6);
		p.add(btns, g);

		JButton btnVider = new JButton("✖ Vider");
		btnVider.setFont(new Font("Arial", Font.PLAIN, 11));
		g.gridy = 7;
		g.insets = new Insets(4, 6, 5, 6);
		p.add(btnVider, g);

		btnAjouter.addActionListener(e -> actionAjouter());
		btnChangerStatut.addActionListener(e -> actionChangerStatut());
		btnSupprimer.addActionListener(e -> actionSupprimer());
		btnVider.addActionListener(e -> viderFormulaire());

		return p;
	}

	private void chargerPersonnes() {
		cbPersonne.removeAllItems();
		try {
			for (Personne p : pService.listerActives())
				cbPersonne.addItem(new PersonneItem(p.getIdPersonne(), p.getNomComplet()));
		} catch (Exception ex) {
			afficherErreur("Erreur chargement personnes : " + ex.getMessage());
		}
	}

	private void actionAjouter() {
		if (cbPersonne.getSelectedItem() == null) {
			afficherErreur("Sélectionnez une personne.");
			return;
		}
		if (txtNumBadge.getText().trim().isEmpty()) {
			afficherErreur("Le numéro de badge est obligatoire.");
			return;
		}
		try {
			Badge b = new Badge();
			b.setNumBadge(txtNumBadge.getText().trim());
			b.setIdPersonne(((PersonneItem) cbPersonne.getSelectedItem()).id);
			b.setStatut(Badge.STATUT_ACTIF);
			b.setDateEmission(sdf.parse(txtDateEmission.getText().trim().isEmpty() ? sdf.format(new java.util.Date())
					: txtDateEmission.getText().trim()));
			if (!txtDateExpiration.getText().trim().isEmpty())
				b.setDateExpiration(sdf.parse(txtDateExpiration.getText().trim()));

			dao.creer(b);
			afficherSucces("Badge créé avec succès.");
			viderFormulaire();
			chargerDonnees("TOUS");
		} catch (Exception ex) {
			afficherErreur("Erreur : " + ex.getMessage());
		}
	}

	private void actionChangerStatut() {
		if (numBadgeSelectionne == null)
			return;
		String nouveauStatut = (String) cbStatut.getSelectedItem();
		try {
			dao.changerStatut(numBadgeSelectionne, nouveauStatut);
			afficherSucces("Statut mis à jour : " + nouveauStatut);
			chargerDonnees((String) cbFiltreStatut.getSelectedItem());
		} catch (Exception ex) {
			afficherErreur("Erreur : " + ex.getMessage());
		}
	}

	private void actionSupprimer() {
		if (numBadgeSelectionne == null)
			return;
		String motif = JOptionPane.showInputDialog(this, "Motif de suppression :", "Suppression logique",
				JOptionPane.WARNING_MESSAGE);
		if (motif == null)
			return;
		try {
			dao.supprimer(numBadgeSelectionne, motif.trim().isEmpty() ? "Non précisé" : motif);
			afficherSucces("Badge révoqué.");
			viderFormulaire();
			chargerDonnees("TOUS");
		} catch (Exception ex) {
			afficherErreur("Erreur : " + ex.getMessage());
		}
	}

	private void chargerDonnees(String filtreStatut) {
		try {
			List<Badge> liste = "TOUS".equals(filtreStatut) ? dao.listerTous() : dao.listerActifs();

			if (!"TOUS".equals(filtreStatut) && !"ACTIF".equals(filtreStatut)) {
				// Filtre côté client pour les autres statuts
				liste.removeIf(b -> !filtreStatut.equals(b.getStatut()));
			}
			modeleTable.setRowCount(0);
			for (Badge b : liste) {
				modeleTable.addRow(new Object[] { b.getNumBadge(), b.getNomPersonne(),
						b.getDateEmission() != null ? sdf.format(b.getDateEmission()) : "",
						b.getDateExpiration() != null ? sdf.format(b.getDateExpiration()) : "", b.getStatut() });
			}
		} catch (Exception ex) {
			afficherErreur("Erreur chargement : " + ex.getMessage());
		}
	}

	private void remplirFormulaire() {
		int ligne = table.getSelectedRow();
		if (ligne < 0)
			return;
		numBadgeSelectionne = (String) modeleTable.getValueAt(ligne, 0);
		txtNumBadge.setText(numBadgeSelectionne);
		txtDateEmission.setText((String) modeleTable.getValueAt(ligne, 2));
		txtDateExpiration.setText((String) modeleTable.getValueAt(ligne, 3));
		cbStatut.setSelectedItem(modeleTable.getValueAt(ligne, 4));
		btnChangerStatut.setEnabled(true);
		btnSupprimer.setEnabled(true);
	}

	private void viderFormulaire() {
		numBadgeSelectionne = null;
		txtNumBadge.setText("");
		txtDateEmission.setText("");
		txtDateExpiration.setText("");
		cbStatut.setSelectedIndex(0);
		btnChangerStatut.setEnabled(false);
		btnSupprimer.setEnabled(false);
		lblMessage.setText(" ");
		table.clearSelection();
	}

	private void ajouterLigne(JPanel p, GridBagConstraints g, int row, String lbl, JComponent comp) {
		g.gridwidth = 1;
		g.gridx = 0;
		g.gridy = row;
		g.weightx = 0;
		p.add(new JLabel(lbl), g);
		g.gridx = 1;
		g.weightx = 1;
		p.add(comp, g);
	}

	private void afficherSucces(String m) {
		lblMessage.setForeground(new Color(0, 128, 0));
		lblMessage.setText(m);
	}

	private void afficherErreur(String m) {
		lblMessage.setForeground(Color.RED);
		lblMessage.setText(m);
	}

	/** Classe interne pour afficher nom dans JComboBox tout en gardant l'id. */
	private static class PersonneItem {
		final int id;
		final String nom;

		PersonneItem(int id, String nom) {
			this.id = id;
			this.nom = nom;
		}

		@Override
		public String toString() {
			return nom;
		}
	}
}
