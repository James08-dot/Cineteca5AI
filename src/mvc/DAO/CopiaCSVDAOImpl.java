package mvc.DAO;

import mvc.model.Copia;
import java.util.List;
import java.util.Optional;

public class CopiaCSVDAOImpl implements GenericDAO<Copia, Integer>{
    @Override
    public void insert(Copia copia) throws DAOException {

    }

    @Override
    public void update(Copia copia) throws DAOException {

    }

    @Override
    public void delete(Integer key) throws DAOException {

    }

    @Override
    public Optional<Copia> findById(Integer key) throws DAOException {
        return Optional.empty();
    }

    @Override
    public List<Copia> findAll() throws DAOException {
        return List.of();
    }
}
