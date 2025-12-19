package by.rabenok.web.dao;

import by.rabenok.web.exception.DaoException;
import by.rabenok.web.model.AbstractEntity;

import java.util.List;

public abstract class BaseDao<T extends AbstractEntity> {
  public  abstract boolean insert(T t)throws DaoException;
  public abstract boolean delete(T t)throws DaoException;
  public abstract List<T> findAll()throws DaoException;
  public abstract T update(T t)throws DaoException;

}
