package com.gestion_agricole.controllers;

import com.gestion_agricole.entities.Finances;
import com.gestion_agricole.entities.TypeTransaction; // ✅ import de l'enum
import com.gestion_agricole.services.FinanceService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

@WebServlet(name = "FinanceServlet", urlPatterns = {"/finances"})
public class FinanceServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final FinanceService financeService = new FinanceService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String idStr = request.getParameter("id");

        if ("delete".equals(action) && idStr != null) {
            financeService.delete(Long.valueOf(idStr));
            response.sendRedirect(request.getContextPath() + "/finances");
            return;
        }

        if ("edit".equals(action) && idStr != null) {
            Finances transaction = financeService.findById(Long.valueOf(idStr));
            request.setAttribute("transactionSaisie", transaction);
            request.getRequestDispatcher("/WEB-INF/vues/finances/formulaireTransaction.jsp").forward(request, response);
            return;
        }

        if ("new".equals(action)) {
            request.setAttribute("transactionSaisie", new Finances());
            request.getRequestDispatcher("/WEB-INF/vues/finances/formulaireTransaction.jsp").forward(request, response);
            return;
        }

        //  Liste des transactions
        List<Finances> transactions = financeService.findAll();
        request.setAttribute("transactions", transactions);

        //  Totaux financiers pour le dashboard
        request.setAttribute("totalRevenus", financeService.calculateTotal(TypeTransaction.REVENU));
        request.setAttribute("totalDepenses", financeService.calculateTotal(TypeTransaction.DEPENSE));
        request.setAttribute("revenuNet", financeService.calculateRevenuNet());

        //  Redirection vers la JSP
        request.getRequestDispatcher("/WEB-INF/vues/finances/listeTransactions.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Finances transaction = new Finances();
        String idStr = request.getParameter("id");
        if (idStr != null && !idStr.isEmpty()) {
            transaction.setId(Long.valueOf(idStr));
        }

        try {
            // Date
            String dateStr = request.getParameter("dateTransaction");
            if (dateStr != null && !dateStr.isEmpty()) {
                transaction.setDateTransaction(LocalDate.parse(dateStr));
            }

            // Description
            transaction.setDescription(request.getParameter("description"));

            // Montant
            String montantStr = request.getParameter("montant");
            if (montantStr == null || montantStr.isEmpty()) {
                throw new IllegalArgumentException("Le montant est obligatoire.");
            }
            transaction.setMontant(new BigDecimal(montantStr));

            // Type (conversion String -> Enum)
            String typeStr = request.getParameter("type");
            if (typeStr != null && !typeStr.isEmpty()) {
                transaction.setType(TypeTransaction.valueOf(typeStr));
            }

            // Sauvegarde
            financeService.save(transaction);
            response.sendRedirect(request.getContextPath() + "/finances");

        } catch (DateTimeParseException e) {
            request.setAttribute("erreur", "Format de date invalide (AAAA-MM-JJ).");
            request.setAttribute("transactionSaisie", transaction);
            request.getRequestDispatcher("/WEB-INF/vues/finances/formulaireTransaction.jsp").forward(request, response);

        } catch (IllegalArgumentException e) {
            request.setAttribute("erreur", e.getMessage());
            request.setAttribute("transactionSaisie", transaction);
            request.getRequestDispatcher("/WEB-INF/vues/finances/formulaireTransaction.jsp").forward(request, response);

        } catch (Exception e) {
            request.setAttribute("erreur", "Erreur inattendue : " + e.getMessage());
            request.setAttribute("transactionSaisie", transaction);
            request.getRequestDispatcher("/WEB-INF/vues/finances/formulaireTransaction.jsp").forward(request, response);
        }
    }
}
