package mvc.DAO;

import mvc.model.Socio;
import java.util.List;
import java.util.Optional;

public class SocioCSVDAOImpl implements GenericDAO<Socio, String>{
    @Override
    public void insert(Socio socio) throws DAOException {

    }

    @Override
    public void update(Socio socio) throws DAOException {

    }

    @Override
    public void delete(String key) throws DAOException {

    }

    @Override
    public Optional<Socio> findById(String key) throws DAOException {
        return Optional.empty();
    }

    @Override
    public List<Socio> findAll() throws DAOException {
        return List.of();
    }
}
