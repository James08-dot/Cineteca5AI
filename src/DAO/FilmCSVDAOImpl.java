package DAO;

import Singleton.DAOFactory;
import mvc.model.Film;
import mvc.model.Regista;
import mvc.model.Utente;
import mvc.model.enums.Genere;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class FilmCSVDAOImpl implements FilmDAO{

    private File catalogoFile;

    public FilmCSVDAOImpl() {
        catalogoFile = new File("data/catalogo.csv");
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
        try (PrintWriter writer = new PrintWriter(new FileWriter(catalogoFile, StandardCharsets.UTF_8, true))) {
            writer.println(format(film));
        } catch(IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Film film) throws DAOException {
        boolean updated = false;
        List<Film> tmp = findAll();
        for (int i = 0; i < tmp.size() && !updated; i++) {
            if (tmp.get(i).getCodice().equals(film.getCodice())) {
                tmp.set(i, film);
                updated = true;
            }
        }
        if (!updated) throw new DAOException("Utente non trovato");

        writeAll(tmp);
    }

    @Override
    public void delete(String key) throws DAOException {
        List<Film> tmp = findAll();
        boolean removed = tmp.removeIf(u -> u.getCodice().equals(key));
        if (!removed) throw new DAOException("Film non trovato");
        writeAll(tmp);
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
        if (!catalogoFile.exists()) return new ArrayList<>();
        List<Film> tmp = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(catalogoFile, StandardCharsets.UTF_8))) {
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

    private void writeAll(List<Film> catalogo) throws DAOException{
        try (PrintWriter writer = new PrintWriter(new FileWriter(catalogoFile, StandardCharsets.UTF_8))) {
            writer.println("codice;titolo;durata min;genere;regista;trama;classificazione età");
            for (Film f : catalogo) {
                writer.println(format(f));
            }
        } catch (IOException e) {
            throw new DAOException(e.getMessage());
        }
    }

    private String format(Film film) {
        return film.getCodice()+";"+
                film.getTitolo()+";"+
                film.getDurata_min()+";"+
                film.getGenere().name()+";"+
                film.getRegista().getCodice()+";"+
                film.getTrama()+";"+
                film.getClassificazione_eta();
    }
}
