package by.rabenok.web.dao;

import by.rabenok.web.exception.DaoException;

public interface UserDao {
  boolean authenticate(String login, String password) throws DaoException;
}
