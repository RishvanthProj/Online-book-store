package servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.bittercode.model.UserRole;
import com.bittercode.util.StoreUtil;
//Http Servlet extended class for showing the about information
public class AboutServlet extends HttpServlet {

    public void service(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        PrintWriter pw = res.getWriter();
        res.setContentType("text/html");
        //If the store is logged in as customer or seller show about info
        if (StoreUtil.isLoggedIn(UserRole.CUSTOMER, req.getSession())) {
            RequestDispatcher rd = req.getRequestDispatcher("CustomerHome.html");
            rd.include(req, res);
            StoreUtil.setActiveTab(pw, "about");
            pw.println("<div class=\"container mt-5\" style=\"max-width: 800px; background: white; padding: 30px; border-radius: 10px; box-shadow: 0 4px 15px rgba(0,0,0,0.1); margin: 30px auto;\">"
                    + "    <h2 class=\"text-center mb-4\" style=\"color: #2c3e50; font-family: 'Playfair Display', serif;\">About Laya's Book Haven</h2>"
                    + "    <p class=\"lead text-muted text-center\">Your ultimate literary sanctuary, curated with passion and designed for book lovers.</p>"
                    + "    <hr class=\"my-4\">"
                    + "    <div class=\"row\">"
                    + "        <div class=\"col-md-12\">"
                    + "            <p>Welcome to <strong>Laya's Book Haven</strong>! We believe that books are quiet and extremely faithful friends; they are the most accessible and wisest of counselors, and the most patient of teachers.</p>"
                    + "            <p>Our mission is to foster a vibrant community of readers by providing a curated, high-quality collection of books across diverse genres. Whether you're searching for standard computer science textbooks, poetry, classical literature, or technical references, Laya's Book Haven is here to help you embark on your next reading adventure.</p>"
                    + "            <h4 class=\"mt-4\" style=\"color: #1abc9c;\">What We Offer:</h4>"
                    + "            <ul>"
                    + "                <li><strong>Diverse Catalog:</strong> Handpicked titles ranging from technical guides to captivating novels.</li>"
                    + "                <li><strong>Seamless Experience:</strong> Clean, responsive interface to browse, manage, and purchase books.</li>"
                    + "                <li><strong>Dedicated Service:</strong> A dedicated platform built to ensure the highest satisfaction for readers and administrators alike.</li>"
                    + "            </ul>"
                    + "        </div>"
                    + "    </div>"
                    + "</div>");

        } else if (StoreUtil.isLoggedIn(UserRole.SELLER, req.getSession())) {
            RequestDispatcher rd = req.getRequestDispatcher("SellerHome.html");
            rd.include(req, res);
            StoreUtil.setActiveTab(pw, "about");
            pw.println("<div class=\"container mt-5\" style=\"max-width: 800px; background: white; padding: 30px; border-radius: 10px; box-shadow: 0 4px 15px rgba(0,0,0,0.1); margin: 30px auto;\">"
                    + "    <h2 class=\"text-center mb-4\" style=\"color: #2c3e50; font-family: 'Playfair Display', serif;\">About Laya's Book Haven</h2>"
                    + "    <p class=\"lead text-muted text-center\">Your ultimate literary sanctuary, curated with passion and designed for book lovers.</p>"
                    + "    <hr class=\"my-4\">"
                    + "    <div class=\"row\">"
                    + "        <div class=\"col-md-12\">"
                    + "            <p>Welcome to <strong>Laya's Book Haven</strong>! We believe that books are quiet and extremely faithful friends; they are the most accessible and wisest of counselors, and the most patient of teachers.</p>"
                    + "            <p>Our mission is to foster a vibrant community of readers by providing a curated, high-quality collection of books across diverse genres. Whether you're searching for standard computer science textbooks, poetry, classical literature, or technical references, Laya's Book Haven is here to help you embark on your next reading adventure.</p>"
                    + "            <h4 class=\"mt-4\" style=\"color: #1abc9c;\">What We Offer:</h4>"
                    + "            <ul>"
                    + "                <li><strong>Diverse Catalog:</strong> Handpicked titles ranging from technical guides to captivating novels.</li>"
                    + "                <li><strong>Seamless Experience:</strong> Clean, responsive interface to browse, manage, and purchase books.</li>"
                    + "                <li><strong>Dedicated Service:</strong> A dedicated platform built to ensure the highest satisfaction for readers and administrators alike.</li>"
                    + "            </ul>"
                    + "        </div>"
                    + "    </div>"
                    + "</div>");

        } else {
            //If the user is not logged in, ask to login first
            //Proceed only if logged in or forword to login page
            RequestDispatcher rd = req.getRequestDispatcher("login.html");
            rd.include(req, res);
            pw.println("<table class=\"tab\"><tr><td>Please Login First to Continue!!</td></tr></table>");
        }

    }

}
