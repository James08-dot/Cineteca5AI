package mvc.DAO;

import mvc.controller.DAOFactory;
import mvc.model.Copia;
import mvc.model.Prestito;
import mvc.model.Socio;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class PrestitoCSVDAOImpl implements GenericDAO<Prestito, Integer> {

    private File prestitoFile;

    public PrestitoCSVDAOImpl() {
        prestitoFile = new File("data/prestiti.csv");
    }

    @Override
    public void insert(Prestito prestito) throws DAOException {
        List<Prestito> prestiti = findAll();
        for(Prestito p : prestiti){
            if(p.getCodice() == (prestito.getCodice())){
                throw new DAOException("Prestito già presente con codice "+prestito.getCodice());
            }
        }
        prestiti.add(prestito);
        writeAll(prestiti);
    }

    @Override
    public void update(Prestito prestito) throws DAOException {
        if(prestito == null){
            throw new DAOException("Film nulla");
        }
        List<Prestito> prestiti = findAll();
        for(int i = 0; i < prestiti.size(); i++){
            if(prestiti.get(i).getCodice() == prestito.getCodice()){
                prestiti.set(i,prestito);
                writeAll(prestiti);
                return;
            }
        }
        throw new DAOException("Nessun prestito con codice "+prestito.getCodice());
    }

    @Override
    public void delete(Integer key) throws DAOException {
        if(key == null){
            throw new DAOException("Chiave nulla");
        }
        List<Prestito> prestiti = findAll();
        for(Prestito p : prestiti){
            if(p.getCodice() == key){
                prestiti.remove(p);
                writeAll(prestiti);
                return;
            }
        }
        throw new DAOException("Nessun prestito con codice "+ key);
    }

    @Override
    public Prestito findById(Integer key) throws DAOException {
        return null;
    }

    @Override
    public List<Prestito> findAll() throws DAOException {
        if (!prestitoFile.exists()) return new ArrayList<>();
        List<Prestito> tmp = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(prestitoFile, StandardCharsets.UTF_8))) {
            String l;
            while((l = reader.readLine()) != null) {
                l = reader.readLine();
                String[] data = l.split(";");
                Copia c = DAOFactory.getInstance().getCopiaDAO().findById(Integer.parseInt(data[1]));
                Socio s = DAOFactory.getInstance().getSocioDAO().findById(data[2]);
                if(c == null || s == null){
                    new DAOException("Copia non può essere null!");
                }
                tmp.add(new Prestito(Integer.parseInt(data[0]), c, s, data[3], data[4], data[5]));
            }
        } catch(IOException e) {
            return new ArrayList<>();
        }
        return tmp;
    }

    private void writeAll(List<Prestito> prestiti) throws DAOException{
        try (PrintWriter writer = new PrintWriter(new FileWriter(prestitoFile, StandardCharsets.UTF_8))) {
            writer.println("codice;copia;socio;data inizio;data scadenza; data sostituzione");
            for (Prestito p : prestiti) {
                writer.println(format(p));
            }
        } catch (IOException e) {
            throw new DAOException(e.getMessage());
        }
    }

    private String format(Prestito p) {
        return p.getCodice()+";"+
                p.getCopia().getCodice_inventario()+";"+
                p.getSocio().getNome()+";"+
                p.getData_inizio()+";"+
                p.getData_scadenza()+";"+
                p.getData_restituzione();
    }

}
