package mvc.DAO;

import mvc.model.Prestito;

import java.io.File;
import java.util.List;

public class PrestitoCSVDAOImpl implements GenericDAO<Prestito, Integer> {

    private File prestitoFile;

    public PrestitoCSVDAOImpl() {
        prestitoFile = new File("data/prestiti.csv");
    }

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
