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

    public UtenteCSVDAOImpl() {
        userFile = new File("data/utenti.csv");
    }

    @Override
    public void insert(Utente utente) throws DAOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(userFile, StandardCharsets.UTF_8, true))) {
            writer.println(format(utente));
        } catch(IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Utente utente) throws DAOException {
        boolean updated = false;
        List<Utente> tmp = findAll();
        for (int i = 0; i < tmp.size() && !updated; i++) {
            if (tmp.get(i).getUsername().equals(utente.getUsername())) {
                tmp.set(i, utente);
                updated = true;
            }
        }
        if (!updated) throw new DAOException("Utente non trovato");

        writeAll(tmp);
    }

    @Override
    public void delete(String key) throws DAOException {
        List<Utente> tmp = findAll();
        boolean removed = tmp.removeIf(u -> u.getUsername().equals(key));
        if (!removed) throw new DAOException("Utente non trovato");
        writeAll(tmp);
    }

    @Override
    public Optional<Utente> findById(String key) throws DAOException {
        List<Utente> tmp = findAll();
        for (Utente u : tmp) {
            if (u.getUsername().equals(key))
                return Optional.of(u);
        }
        return Optional.empty();
    }

    @Override
    public List<Utente> findAll() throws DAOException {
        if (!userFile.exists()) return new ArrayList<>();
        List<Utente> tmp = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(userFile, StandardCharsets.UTF_8))) {
            reader.readLine();
            String l;
            while ((l = reader.readLine()) != null) {
                String[] data = l.split(";");
                if (Ruolo.valueOf(data[2]) == Ruolo.SOCIO)
                    tmp.add(new Utente(data[0], data[1], Ruolo.valueOf(data[2]), data[3]));
                else tmp.add(new Utente(data[0], data[1], Ruolo.valueOf(data[2]), ""));
            }
        } catch (IOException e) {
            return List.of();
        }
        return tmp;
    }

    private void writeAll(List<Utente> utenti) throws DAOException{
        try (PrintWriter writer = new PrintWriter(new FileWriter(userFile, StandardCharsets.UTF_8))) {
            writer.println("username;pwdHash;ruolo;tessera");
            for (Utente u : utenti) {
                writer.println(format(u));
            }
        } catch (IOException e) {
            throw new DAOException(e.getMessage());
        }
    }

    private String format(Utente utente) {
        return utente.getUsername()+";"+
                utente.getPwdHash()+";"+
                utente.getRuolo().name()+";"+
                utente.getTessera();
    }
}
