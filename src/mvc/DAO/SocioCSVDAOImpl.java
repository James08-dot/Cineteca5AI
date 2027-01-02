package mvc.DAO;

import mvc.model.Copia;
import mvc.model.Socio;
import mvc.model.Utente;
import mvc.model.enums.Ruolo;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class SocioCSVDAOImpl implements GenericDAO<Socio, String> {

    private File socioFile;

    public SocioCSVDAOImpl() {
        socioFile = new File("data/soci.csv");
    }

    @Override
    public void insert(Socio socio) throws DAOException {
        List<Socio> soci = findAll();
        for(Socio s : soci){
            if(s.getNome().equals(socio.getNome())){
                throw new DAOException("socio già presente con nome "+socio.getNome());
            }
        }
        soci.add(socio);
        writeAll(soci);
    }

    @Override
    public void update(Socio socio) throws DAOException {
        if(socio == null){
            throw new DAOException("socio nullo");
        }
        List<Socio> soci = findAll();
        for(int i = 0; i < soci.size(); i++){
            if(soci.get(i).getNome().equals(socio.getNome())){
                soci.set(i,socio);
                writeAll(soci);
                return;
            }
        }
        throw new DAOException("Nessun socio con nome "+socio.getNome());
    }

    @Override
    public void delete(String key) throws DAOException {
        if(key == null){
            throw new DAOException("Chiave nulla");
        }
        List<Socio> soci = findAll();
        for(Socio s : soci){
            if(s.getNome().equals(key)){
                soci.remove(s);
                writeAll(soci);
                return;
            }
        }
        throw new DAOException("Nessun socio con nome "+ key);
    }

    @Override
    public Socio findById(String key) throws DAOException {
        List<Socio> tmp = findAll();
        for (Socio s : tmp) {
            if (s.getNome().equals(key))
                return s;
        }
        return null;
    }

    @Override
    public List<Socio> findAll() throws DAOException {
        if (!socioFile.exists()) return new ArrayList<>();
        List<Socio> tmp = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(socioFile, StandardCharsets.UTF_8))) {
            reader.readLine();
            String l;
            while ((l = reader.readLine()) != null) {
                String[] data = l.split(";");
                tmp.add(new Socio(data[0], data[1], data[2], data[3], data[4], data[5], Boolean.parseBoolean(data[6])));
            }
        } catch (IOException e) {
            return List.of();
        }
        return tmp;
    }

    private void writeAll(List<Socio> soci) throws DAOException{
        try (PrintWriter writer = new PrintWriter(new FileWriter(socioFile, StandardCharsets.UTF_8))) {
            writer.println("tessera;nome;cognome;email;telefono;data iscrizione;attivo");
            for (Socio s : soci) {
                writer.println(format(s));
            }
        } catch (IOException e) {
            throw new DAOException(e.getMessage());
        }
    }

    private String format(Socio s) {
        return s.getTessera()+";"+
                s.getNome()+";"+
                s.getCognome()+";"+
                s.getEmail()+";"+
                s.getTelefono()+";"+
                s.getData_iscrizione()+";"+
                String.valueOf(s.getAttivo());
    }
}
