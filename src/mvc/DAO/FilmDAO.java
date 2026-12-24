package mvc.DAO;

import java.util.List;
import mvc.model.Film;
import mvc.model.enums.Genere;

public interface FilmDAO extends GenericDAO<Film, String> {
    List<Film> findByTitolo(String parteTitolo) throws DAOException;
    List<Film> findByGenere(Genere g) throws DAOException;
}
