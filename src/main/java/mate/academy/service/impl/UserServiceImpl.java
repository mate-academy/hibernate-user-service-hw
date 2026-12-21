package mate.academy.service.impl;

import java.util.Optional;
import mate.academy.dao.impl.UserDaoImpl;
import mate.academy.lib.Inject;
import mate.academy.lib.Service;
import mate.academy.model.User;
import mate.academy.service.UserService;
import mate.academy.util.HashUtil;

@Service
public class UserServiceImpl implements UserService {
    @Inject
    private UserDaoImpl sessionDao;

    @Override
    public Optional<User> findByEmail(String email) {
        return sessionDao.findByEmail(email);
    }

    @Override
    public User add(User user) {
        user.setSalt(HashUtil.getSalt());
        user.setPassword(HashUtil.hashPassword(user.getPassword(), user.getSalt()));
        return sessionDao.save(user);
    }
}
