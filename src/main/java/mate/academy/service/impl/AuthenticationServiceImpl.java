package mate.academy.service.impl;

import java.util.Optional;
import mate.academy.exception.AuthenticationException;
import mate.academy.exception.RegistrationException;
import mate.academy.lib.Inject;
import mate.academy.lib.Service;
import mate.academy.model.User;
import mate.academy.service.AuthenticationService;
import mate.academy.service.UserService;
import mate.academy.util.HashUtil;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {
    @Inject
    private UserService userService;

    @Override
    public User register(String email, String password) throws RegistrationException {
        Optional<User> byEmail = userService.findByEmail(email);
        if (byEmail.isEmpty() || !isPasswordValid(byEmail.get(), password)) {
            throw new RegistrationException("Incorrect email or password");
        }
        User user = new User(email, password);
        userService.add(user);
        return user;
    }

    @Override
    public User login(String email, String password) throws AuthenticationException {
        Optional<User> byEmail = userService.findByEmail(email);
        if (byEmail.isEmpty()) {
            throw new AuthenticationException("Don't find user by email: " + email);
        }
        User user = byEmail.get();
        String passwordHash = HashUtil.hashPassword(password, user.getSalt());
        if (user.getPassword().equals(passwordHash)) {
            return user;
        }
        throw new AuthenticationException("Incorrect password");
    }

    private boolean isPasswordValid(User user, String password) {
        String passwordHash = HashUtil.hashPassword(password, user.getSalt());
        return user.getPassword() != null && user.getPassword().equals(passwordHash);
    }
}
