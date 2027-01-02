package mvc.DAO;

import mvc.controller.DAOFactory;
import mvc.model.Copia;
import mvc.model.Film;
import mvc.model.Regista;
import mvc.model.enums.Genere;

import java.io.*;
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
                writeAll(films);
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
        writeAll(films);
    }


    @Override
    public void update(Film film) throws DAOException {
        if(film == null){
            throw new DAOException("Film nulla");
        }
        List<Film> films = findAll();
        for(int i = 0; i < films.size(); i++){
            if(films.get(i).getCodice().equals(film.getCodice())){
                films.set(i,film);
                writeAll(films);
                return;
            }
        }
        throw new DAOException("Nessun film con codice "+film.getCodice());
    }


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

    private void writeAll(List<Film> films) throws DAOException{
        try (PrintWriter writer = new PrintWriter(new FileWriter(filmFile, StandardCharsets.UTF_8))) {
            writer.println("codice;titolo;durata min;genere;regista;trama;classificazione età");
            for (Film f : films) {
                writer.println(format(f));
            }
        } catch (IOException e) {
            throw new DAOException(e.getMessage());
        }
    }

    private String format(Film f) {
        return f.getCodice()+";"+
                f.getTitolo()+";"+
                f.getDurata_min()+";"+
                f.getRegista()+";"+
                f.getTrama()+";"+
                f.getClassificazione_eta();
    }

}
