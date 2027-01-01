package mvc.DAO;

import mvc.model.Prestito;
import java.util.List;
import java.util.Optional;

public class PrestitoCSVDAOImpl implements GenericDAO<Prestito, Integer>{
    @Override
    public void insert(Prestito prestito) throws DAOException {

    }

    @Override
    public void update(Prestito prestito) throws DAOException {

    }

    @Override
    public void delete(Integer key) throws DAOException {

    }

    @Override
    public Prestito findById(Integer key) throws DAOException {
        return null;
    }

    @Override
    public List<Prestito> findAll() throws DAOException {
        return List.of();
    }
}
