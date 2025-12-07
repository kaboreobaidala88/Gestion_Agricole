//le controller de culture dont le rôle est de recevoir des requêtes envoyées par le navigateur et agit comme intermediaire entre l'utilisateur et l'application ici 
//ils relies le modèle a la vue (JSP ou HTML)

package com.gestion_agricole.controllers;

import com.gestion_agricole.entities.Culture;
import com.gestion_agricole.services.CultureService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

@WebServlet(name = "CultureServlet", urlPatterns = {"/cultures"})
public class CultureServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final CultureService cultureService = new CultureService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String idStr = request.getParameter("id");

        if ("delete".equals(action) && idStr != null) {
            try {
                cultureService.delete(Long.valueOf(idStr));
                response.sendRedirect(request.getContextPath() + "/cultures");
                return;
            } catch (Exception e) {
                request.setAttribute("erreurGlobal", "Impossible de supprimer la culture.");
            }
        }

        if ("edit".equals(action) && idStr != null) {
            Culture culture = cultureService.findById(Long.valueOf(idStr));
            request.setAttribute("cultureSaisie", culture);
            request.getRequestDispatcher("/WEB-INF/vues/cultures/formulaireCulture.jsp").forward(request, response);
            return;
        }

        if ("new".equals(action)) {
            request.setAttribute("cultureSaisie", new Culture());
            request.getRequestDispatcher("/WEB-INF/vues/cultures/formulaireCulture.jsp").forward(request, response);
            return;
        }

        List<Culture> cultures = cultureService.findAll();
        request.setAttribute("cultures", cultures);
        request.getRequestDispatcher("/WEB-INF/vues/cultures/listeCultures.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Culture culture = new Culture();
        String idStr = request.getParameter("id");
        if (idStr != null && !idStr.isEmpty()) culture.setId(Long.valueOf(idStr));

        culture.setNom(request.getParameter("nom"));
        culture.setVariete(request.getParameter("variete"));
        culture.setStatut(request.getParameter("statut"));

        try {
            String dateSemisStr = request.getParameter("dateSemis");
            if (dateSemisStr != null && !dateSemisStr.isEmpty()) {
                culture.setDateSemis(LocalDate.parse(dateSemisStr));
            }

            String dateRecoltePrevueStr = request.getParameter("dateRecoltePrevue");
            if (dateRecoltePrevueStr != null && !dateRecoltePrevueStr.isEmpty()) {
                culture.setDateRecoltePrevue(LocalDate.parse(dateRecoltePrevueStr));
            }

            String superficieStr = request.getParameter("superficie");
            if (superficieStr != null && !superficieStr.isEmpty()) {
                culture.setSuperficie(Double.parseDouble(superficieStr));
            }

            cultureService.save(culture);
            response.sendRedirect(request.getContextPath() + "/cultures");

        } catch (DateTimeParseException e) {
            request.setAttribute("erreur", "Format de date invalide (AAAA-MM-JJ).");
            request.setAttribute("cultureSaisie", culture);
            request.getRequestDispatcher("/WEB-INF/vues/cultures/formulaireCulture.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("erreur", "Erreur inattendue : " + e.getMessage());
            request.setAttribute("cultureSaisie", culture);
            request.getRequestDispatcher("/WEB-INF/vues/cultures/formulaireCulture.jsp").forward(request, response);
        }
    }
}
