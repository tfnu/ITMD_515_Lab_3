/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.tfnu.web;

import edu.iit.sat.itmd4515.tfnu.model.Film;
import jakarta.annotation.Resource;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sql.DataSource;

/**
 *
 * @author Tripti FNU (A20503656)
 */
@WebServlet(urlPatterns = {"/film", "/fm"})
public class FilmServlet extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(FilmServlet.class.getName());

    @Resource
    Validator validator;
    
    @Resource(name = "java:app/jdbc/itmd4515DS")
    DataSource ds;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOG.info("FilmServlet.doGet()");

        resp.sendRedirect(req.getContextPath() + "/index.html");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOG.info("FilmServlet.doPost()");

        String filmIdParam = req.getParameter("filmId");
        String titleParam = req.getParameter("title");
        String languageIdParam = req.getParameter("languageId");
        String rentalDurationParam = req.getParameter("rentalDuration");
        String rentalRateParam = req.getParameter("rentalRate");
        String replacementCostParam = req.getParameter("replacementCost");
        String lastUpdateParam = req.getParameter("lastUpdate");
        String descriptionParam = req.getParameter("description");

        // Conversions of the data types
        Integer filmId = null;
        if (filmIdParam != null && !filmIdParam.isBlank()) {
            filmId = Integer.valueOf(filmIdParam);
        }

        Integer languageId = null;
        if (languageIdParam != null && !languageIdParam.isBlank()) {
            languageId = Integer.valueOf(languageIdParam);
        }

        Integer rentalDuration = null;
        if (rentalDurationParam != null && !rentalDurationParam.isBlank()) {
            rentalDuration = Integer.valueOf(rentalDurationParam);
        }

        BigDecimal rentalRate = null;
        if (filmIdParam != null && !filmIdParam.isBlank()) {
            rentalRate = new BigDecimal(rentalRateParam);
        }

        BigDecimal replacementCost = null;
        if (replacementCostParam != null && !replacementCostParam.isBlank()) {
            replacementCost = new BigDecimal(replacementCostParam);
        }

        LocalDate lastUpdate = null;
        if (lastUpdateParam != null && !lastUpdateParam.isBlank()) {
            lastUpdate = LocalDate.parse(lastUpdateParam);
        }

        LOG.info(filmId + " " + titleParam + " " + languageId + " " + rentalDuration + " " + rentalRate + " " + replacementCost + " " + lastUpdate + " " + descriptionParam);

        Film film = new Film(filmId, titleParam, languageId, rentalDuration, rentalRate, replacementCost, lastUpdate, descriptionParam);

        Set<ConstraintViolation<Film>> violations = validator.validate(film);

        if (violations.size() > 0) {
            for (ConstraintViolation<Film> violation : violations) {
                LOG.info(violation.toString());
            }
            
            req.setAttribute("violations", violations);
            req.setAttribute("film", film);
            RequestDispatcher dispatcher = req.getRequestDispatcher("film.jsp");
            dispatcher.forward(req, resp);
            

        } else {

            try {
                // create a new film if there are no violations
                createAFilm(film);
            } catch (SQLException ex) {
                LOG.log(Level.SEVERE, null, ex);
            }
            
            req.setAttribute("film", film);
            RequestDispatcher dispatcher = req.getRequestDispatcher("confirmation.jsp");
            dispatcher.forward(req, resp);
            
        }

    }
    
        private void createAFilm(Film film) throws SQLException {

        String query = "Insert into film "
                + "(film_id, title, language_id, rental_duration, rental_rate, replacement_cost, last_update, description) "
                + "values (?,?,?,?,?,?,?,?)";

        try (   Connection conn = ds.getConnection();
                PreparedStatement pst = conn.prepareStatement(query);) {
            pst.setInt(1, film.getFilmId());
            pst.setString(2, film.getTitle());
            pst.setInt(3, film.getLanguageId());
            pst.setInt(4, film.getRentalDuration());
            pst.setBigDecimal(5, film.getRentalRate());
            pst.setBigDecimal(6, film.getReplacementCost());
            pst.setTimestamp(7, new Timestamp(System.currentTimeMillis())); // Setting Last update to current time stamp.
            pst.setString(8, film.getDescription());

            pst.executeUpdate();

        }catch(SQLException ex){
            LOG.log(Level.SEVERE, null, ex);
        }

    }


}
