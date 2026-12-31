package mvc.DAO;

import mvc.controller.DAOFactory;
import mvc.model.Film;
import mvc.model.Regista;
import mvc.model.enums.Genere;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class FilmCSVDAOImpl implements FilmDAO{

    private File filmFile;

    public FilmCSVDAOImpl() {
        filmFile = new File("data/film.csv");
    }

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
    public Film findById(String key) throws DAOException {
        List<Film> tmp = findAll();
        for (Film f : tmp) {
            if (f.getCodice().equals(key))
                return f;
        }
        return null;
    }

    @Override
    public List<Film> findAll() throws DAOException {
        if (!filmFile.exists()) return new ArrayList<>();
        List<Film> tmp = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(filmFile, StandardCharsets.UTF_8))) {
            String l;
            while((l = reader.readLine()) != null) {
                l = reader.readLine();
                String[] data = l.split(";");
                Regista r = DAOFactory.getInstance().getRegistaDAO()
                        .findById(Integer.parseInt(data[4]));
                if (r == null)
                    throw new DAOException("Regista non può essere null!");
                tmp.add(new Film(data[0], data[1], data[2], Genere.valueOf(data[3]), r, data[5], data[6]));
            }
        } catch(IOException e) {
            return new ArrayList<>();
        }
        return tmp;
    }
}
