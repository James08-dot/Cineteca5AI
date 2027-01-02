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
        List<Film> trovati = new ArrayList<>();
        List<Film> films = findAll();
        for(Film f : films){
            if(f.getTitolo().toLowerCase().contains(parteTitolo)){
                trovati.add(f);
            }
        }
            return trovati;
    }

    @Override
    public List<Film> findByGenere(Genere g) throws DAOException {
        List<Film> trovati = new ArrayList<>();
        List<Film> films = findAll();
        for(Film f : films){
            if(f.getGenere().equals(g)){
                trovati.add(f);
            }
        }
        return trovati;
    }

    @Override
    public void insert(Film film) throws DAOException {
        List<Film> films = findAll();
        for(Film f : films){
            if(f.getCodice().equals(film.getCodice())){
                throw new DAOException("Film già presente con codice "+film.getCodice());
            }
        }
        films.add(film);
    }
    //MANCHEREBBE UN SALVATAGGIO

    @Override
    public void update(Film film) throws DAOException {
        if(film == null){
            throw new DAOException("Film nulla");
        }
        List<Film> films = findAll();
        for(int i = 0; i < films.size(); i++){
            if(films.get(i).getCodice().equals(film.getCodice())){
                films.set(i,film);
                return;
            }
        }
        throw new DAOException("Nessun film con codice "+film.getCodice());
    }
    //MANCHEREBBE UN SALVATAGGIO

    @Override
    public void delete(String key) throws DAOException {
        if(key == null){
            throw new DAOException("Chiave nulla");
        }
        List<Film> films = findAll();
        for(Film f : films){
            if(f.getCodice() == key){
                films.remove(f);
                return;
            }
        }
        throw new DAOException("Nessun film con codice "+ key);
    }
    //MANCHEREBBE UN SALVATAGGIO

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
