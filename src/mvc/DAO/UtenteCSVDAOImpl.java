package mvc.DAO;

import mvc.model.Utente;
import mvc.model.enums.Ruolo;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.io.*;

public class UtenteCSVDAOImpl implements GenericDAO<Utente, String>{

    private File userFile;
    private ArrayList<Utente> tmp;

    public UtenteCSVDAOImpl() {
        userFile = new File("data/utenti.csv");
        tmp = new ArrayList<>();
    }

    @Override
    public void insert(Utente utente) throws DAOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(userFile, StandardCharsets.UTF_8), true)) {
            writer.println(utente.getCodice()+";"+
                    utente.getUsername()+";"+
                    utente.getPwdHash()+";"+
                    utente.getRuolo().name());
        } catch(IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Utente utente) throws DAOException {

    }

    @Override
    public void delete(String key) throws DAOException {

    }

    @Override
    public Optional<Utente> findById(String key) throws DAOException {
        return Optional.empty();
    }

    @Override
    public List<Utente> findAll() throws DAOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(userFile))) {
            String l = "";
            while ((l = reader.readLine()) != null) {
                String[] data = l.split(";");
                tmp.add(new Utente(Integer.parseInt(data[0]), data[1], data[2], Ruolo.valueOf(data[3])));
            }
        } catch (IOException e) {
            return List.of();
        }
        return tmp;
    }
}
