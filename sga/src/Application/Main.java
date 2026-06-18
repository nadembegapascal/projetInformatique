package application;

import javax.swing.SwingUtilities;
import vue.LoginFrame;

public class Main {
	public static void main(String[] args) {

		SwingUtilities.invokeLater(() -> {
			new LoginFrame().setVisible(true);
		});

	}
}