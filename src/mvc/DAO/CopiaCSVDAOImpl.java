package mvc.DAO;

import mvc.controller.DAOFactory;
import mvc.model.Copia;
import mvc.model.Film;
import mvc.model.Utente;
import mvc.model.enums.Stato;
import mvc.model.enums.Supporto;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CopiaCSVDAOImpl implements GenericDAO<Copia, Integer>{

    private File copiaFile;

    public CopiaCSVDAOImpl() {
        copiaFile = new File("data/copie.csv");
    }

    @Override
    public void insert(Copia copia) throws DAOException {
        List<Copia> copie = findAll();
        for(Copia c : copie){
            if(c.getCodice_inventario() == copia.getCodice_inventario()){
                throw new DAOException("Copia già presente con codice "+copia.getCodice_inventario());
            }
        }
        copie.add(copia);
        writeAll(copie);
    }
    //MI SONO FATTO REVISIONARE DA CLAUDE E MI DICE CHE MANCA IL SALVATAGGIO DELLE AZIONI

    @Override
    public void update(Copia copia) throws DAOException {
        if(copia == null){
            throw new DAOException("Copia nulla");
        }
        List<Copia> copie = findAll();
        for(int i = 0; i < copie.size(); i++){
            if(copie.get(i).getCodice_inventario() == copia.getCodice_inventario()){
                copie.set(i,copia);
                return;
            }
        }
        throw new DAOException("Nessuna copia con codice "+copia.getCodice_inventario());
    }
    //MI SONO FATTO REVISIONARE DA CLAUDE E MI DICE CHE MANCA IL SALVATAGGIO DELLE AZIONI

    @Override
    public void delete(Integer key) throws DAOException {
        if(key == null){
            throw new DAOException("Chiave nulla");
        }
        List<Copia> copie = findAll();
        for(Copia c : copie){
            if(c.getCodice_inventario() == key){
                copie.remove(c);
                writeAll(copie);
                return;
            }
        }
        throw new DAOException("Nessuna copia con codice "+ key);
    }
    //MI SONO FATTO REVISIONARE DA CLAUDE E MI DICE CHE MANCA IL SALVATAGGIO DELLE AZIONI

    @Override
    public Copia findById(Integer key) throws DAOException {
        if (key == null) return null;
        List<Copia> tmp = findAll();
        for (Copia c : tmp) {
            if (c.getCodice_inventario() == key)
                return c;
        }
        return null;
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
                Film film = DAOFactory.getInstance().getFilmDAO().findById(data[1]);
                if (film == null)
                    new DAOException("Film non può essere null!");
                tmp.add(new Copia(Integer.parseInt(data[0]), film, Supporto.valueOf(data[2]), Stato.valueOf(data[3])));
            }
        } catch(IOException e) {
            return new ArrayList<>();
        }
        return tmp;
    }

    private void writeAll(List<Copia> copie) throws DAOException{
        try (PrintWriter writer = new PrintWriter(new FileWriter(copiaFile, StandardCharsets.UTF_8))) {
            writer.println("Codice inventario;film;supporto;stato");
            for (Copia c : copie) {
                writer.println(format(c));
            }
        } catch (IOException e) {
            throw new DAOException(e.getMessage());
        }
    }

    private String format(Copia c) {
        return c.getCodice_inventario()+";"+
                c.getFilm().getCodice()+";"+
                c.getSupporto().name()+";"+
                c.getStato();
    }

}
