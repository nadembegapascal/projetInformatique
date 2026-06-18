package vue;

import model.Acces;
import model.Lieu;
import model.TypeAcces;
import service.AccesService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;

/**
 * Panel principal — Gestion des Points d'Accès.
 * Sujet 1 : CRUD complet + filtres par lieu et par type.
 * Règle métier : 1 accès → 1 seul lieu.
 *
 * @author  Binôme SGA
 * @version 1.0
 */
private static final long serialVersionUID=1L;

public class AccesPanel extends JPanel {

	private final AccesService service = new AccesService();

	// --- Tableau ---
	private JTable table;
	private DefaultTableModel modeleTable;
	private TableRowSorter<DefaultTableModel> trieur;

	// --- Filtres ---
	private JComboBox<LieuItem> cbFiltreLieu;
	private JComboBox<TypeItem> cbFiltreType;
	private JTextField txtFiltreTexte;

	// --- Formulaire ---
	private JTextField txtLibelle, txtDescription;
	private JComboBox<TypeItem> cbType;
	private JComboBox<LieuItem> cbLieu;
	private JButton btnAjouter, btnModifier, btnSupprimer;
	private JLabel lblMessage;

	private int idSelectionne = -1;

	public AccesPanel() {
		setLayout(new BorderLayout(8, 8));
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		add(creerPanelFiltres(), BorderLayout.NORTH);
		add(creerTableau(), BorderLayout.CENTER);
		add(creerPanelFormulaire(), BorderLayout.EAST);

		chargerDonnees();
	}

	// ================================================================
	// Panel filtres
	// ================================================================
	private JPanel creerPanelFiltres() {
		JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		p.setBorder(BorderFactory.createTitledBorder("Filtres — Règle métier : un accès appartient à un seul lieu"));

		cbFiltreLieu = new JComboBox<>();
		cbFiltreType = new JComboBox<>();
		txtFiltreTexte = new JTextField(14);

		cbFiltreLieu.addItem(new LieuItem(0, "— Tous les lieux —"));
		cbFiltreType.addItem(new TypeItem(0, "— Tous les types —"));

		// Charger lieux et types dans les combobox de filtre
		try {
			for (Lieu l : service.listerLieux())
				cbFiltreLieu.addItem(new LieuItem(l.getIdLieu(), l.getLibelle()));
			for (TypeAcces t : service.listerTypes())
				cbFiltreType.addItem(new TypeItem(t.getIdType(), t.getLibelle()));
		} catch (Exception ex) {
			/* silencieux au démarrage */ }

		JButton btnFiltrer = new JButton("🔍 Filtrer");
		JButton btnReset = new JButton("↺ Tout afficher");

		p.add(new JLabel("Texte :"));
		p.add(txtFiltreTexte);
		p.add(new JLabel("Lieu :"));
		p.add(cbFiltreLieu);
		p.add(new JLabel("Type :"));
		p.add(cbFiltreType);
		p.add(btnFiltrer);
		p.add(btnReset);

		btnFiltrer.addActionListener(e -> appliquerFiltres());
		btnReset.addActionListener(e -> {
			txtFiltreTexte.setText("");
			cbFiltreLieu.setSelectedIndex(0);
			cbFiltreType.setSelectedIndex(0);
			chargerDonnees();
		});
		txtFiltreTexte.addActionListener(e -> appliquerFiltres());

		return p;
	}

	private void appliquerFiltres() {
		LieuItem lieu = (LieuItem) cbFiltreLieu.getSelectedItem();
		TypeItem type = (TypeItem) cbFiltreType.getSelectedItem();
		String text = txtFiltreTexte.getText().trim();

		try {
			List<Acces> liste;

			if (lieu != null && lieu.id > 0) {
				liste = service.filtrerParLieu(lieu.id);
			} else if (type != null && type.id > 0) {
				liste = service.filtrerParType(type.id);
			} else if (!text.isEmpty()) {
				liste = service.rechercher(text);
			} else {
				liste = service.listerTousAcces();
			}
			afficherDansTableau(liste);
		} catch (Exception ex) {
			afficherErreur("Erreur filtre : " + ex.getMessage());
		}
	}

	// ================================================================
	// Tableau
	// ================================================================
	private JScrollPane creerTableau() {
		String[] cols = { "ID", "Libellé de l'accès", "Type", "Lieu", "Description" };
		modeleTable = new DefaultTableModel(cols, 0) {
			@Override
			public boolean isCellEditable(int r, int c) {
				return false;
			}
		};
		table = new JTable(modeleTable);
		table.setRowHeight(23);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		// Tri sur colonnes
		trieur = new TableRowSorter<>(modeleTable);
		table.setRowSorter(trieur);

		// Largeurs colonnes
		table.getColumnModel().getColumn(0).setMaxWidth(45);
		table.getColumnModel().getColumn(1).setPreferredWidth(210);
		table.getColumnModel().getColumn(2).setPreferredWidth(110);
		table.getColumnModel().getColumn(3).setPreferredWidth(160);
		table.getColumnModel().getColumn(4).setPreferredWidth(200);

		table.getSelectionModel().addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting())
				remplirFormulaire();
		});

		return new JScrollPane(table);
	}

	// ================================================================
	// Formulaire de saisie
	// ================================================================
	private JPanel creerPanelFormulaire() {
		JPanel p = new JPanel(new GridBagLayout());
		p.setBorder(BorderFactory.createTitledBorder("Détail / Saisie"));
		p.setPreferredSize(new Dimension(300, 0));
		GridBagConstraints g = new GridBagConstraints();
		g.insets = new Insets(5, 6, 5, 6);
		g.fill = GridBagConstraints.HORIZONTAL;

		txtLibelle = new JTextField(14);
		txtDescription = new JTextField(14);
		cbType = new JComboBox<>();
		cbLieu = new JComboBox<>();
		lblMessage = new JLabel(" ");
		lblMessage.setFont(new Font("Arial", Font.ITALIC, 11));

		// Règle métier visible dans l'IHM
		JLabel lblRegle = new JLabel("⚠ 1 accès → 1 seul lieu (règle métier)");
		lblRegle.setFont(new Font("Arial", Font.ITALIC, 11));
		lblRegle.setForeground(new Color(150, 80, 0));

		chargerComboboxFormulaire();

		ajouterLigne(p, g, 0, "Libellé *", txtLibelle);
		ajouterLigne(p, g, 1, "Type d'accès *", cbType);
		ajouterLigne(p, g, 2, "Lieu *", cbLieu);
		ajouterLigne(p, g, 3, "Description", txtDescription);

		g.gridx = 0;
		g.gridy = 4;
		g.gridwidth = 2;
		g.insets = new Insets(2, 6, 2, 6);
		p.add(lblRegle, g);

		g.gridy = 5;
		g.insets = new Insets(8, 6, 2, 6);
		p.add(lblMessage, g);

		btnAjouter = new JButton("➕ Créer accès");
		btnModifier = new JButton("✏ Modifier accès");
		btnSupprimer = new JButton("🗑 Supprimer accès");
		btnModifier.setEnabled(false);
		btnSupprimer.setEnabled(false);

		JPanel btns = new JPanel(new GridLayout(3, 1, 0, 5));
		btns.add(btnAjouter);
		btns.add(btnModifier);
		btns.add(btnSupprimer);
		g.gridy = 6;
		g.insets = new Insets(12, 6, 5, 6);
		p.add(btns, g);

		JButton btnVider = new JButton("✖ Vider le formulaire");
		btnVider.setFont(new Font("Arial", Font.PLAIN, 11));
		g.gridy = 7;
		g.insets = new Insets(4, 6, 5, 6);
		p.add(btnVider, g);

		btnAjouter.addActionListener(e -> actionAjouter());
		btnModifier.addActionListener(e -> actionModifier());
		btnSupprimer.addActionListener(e -> actionSupprimer());
		btnVider.addActionListener(e -> viderFormulaire());

		return p;
	}

	private void chargerComboboxFormulaire() {
		cbType.removeAllItems();
		cbLieu.removeAllItems();
		try {
			for (TypeAcces t : service.listerTypes())
				cbType.addItem(new TypeItem(t.getIdType(), t.getLibelle()));
			for (Lieu l : service.listerLieux())
				cbLieu.addItem(new LieuItem(l.getIdLieu(), l.getLibelle()));
		} catch (Exception ex) {
			/* silencieux */ }
	}

	// ================================================================
	// Actions CRUD
	// ================================================================
	private void actionAjouter() {
		if (txtLibelle.getText().trim().isEmpty()) {
			afficherErreur("Le libellé est obligatoire.");
			return;
		}
		if (cbType.getSelectedItem() == null) {
			afficherErreur("Sélectionnez un type.");
			return;
		}
		if (cbLieu.getSelectedItem() == null) {
			afficherErreur("Sélectionnez un lieu.");
			return;
		}
		try {
			service.creerAcces(txtLibelle.getText().trim(), txtDescription.getText().trim(),
					((TypeItem) cbType.getSelectedItem()).id, ((LieuItem) cbLieu.getSelectedItem()).id);
			afficherSucces("Accès créé avec succès.");
			viderFormulaire();
			chargerDonnees();
		} catch (IllegalArgumentException ex) {
			afficherErreur(ex.getMessage());
		} catch (Exception ex) {
			afficherErreur("Erreur SQL : " + ex.getMessage());
		}
	}

	private void actionModifier() {
		if (idSelectionne < 0)
			return;
		if (txtLibelle.getText().trim().isEmpty()) {
			afficherErreur("Le libellé est obligatoire.");
			return;
		}
		if (cbType.getSelectedItem() == null || cbLieu.getSelectedItem() == null) {
			afficherErreur("Type et lieu sont obligatoires.");
			return;
		}
		try {
			service.modifierAcces(idSelectionne, txtLibelle.getText().trim(), txtDescription.getText().trim(),
					((TypeItem) cbType.getSelectedItem()).id, ((LieuItem) cbLieu.getSelectedItem()).id);
			afficherSucces("Accès modifié.");
			chargerDonnees();
		} catch (IllegalArgumentException ex) {
			afficherErreur(ex.getMessage());
		} catch (Exception ex) {
			afficherErreur("Erreur SQL : " + ex.getMessage());
		}
	}

	private void actionSupprimer() {
		if (idSelectionne < 0)
			return;
		int rep = JOptionPane.showConfirmDialog(this, "Supprimer définitivement cet accès ?",
				"Confirmation suppression", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
		if (rep != JOptionPane.YES_OPTION)
			return;
		try {
			service.supprimerAcces(idSelectionne);
			afficherSucces("Accès supprimé.");
			viderFormulaire();
			chargerDonnees();
		} catch (Exception ex) {
			afficherErreur("Erreur : " + ex.getMessage());
		}
	}

	// ================================================================
	// Données
	// ================================================================
	private void chargerDonnees() {
		try {
			afficherDansTableau(service.listerTousAcces());
		} catch (Exception ex) {
			afficherErreur("Erreur chargement : " + ex.getMessage());
		}
	}

	private void afficherDansTableau(List<Acces> liste) {
		modeleTable.setRowCount(0);
		for (Acces a : liste) {
			modeleTable.addRow(new Object[] { a.getIdAcces(), a.getLibelle(), a.getLibelleType(), a.getLibelleLieu(),
					a.getDescription() });
		}
		// Compteur dans le titre
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
	}

	private void remplirFormulaire() {
		int ligne = table.getSelectedRow();
		if (ligne < 0)
			return;

		// Convertir index vue → modèle (tri activé)
		int ligneModele = table.convertRowIndexToModel(ligne);
		idSelectionne = (int) modeleTable.getValueAt(ligneModele, 0);

		txtLibelle.setText((String) modeleTable.getValueAt(ligneModele, 1));
		txtDescription.setText((String) modeleTable.getValueAt(ligneModele, 4));

		// Sélectionner type et lieu dans les combobox
		String libelleType = (String) modeleTable.getValueAt(ligneModele, 2);
		String libelleLieu = (String) modeleTable.getValueAt(ligneModele, 3);
		selectionnerCombo(cbType, libelleType);
		selectionnerCombo(cbLieu, libelleLieu);

		btnModifier.setEnabled(true);
		btnSupprimer.setEnabled(true);
		lblMessage.setText(" ");
	}

	private void selectionnerCombo(JComboBox<?> cb, String libelle) {
		for (int i = 0; i < cb.getItemCount(); i++) {
			if (cb.getItemAt(i).toString().equals(libelle)) {
				cb.setSelectedIndex(i);
				return;
			}
		}
	}

	private void viderFormulaire() {
		idSelectionne = -1;
		txtLibelle.setText("");
		txtDescription.setText("");
		if (cbType.getItemCount() > 0)
			cbType.setSelectedIndex(0);
		if (cbLieu.getItemCount() > 0)
			cbLieu.setSelectedIndex(0);
		btnModifier.setEnabled(false);
		btnSupprimer.setEnabled(false);
		lblMessage.setText(" ");
		table.clearSelection();
	}

	// ================================================================
	// Utilitaires
	// ================================================================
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

	// ---- Classes internes pour les JComboBox ----

	static class LieuItem {
		final int id;
		final String libelle;

		LieuItem(int id, String libelle) {
			this.id = id;
			this.libelle = libelle;
		}

		@Override
		public String toString() {
			return libelle;
		}
	}

	static class TypeItem {
		final int id;
		final String libelle;

		TypeItem(int id, String libelle) {
			this.id = id;
			this.libelle = libelle;
		}

		@Override
		public String toString() {
			return libelle;
		}
	}
}
