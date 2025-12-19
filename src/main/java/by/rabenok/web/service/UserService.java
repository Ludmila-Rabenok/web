package by.rabenok.web.service;

import by.rabenok.web.exception.ServiceException;

public interface UserService {
  boolean authenticate(String login, String password) throws ServiceException;
}
