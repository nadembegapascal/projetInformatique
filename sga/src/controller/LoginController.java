package controller;

import dao.ConnexionDB;

import java.sql.Connection;

public class LoginController {

	public boolean authentifier(String login, String motDePasse) {

		try {
			Connection con = ConnexionDB.getInstance();

			// Vérification utilisateur BD

			if (login.equals("admin") && motDePasse.equals("admin")) {
				return true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}
}