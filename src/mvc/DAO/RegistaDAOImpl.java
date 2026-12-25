package mvc.DAO;

import mvc.model.Regista;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

public class RegistaDAOImpl implements GenericDAO<Regista, Integer>{

    private HashMap<Integer, Regista> registi;

    public RegistaDAOImpl() {
        registi = new HashMap<>();
    }

    @Override
    public void insert(Regista regista) throws DAOException {
        if (regista == null) return;
        registi.put(regista.getCodice(), regista);
    }

    @Override
    public void update(Regista regista) throws DAOException {
        insert(regista);
    }

    @Override
    public void delete(Integer key) throws DAOException {
        if (key == null) return;
        registi.remove(key);
    }

    @Override
    public Optional<Regista> findById(Integer key) throws DAOException {
        return Optional.of(registi.get(key));
    }

    @Override
    public List<Regista> findAll() throws DAOException {
        return new ArrayList<>(registi.values());
    }
}
