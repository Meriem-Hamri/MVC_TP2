package ma.ilisi;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

// Contrôleur : reçoit les requêtes, utilise le bean Jeu et choisit la JSP
@WebServlet("/jeu")
public class JeuServlet extends HttpServlet {

    // GET : commencer une nouvelle partie
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        session.setAttribute("jeu", new Jeu());
        request.getRequestDispatcher("/jeu.jsp").forward(request, response);
    }

    // POST : le joueur envoie un nombre
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Jeu jeu = (Jeu) session.getAttribute("jeu");

        // Pas de partie en cours (session expirée ou partie déjà terminée)
        if (jeu == null) {
            response.sendRedirect(request.getContextPath() + "/jeu");
            return;
        }

        int nombre;
        try {
            nombre = Integer.parseInt(request.getParameter("nombre"));
        } catch (NumberFormatException e) {
            nombre = 0; // saisie invalide
        }

        String page = "/jeu.jsp";
        if (nombre < 1 || nombre > 100) {
            // une saisie invalide ne compte pas comme tentative
            jeu.setMessage("Vous devez saisir un nombre entre 1 et 100");
        } else if (jeu.jouer(nombre)) {
            page = "/felicitations.jsp";
        } else if (jeu.getTentatives() >= 10) {
            page = "/echec.jsp";
        }

        // Partie terminée : on l'enlève de la session,
        // la JSP utilise le bean qui est dans la requête
        request.setAttribute("jeu", jeu);
        if (!page.equals("/jeu.jsp")) {
            session.removeAttribute("jeu");
        }
        request.getRequestDispatcher(page).forward(request, response);
    }
}
