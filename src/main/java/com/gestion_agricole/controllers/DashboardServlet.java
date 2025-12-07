// le controller du tableau de bord ou dashboard en anglais
package com.gestion_agricole.controllers;

import com.gestion_agricole.services.CultureService;
import com.gestion_agricole.services.TravailAgricoleService;
import com.gestion_agricole.services.RecolteService;
import com.gestion_agricole.services.IntrantService;
import com.gestion_agricole.services.FinanceService;
import com.gestion_agricole.entities.TypeTransaction;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "DashboardServlet", urlPatterns = {"/dashboard", "/"})
public class DashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Services
    private final CultureService cultureService = new CultureService();
    private final TravailAgricoleService travailAgricoleService = new TravailAgricoleService();
    private final RecolteService recolteService = new RecolteService();
    private final IntrantService intrantService = new IntrantService();
    private final FinanceService financeService = new FinanceService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            System.out.println("DEBUG: Appel de doGet() dans DashboardServlet.");

            // ✅ Cultures
            request.setAttribute("nbCultures", cultureService.findAll().size());

            //  Travaux
            request.setAttribute("nbTravaux", travailAgricoleService.findAll().size());

            //  Récoltes
            request.setAttribute("nbRecoltes", recolteService.findAll().size());

            //  Intrants
            request.setAttribute("totalQuantiteIntrants", intrantService.findTotalQuantite());
            request.setAttribute("intrantsAlertes", intrantService.findIntrantsEnStockBas());

            // Finances
            request.setAttribute("totalRevenus", financeService.calculateTotal(TypeTransaction.REVENU));
            request.setAttribute("totalDepenses", financeService.calculateTotal(TypeTransaction.DEPENSE));
            request.setAttribute("revenuNet", financeService.calculateRevenuNet());

            // Redirection vers la vue JSP
            request.getRequestDispatcher("/WEB-INF/vues/dashboard.jsp").forward(request, response);

        } catch (Exception e) {
            System.err.println("ERREUR lors du chargement du tableau de bord: " + e.getMessage());
            e.printStackTrace();

            request.setAttribute("erreurMessage", "Une erreur interne est survenue lors du chargement du tableau de bord.");
            request.setAttribute("detailException", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/vues/erreurs/erreur.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
