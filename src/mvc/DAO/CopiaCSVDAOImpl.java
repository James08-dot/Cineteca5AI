package mvc.DAO;

import mvc.controller.DAOFactory;
import mvc.model.Copia;
import mvc.model.Film;
import mvc.model.enums.Stato;
import mvc.model.enums.Supporto;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CopiaCSVDAOImpl implements GenericDAO<Copia, Integer>{

    private File copiaFile;

    @Override
    public void insert(Copia copia) throws DAOException {

    }

    @Override
    public void update(Copia copia) throws DAOException {

    }

    @Override
    public void delete(Integer key) throws DAOException {

    }

    @Override
    public Optional<Copia> findById(Integer key) throws DAOException {
        if (key == null) return Optional.empty();
        List<Copia> tmp = findAll();
        for (Copia c : tmp) {
            if (c.getCodice_inventario() == key)
                return Optional.of(c);
        }
        return Optional.empty();
    }

    @Override
    public List<Copia> findAll() throws DAOException {
        if (!copiaFile.exists()) return new ArrayList<>();
        List<Copia> tmp = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(copiaFile, StandardCharsets.UTF_8))) {
            reader.readLine();
            String l;
            while((l = reader.readLine()) != null) {
                l = reader.readLine();
                String[] data = l.split(";");
                Film film = DAOFactory.getInstance().getFilmDAO().findById(data[1]).orElseThrow(() -> new DAOException("Film non può essere null!"));
                tmp.add(new Copia(Integer.parseInt(data[0]), film, Supporto.valueOf(data[2]), Stato.valueOf(data[3])));
            }
        } catch(IOException e) {
            return new ArrayList<>();
        }
        return tmp;
    }
}
