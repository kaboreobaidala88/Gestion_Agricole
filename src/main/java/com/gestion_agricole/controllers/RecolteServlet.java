package com.gestion_agricole.controllers;

import com.gestion_agricole.entities.Recolte;
import com.gestion_agricole.entities.Culture;
import com.gestion_agricole.services.RecolteService;
import com.gestion_agricole.services.CultureService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

@WebServlet(name = "RecolteServlet", urlPatterns = "/recoltes")
public class RecolteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final RecolteService recolteService = new RecolteService();
    private final CultureService cultureService = new CultureService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String idStr = request.getParameter("id");

        try {
            if ("delete".equals(action) && idStr != null) {
                Long id = Long.valueOf(idStr);
                recolteService.delete(id);
                response.sendRedirect(request.getContextPath() + "/recoltes");
                return;
            }

            if ("edit".equals(action) && idStr != null) {
                Recolte recolte = recolteService.findById(Long.valueOf(idStr));
                request.setAttribute("recolteSaisie", recolte);
                request.setAttribute("culturesDisponibles", cultureService.findAll());
                request.getRequestDispatcher("/WEB-INF/vues/recoltes/formulaireRecolte.jsp").forward(request, response);
                return;
            }

            if ("new".equals(action)) {
                request.setAttribute("recolteSaisie", new Recolte());
                request.setAttribute("culturesDisponibles", cultureService.findAll());
                request.getRequestDispatcher("/WEB-INF/vues/recoltes/formulaireRecolte.jsp").forward(request, response);
                return;
            }

            // Liste par défaut
            List<Recolte> recoltes = recolteService.findAll();
            request.setAttribute("recoltes", recoltes);
            request.getRequestDispatcher("/WEB-INF/vues/recoltes/listeRecoltes.jsp").forward(request, response);

        } catch (Exception e) {
            request.setAttribute("erreurGlobal", "Erreur inattendue : " + e.getMessage());
            List<Recolte> recoltes = recolteService.findAll();
            request.setAttribute("recoltes", recoltes);
            request.getRequestDispatcher("/WEB-INF/vues/recoltes/listeRecoltes.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Recolte recolte = new Recolte();
        String idStr = request.getParameter("id");

        if (idStr != null && !idStr.isEmpty()) {
            recolte.setId(Long.valueOf(idStr));
        }

        try {
            Long cultureId = Long.valueOf(request.getParameter("cultureId"));
            Culture culture = cultureService.findById(cultureId);
            recolte.setCulture(culture);

            String quantiteStr = request.getParameter("quantite");
            if (quantiteStr == null || quantiteStr.trim().isEmpty()) {
                throw new IllegalArgumentException("La quantité est obligatoire.");
            }
            recolte.setQuantite(new BigDecimal(quantiteStr));

            recolte.setUnite(request.getParameter("unite"));

            String valeurStr = request.getParameter("valeurVenteEstimee");
            if (valeurStr != null && !valeurStr.trim().isEmpty()) {
                recolte.setValeurVenteEstimee(new BigDecimal(valeurStr));
            }

            String dateStr = request.getParameter("dateRecolte");
            if (dateStr != null && !dateStr.trim().isEmpty()) {
                recolte.setDateRecolte(LocalDate.parse(dateStr));
            } else {
                recolte.setDateRecolte(LocalDate.now());
            }

            recolteService.save(recolte);
            response.sendRedirect(request.getContextPath() + "/recoltes");

        } catch (DateTimeParseException e) {
            request.setAttribute("erreur", "Format de date invalide. Utilisez AAAA-MM-JJ.");
            request.setAttribute("recolteSaisie", recolte);
            request.setAttribute("culturesDisponibles", cultureService.findAll());
            request.getRequestDispatcher("/WEB-INF/vues/recoltes/formulaireRecolte.jsp").forward(request, response);

        } catch (IllegalArgumentException e) {
            request.setAttribute("erreur", e.getMessage());
            request.setAttribute("recolteSaisie", recolte);
            request.setAttribute("culturesDisponibles", cultureService.findAll());
            request.getRequestDispatcher("/WEB-INF/vues/recoltes/formulaireRecolte.jsp").forward(request, response);

        } catch (Exception e) {
            request.setAttribute("erreur", "Erreur inattendue : " + e.getMessage());
            request.setAttribute("recolteSaisie", recolte);
            request.setAttribute("culturesDisponibles", cultureService.findAll());
            request.getRequestDispatcher("/WEB-INF/vues/recoltes/formulaireRecolte.jsp").forward(request, response);
        }
    }
}
