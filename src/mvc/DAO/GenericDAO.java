package mvc.DAO;

import java.util.List;
import java.util.Optional;

public interface GenericDAO<T, K> {
    void insert(T t) throws DAOException;
    void update(T t) throws DAOException;
    void delete(K key) throws DAOException;
    Optional<T> findById(K key) throws DAOException;
    List<T> findAll() throws DAOException;
}

