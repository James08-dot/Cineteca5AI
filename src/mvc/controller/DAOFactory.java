package mvc.controller;

import mvc.DAO.*;
import mvc.model.*;

public class DAOFactory {

    private static DAOFactory instance;

    private FilmDAO filmDAO;
    private GenericDAO<Copia, Integer> copiaDAO;
    private GenericDAO<Prestito, Integer> prestitoDAO;
    private GenericDAO<Socio, String> socioDAO;
    private GenericDAO<Utente, String> utenteDAO;
    private GenericDAO<Regista, Integer> registaDAO;

    public static DAOFactory getInstance() {
        if (instance == null) instance = new DAOFactory();
        return instance;
    }

    private DAOFactory() {

    }

    public FilmDAO getFilmDAO() {
        if (filmDAO == null) filmDAO = new FilmCSVDAOImpl();
        return filmDAO;
    }

    public GenericDAO<Copia, Integer> getCopiaDAO() {
        if (copiaDAO == null) copiaDAO = new CopiaCSVDAOImpl();
        return copiaDAO;
    }

    public GenericDAO<Prestito, Integer> getPrestitoDAO() {
        if (prestitoDAO == null) prestitoDAO = new PrestitoCSVDAOImpl();
        return prestitoDAO;
    }

    public GenericDAO<Socio, String> getSocioDAO() {
        if (socioDAO == null) socioDAO = new SocioCSVDAOImpl();
        return socioDAO;
    }

    public GenericDAO<Utente, String> getUtenteDAO() {
        if (utenteDAO == null) utenteDAO = new UtenteCSVDAOImpl();
        return utenteDAO;
    }

    public GenericDAO<Regista, Integer> getRegistaDAO() {
        if (registaDAO == null) registaDAO = new RegistaDAOImpl();
        return registaDAO;
    }
}
