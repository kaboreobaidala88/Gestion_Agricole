package com.gestion_agricole.controllers;

import com.gestion_agricole.entities.Intrant;
import com.gestion_agricole.services.IntrantService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet(name = "IntrantServlet", urlPatterns = {"/intrants"})
public class IntrantServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final IntrantService intrantService = new IntrantService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String idStr = request.getParameter("id");

        request.setAttribute("intrantsAlertes", intrantService.findIntrantsEnStockBas());

        if ("delete".equals(action) && idStr != null) {
            intrantService.delete(Long.valueOf(idStr));
            response.sendRedirect(request.getContextPath() + "/intrants");
            return;
        }

        if ("edit".equals(action) && idStr != null) {
            Intrant intrant = intrantService.findById(Long.valueOf(idStr));
            request.setAttribute("intrantSaisi", intrant);
            request.getRequestDispatcher("/WEB-INF/vues/intrants/formulaireIntrant.jsp").forward(request, response);
            return;
        }

        if ("new".equals(action)) {
            request.setAttribute("intrantSaisi", new Intrant());
            request.getRequestDispatcher("/WEB-INF/vues/intrants/formulaireIntrant.jsp").forward(request, response);
            return;
        }

        List<Intrant> intrants = intrantService.findAll();
        request.setAttribute("intrants", intrants);
        request.getRequestDispatcher("/WEB-INF/vues/intrants/listeIntrants.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Intrant intrant = new Intrant();
        String idStr = request.getParameter("id");
        if (idStr != null && !idStr.isEmpty()) intrant.setId(Long.valueOf(idStr));

        try {
            intrant.setNom(request.getParameter("nom"));
            intrant.setUnite(request.getParameter("unite"));

            String quantiteStr = request.getParameter("quantite");
            intrant.setQuantite(new BigDecimal(quantiteStr));

            String seuilAlerteStr = request.getParameter("seuilAlerte");
            intrant.setSeuilAlerte(Integer.parseInt(seuilAlerteStr));

            intrantService.save(intrant);
            response.sendRedirect(request.getContextPath() + "/intrants");

        } catch (Exception e) {
            request.setAttribute("erreur", "Erreur : " + e.getMessage());
            request.setAttribute("intrantSaisi", intrant);
            request.getRequestDispatcher("/WEB-INF/vues/intrants/formulaireIntrant.jsp").forward(request, response);
        }
    }
}
