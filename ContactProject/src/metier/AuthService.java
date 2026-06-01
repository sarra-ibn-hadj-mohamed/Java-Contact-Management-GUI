package metier;

import dao.UserDAO;

public class AuthService {
    private UserDAO dao = new UserDAO();

    public boolean login(String email, String password) {
        return dao.login(email, password);
    }

    public void register(String email, String password) {
        dao.register(email, password);
    }
}
