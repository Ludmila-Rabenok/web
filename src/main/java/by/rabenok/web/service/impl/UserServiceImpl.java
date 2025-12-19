package by.rabenok.web.service.impl;

import by.rabenok.web.dao.UserDao;
import by.rabenok.web.dao.impl.UserDaoImpl;
import by.rabenok.web.exception.DaoException;
import by.rabenok.web.exception.ServiceException;
import by.rabenok.web.service.UserService;

public class UserServiceImpl implements UserService {
  private static UserServiceImpl instance = new UserServiceImpl();

  private UserServiceImpl() {
  }
  public static UserServiceImpl getInstance() {
    return instance;
  }

  @Override
  public boolean authenticate(String login, String password) throws ServiceException {
    //validate ,log,
    UserDao userDao = UserDaoImpl.getInstance();
    boolean match = false;
    try {
      match = userDao.authenticate(login, password);
    } catch (DaoException e) {
      throw new ServiceException(e);
    }
    return match;
  }
}
