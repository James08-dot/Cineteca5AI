package mvc.controller;

import mvc.DAO.*;
import mvc.model.*;

public class DAOFactory {

    private static DAOFactory instance;

    private FilmDAO filmDAO;
    private CopiaCSVDAOImpl copiaDAO;
    private PrestitoCSVDAOImpl prestitoDAO;
    private SocioCSVDAOImpl socioDAO;
    private UtenteCSVDAOImpl utenteDAO;
    private RegistaDAOImpl registaDAO;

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

    public CopiaCSVDAOImpl getCopiaDAO() {
        if (copiaDAO == null) copiaDAO = new CopiaCSVDAOImpl();
        return copiaDAO;
    }

    public PrestitoCSVDAOImpl getPrestitoDAO() {
        if (prestitoDAO == null) prestitoDAO = new PrestitoCSVDAOImpl();
        return prestitoDAO;
    }

    public SocioCSVDAOImpl getSocioDAO() {
        if (socioDAO == null) socioDAO = new SocioCSVDAOImpl();
        return socioDAO;
    }

    public UtenteCSVDAOImpl getUtenteDAO() {
        if (utenteDAO == null) utenteDAO = new UtenteCSVDAOImpl();
        return utenteDAO;
    }

    public RegistaDAOImpl getRegistaDAO() {
        if (registaDAO == null) registaDAO = new RegistaDAOImpl();
        return registaDAO;
    }
}
