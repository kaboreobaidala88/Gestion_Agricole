package com.gestion_agricole.controllers;

import com.gestion_agricole.entities.TravailAgricole;
import com.gestion_agricole.entities.Culture;
import com.gestion_agricole.services.TravailAgricoleService;
import com.gestion_agricole.services.CultureService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

@WebServlet(name = "TravailAgricoleServlet", urlPatterns = "/travaux")
public class TravailAgricoleServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final TravailAgricoleService travailService = new TravailAgricoleService();
    private final CultureService cultureService = new CultureService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String idStr = request.getParameter("id");

        try {
            if ("delete".equals(action) && idStr != null) {
                Long id = Long.valueOf(idStr);
                travailService.delete(id);
                response.sendRedirect(request.getContextPath() + "/travaux");
                return;
            }

            if ("edit".equals(action) && idStr != null) {
                TravailAgricole travail = travailService.findById(Long.valueOf(idStr));
                request.setAttribute("travailSaisi", travail);
                request.setAttribute("cultures", cultureService.findAll());
                request.getRequestDispatcher("/WEB-INF/vues/travaux/formulaireTravail.jsp").forward(request, response);
                return;
            }

            if ("new".equals(action)) {
                request.setAttribute("travailSaisi", new TravailAgricole());
                request.setAttribute("cultures", cultureService.findAll());
                request.getRequestDispatcher("/WEB-INF/vues/travaux/formulaireTravail.jsp").forward(request, response);
                return;
            }

            // Liste par défaut
            List<TravailAgricole> travaux = travailService.findAll();
            request.setAttribute("travaux", travaux);
            request.getRequestDispatcher("/WEB-INF/vues/travaux/listeTravaux.jsp").forward(request, response);

        } catch (Exception e) {
            request.setAttribute("erreurGlobal", "Erreur inattendue : " + e.getMessage());
            List<TravailAgricole> travaux = travailService.findAll();
            request.setAttribute("travaux", travaux);
            request.getRequestDispatcher("/WEB-INF/vues/travaux/listeTravaux.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        TravailAgricole travail = new TravailAgricole();
        String idStr = request.getParameter("id");

        if (idStr != null && !idStr.isEmpty()) {
            travail.setId(Long.valueOf(idStr));
        }

        try {
            Long cultureId = Long.valueOf(request.getParameter("cultureId"));
            Culture culture = cultureService.findById(cultureId);
            travail.setCulture(culture);

            travail.setDescription(request.getParameter("description"));

            String coutStr = request.getParameter("cout");
            if (coutStr == null || coutStr.trim().isEmpty()) {
                throw new IllegalArgumentException("Le coût est obligatoire.");
            }
            travail.setCout(new BigDecimal(coutStr));

            String dateStr = request.getParameter("dateTravail");
            if (dateStr != null && !dateStr.trim().isEmpty()) {
                travail.setDateTravail(LocalDate.parse(dateStr));
            } else {
                travail.setDateTravail(LocalDate.now());
            }

            travailService.save(travail);
            response.sendRedirect(request.getContextPath() + "/travaux");

        } catch (DateTimeParseException e) {
            request.setAttribute("erreur", "Format de date invalide. Utilisez AAAA-MM-JJ.");
            request.setAttribute("travailSaisi", travail);
            request.setAttribute("cultures", cultureService.findAll());
            request.getRequestDispatcher("/WEB-INF/vues/travaux/formulaireTravail.jsp").forward(request, response);

        } catch (IllegalArgumentException e) {
            request.setAttribute("erreur", e.getMessage());
            request.setAttribute("travailSaisi", travail);
            request.setAttribute("cultures", cultureService.findAll());
            request.getRequestDispatcher("/WEB-INF/vues/travaux/formulaireTravail.jsp").forward(request, response);

        } catch (Exception e) {
            request.setAttribute("erreur", "Erreur inattendue : " + e.getMessage());
            request.setAttribute("travailSaisi", travail);
            request.setAttribute("cultures", cultureService.findAll());
            request.getRequestDispatcher("/WEB-INF/vues/travaux/formulaireTravail.jsp").forward(request, response);
        }
    }
}
