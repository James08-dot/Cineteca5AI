package mvc.DAO;

import java.util.List;

public interface GenericDAO<T, K> {
    void insert(T t) throws DAOException;
    void update(T t) throws DAOException;
    void delete(K key) throws DAOException;
    T findById(K key) throws DAOException;
    List<T> findAll() throws DAOException;
}

