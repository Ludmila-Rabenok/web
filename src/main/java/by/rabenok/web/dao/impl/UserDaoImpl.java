package by.rabenok.web.dao.impl;

import by.rabenok.web.dao.BaseDao;
import by.rabenok.web.dao.UserDao;
import by.rabenok.web.exception.DaoException;
import by.rabenok.web.model.User;
import by.rabenok.web.pool.ConnectionPool;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class UserDaoImpl extends BaseDao<User> implements UserDao {
  private static final String SELECT_LOGIN_PASSWORD ="SELECT password FROM users WHERE lastname = ?";
  private static UserDaoImpl instance = new UserDaoImpl();

  public UserDaoImpl() {
  }

  public static UserDaoImpl getInstance() {
    return instance;
  }

  @Override
  public boolean authenticate(String login, String password) throws DaoException {
//    boolean match = false;
//
//    try (Connection connection = ConnectionPool.getInstance().getConnection();
//         PreparedStatement statement = connection.prepareStatement(SELECT_LOGIN_PASSWORD)) {
//      statement.setString(1, login);
//      try (ResultSet resultSet = statement.executeQuery()) {
//        String passFromDb;
//        if (resultSet.next()) {
//          passFromDb = resultSet.getString(1);
//          match = password.equals(passFromDb);
//        }
//      }
//    } catch (SQLException e) {
//      throw new DaoException(e);
//    }

    return true;
  }

  @Override
  public boolean insert(User user) throws DaoException {
    return false;
  }

  @Override
  public boolean delete(User user) throws DaoException {
    throw new UnsupportedOperationException("delete unsupported");
  }

  @Override
  public List<User> findAll() throws DaoException {
    return null;
  }

  @Override
  public User update(User user) throws DaoException {
    return null;
  }
}
