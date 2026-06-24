package controller;

import dao.UserDAO;

public class LoginController {

    private UserDAO userDAO;

    public LoginController() {
        userDAO = new UserDAO();
    }

    public boolean login(String username, String password) {

        return userDAO.login(username, password);

    }
}