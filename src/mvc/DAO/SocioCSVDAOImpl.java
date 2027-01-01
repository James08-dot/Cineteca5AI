package mvc.DAO;

import mvc.model.Socio;

import java.io.File;
import java.util.List;

public class SocioCSVDAOImpl implements GenericDAO<Socio, String> {

    private File socioFile;

    public SocioCSVDAOImpl() {
        socioFile = new File("data/soci.csv");
    }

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
    public Socio findById(String key) throws DAOException {
        return null;
    }

    @Override
    public List<Socio> findAll() throws DAOException {
        return List.of();
    }
}
