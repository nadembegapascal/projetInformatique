package vue;

import model.Personne;
import service.PersonneService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

/**
 * Panel de gestion des Personnes (CRUD complet). Partie commune — Sujet 1.
 *
 * @author Binôme SGA
 * @version 1.0
 */
public class PersonnePanel extends JPanel {

	private final PersonneService service = new PersonneService();
	private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

	// Composants tableau
	private JTable table;
	private DefaultTableModel modeleTable;

	// Composants formulaire
	private JTextField txtNom, txtPrenom, txtDateNais, txtRecherche;
	private JComboBox<String> cbFonction;
	private JButton btnAjouter, btnModifier, btnDesactiver, btnRechercher, btnReset;
	private JLabel lblMessage;

	private int idSelectionne = -1;

	public PersonnePanel() {
		setLayout(new BorderLayout(8, 8));
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		add(creerPanelRecherche(), BorderLayout.NORTH);
		add(creerPanelTableau(), BorderLayout.CENTER);
		add(creerPanelFormulaire(), BorderLayout.EAST);
		chargerDonnees(null);
	}

	// ----------------------------------------------------------------
	// Panel de recherche
	// ----------------------------------------------------------------
	private JPanel creerPanelRecherche() {
		JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		p.setBorder(BorderFactory.createTitledBorder("Recherche"));
		txtRecherche = new JTextField(20);
		btnRechercher = new JButton("🔍 Rechercher");
		btnReset = new JButton("↺ Tout afficher");

		p.add(new JLabel("Nom / Prénom / Fonction :"));
		p.add(txtRecherche);
		p.add(btnRechercher);
		p.add(btnReset);

		btnRechercher.addActionListener(e -> chargerDonnees(txtRecherche.getText().trim()));
		btnReset.addActionListener(e -> {
			txtRecherche.setText("");
			chargerDonnees(null);
		});
		txtRecherche.addActionListener(e -> chargerDonnees(txtRecherche.getText().trim()));
		return p;
	}

	// ----------------------------------------------------------------
	// Panel tableau
	// ----------------------------------------------------------------
	private JScrollPane creerPanelTableau() {
		String[] colonnes = { "ID", "Nom", "Prénom", "Date naissance", "Fonction", "Statut" };
		modeleTable = new DefaultTableModel(colonnes, 0) {
			@Override
			public boolean isCellEditable(int r, int c) {
				return false;
			}
		};
		table = new JTable(modeleTable);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.setRowHeight(22);
		table.getColumnModel().getColumn(0).setMaxWidth(50);
		table.getColumnModel().getColumn(3).setPreferredWidth(110);

		table.getSelectionModel().addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting())
				remplirFormulaire();
		});

		return new JScrollPane(table);
	}

	// ----------------------------------------------------------------
	// Panel formulaire
	// ----------------------------------------------------------------
	private JPanel creerPanelFormulaire() {
		JPanel p = new JPanel(new GridBagLayout());
		p.setBorder(BorderFactory.createTitledBorder("Détail / Saisie"));
		p.setPreferredSize(new Dimension(280, 0));
		GridBagConstraints g = new GridBagConstraints();
		g.insets = new Insets(5, 6, 5, 6);
		g.fill = GridBagConstraints.HORIZONTAL;
		g.anchor = GridBagConstraints.WEST;

		String[] fonctions = { Personne.FONCTION_ETUDIANT, Personne.FONCTION_ENSEIGNANT, Personne.FONCTION_PERSONNEL,
				Personne.FONCTION_VISITEUR, Personne.FONCTION_SECURITE };

		txtNom = new JTextField(15);
		txtPrenom = new JTextField(15);
		txtDateNais = new JTextField(15);
		cbFonction = new JComboBox<>(fonctions);
		lblMessage = new JLabel(" ");
		lblMessage.setFont(new Font("Arial", Font.ITALIC, 11));

		ajouterLigne(p, g, 0, "Nom *", txtNom);
		ajouterLigne(p, g, 1, "Prénom *", txtPrenom);
		ajouterLigne(p, g, 2, "Date nais. (dd/MM/yyyy)", txtDateNais);
		ajouterLigne(p, g, 3, "Fonction *", cbFonction);

		// Message de feedback
		g.gridx = 0;
		g.gridy = 4;
		g.gridwidth = 2;
		g.insets = new Insets(8, 6, 2, 6);
		p.add(lblMessage, g);

		// Boutons
		btnAjouter = new JButton("➕ Ajouter");
		btnModifier = new JButton("✏ Modifier");
		btnDesactiver = new JButton("🚫 Désactiver");
		btnModifier.setEnabled(false);
		btnDesactiver.setEnabled(false);

		JPanel panelBtns = new JPanel(new GridLayout(3, 1, 0, 5));
		panelBtns.add(btnAjouter);
		panelBtns.add(btnModifier);
		panelBtns.add(btnDesactiver);

		g.gridy = 5;
		g.insets = new Insets(12, 6, 5, 6);
		p.add(panelBtns, g);

		// Bouton vider
		JButton btnVider = new JButton("✖ Vider le formulaire");
		btnVider.setFont(new Font("Arial", Font.PLAIN, 11));
		g.gridy = 6;
		g.insets = new Insets(4, 6, 5, 6);
		p.add(btnVider, g);

		// Événements
		btnAjouter.addActionListener(e -> actionAjouter());
		btnModifier.addActionListener(e -> actionModifier());
		btnDesactiver.addActionListener(e -> actionDesactiver());
		btnVider.addActionListener(e -> viderFormulaire());

		return p;
	}

	// ----------------------------------------------------------------
	// Actions
	// ----------------------------------------------------------------
	private void actionAjouter() {
		try {
			service.creer(txtNom.getText(), txtPrenom.getText(), parseDate(txtDateNais.getText()),
					(String) cbFonction.getSelectedItem());
			afficherSucces("Personne ajoutée avec succès.");
			viderFormulaire();
			chargerDonnees(null);
		} catch (IllegalArgumentException ex) {
			afficherErreur(ex.getMessage());
		} catch (Exception ex) {
			afficherErreur("Erreur : " + ex.getMessage());
		}
	}

	private void actionModifier() {
		if (idSelectionne < 0)
			return;
		try {
			service.modifier(idSelectionne, txtNom.getText(), txtPrenom.getText(), parseDate(txtDateNais.getText()),
					(String) cbFonction.getSelectedItem());
			afficherSucces("Personne modifiée.");
			chargerDonnees(null);
		} catch (IllegalArgumentException ex) {
			afficherErreur(ex.getMessage());
		} catch (Exception ex) {
			afficherErreur("Erreur : " + ex.getMessage());
		}
	}

	private void actionDesactiver() {
		if (idSelectionne < 0)
			return;
		int rep = JOptionPane.showConfirmDialog(this, "Désactiver cette personne ? (suppression logique)",
				"Confirmation", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
		if (rep != JOptionPane.YES_OPTION)
			return;
		try {
			service.desactiver(idSelectionne);
			afficherSucces("Personne désactivée.");
			viderFormulaire();
			chargerDonnees(null);
		} catch (Exception ex) {
			afficherErreur("Erreur : " + ex.getMessage());
		}
	}

	// ----------------------------------------------------------------
	// Données
	// ----------------------------------------------------------------
	private void chargerDonnees(String critere) {
		try {
			List<Personne> liste = (critere == null || critere.isEmpty()) ? service.listerToutes()
					: service.rechercher(critere);
			modeleTable.setRowCount(0);
			for (Personne p : liste) {
				modeleTable.addRow(new Object[] { p.getIdPersonne(), p.getNom(), p.getPrenom(),
						p.getDateNaissance() != null ? sdf.format(p.getDateNaissance()) : "", p.getFonction(),
						p.isActif() ? "Actif" : "Inactif" });
			}
		} catch (Exception ex) {
			afficherErreur("Erreur chargement : " + ex.getMessage());
		}
	}

	private void remplirFormulaire() {
		int ligne = table.getSelectedRow();
		if (ligne < 0)
			return;
		idSelectionne = (int) modeleTable.getValueAt(ligne, 0);
		txtNom.setText((String) modeleTable.getValueAt(ligne, 1));
		txtPrenom.setText((String) modeleTable.getValueAt(ligne, 2));
		txtDateNais.setText((String) modeleTable.getValueAt(ligne, 3));
		cbFonction.setSelectedItem(modeleTable.getValueAt(ligne, 4));
		btnModifier.setEnabled(true);
		btnDesactiver.setEnabled(true);
		lblMessage.setText(" ");
		lblMessage.setForeground(Color.DARK_GRAY);
	}

	private void viderFormulaire() {
		idSelectionne = -1;
		txtNom.setText("");
		txtPrenom.setText("");
		txtDateNais.setText("");
		cbFonction.setSelectedIndex(0);
		btnModifier.setEnabled(false);
		btnDesactiver.setEnabled(false);
		lblMessage.setText(" ");
		table.clearSelection();
	}

	// ----------------------------------------------------------------
	// Utilitaires
	// ----------------------------------------------------------------
	private void ajouterLigne(JPanel p, GridBagConstraints g, int row, String label, JComponent comp) {
		g.gridwidth = 1;
		g.gridx = 0;
		g.gridy = row;
		g.weightx = 0;
		p.add(new JLabel(label), g);
		g.gridx = 1;
		g.weightx = 1;
		p.add(comp, g);
	}

	private java.util.Date parseDate(String texte) {
		if (texte == null || texte.trim().isEmpty())
			return null;
		try {
			return sdf.parse(texte.trim());
		} catch (ParseException e) {
			return null;
		}
	}

	private void afficherSucces(String msg) {
		lblMessage.setForeground(new Color(0, 128, 0));
		lblMessage.setText(msg);
	}

	private void afficherErreur(String msg) {
		lblMessage.setForeground(Color.RED);
		lblMessage.setText(msg);
	}
}
