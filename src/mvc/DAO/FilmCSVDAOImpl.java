package mvc.DAO;

import mvc.model.Film;
import mvc.model.enums.Genere;

import java.io.File;
import java.util.List;
import java.util.Optional;

public class FilmCSVDAOImpl implements FilmDAO{

    private File userFile;

    @Override
    public List<Film> findByTitolo(String parteTitolo) throws DAOException {
        return List.of();
    }

    @Override
    public List<Film> findByGenere(Genere g) throws DAOException {
        return List.of();
    }

    @Override
    public void insert(Film film) throws DAOException {

    }

    @Override
    public void update(Film film) throws DAOException {

    }

    @Override
    public void delete(String key) throws DAOException {

    }

    @Override
    public Optional<Film> findById(String key) throws DAOException {
        return Optional.empty();
    }

    @Override
    public List<Film> findAll() throws DAOException {
        return List.of();
    }
}
