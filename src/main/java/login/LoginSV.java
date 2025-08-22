
package login;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "LoginSV", urlPatterns = {"/LoginSV"})
public class LoginSV extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // datos del formulario
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // validación
        if ("usuario".equals(username) && "123".equals(password)) {
            response.sendRedirect("bienvenido.jsp"); 
        } else { 
            request.setAttribute("error", "Usuario o contraseña incorrectos.");
            request.getRequestDispatcher("LoginSV.jsp").forward(request, response);
        }
    }

}
