package service;

import exception.LoginException;
import model.Employee;
import repository.LoginRepository;
import util.PasswordUtil;

public class LoginService {
    private final LoginRepository loginRepository;

    public LoginService(LoginRepository loginRepository) {
        this.loginRepository = loginRepository;
    }

    public Employee validateLogin (String email, String password) throws LoginException {
        if (email == null || email.trim().isEmpty())
            throw new LoginException("Email cannot be empty.");
        if (password == null || password.trim().isEmpty())
            throw new LoginException("Password cannot be empty.");

        Employee employee = loginRepository.authenticate(email);
        if(employee!=null && PasswordUtil.checkPassword(password,employee.getPassword())){
            return employee;
        }
        throw new LoginException("Invalid email or password.");
    }
}
