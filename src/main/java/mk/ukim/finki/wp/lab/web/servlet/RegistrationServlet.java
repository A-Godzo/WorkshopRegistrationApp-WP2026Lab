package mk.ukim.finki.wp.lab.web.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mk.ukim.finki.wp.lab.service.RegistrationService;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.web.IWebExchange;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet(urlPatterns = "/servlet/registration")
public class RegistrationServlet extends HttpServlet {

    private final SpringTemplateEngine springTemplateEngine;
    private final RegistrationService registrationService;

    public RegistrationServlet(SpringTemplateEngine springTemplateEngine, RegistrationService registrationService) {
        this.springTemplateEngine = springTemplateEngine;
        this.registrationService = registrationService;
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        IWebExchange webExchange = JakartaServletWebApplication
                .buildApplication(getServletContext())
                .buildExchange(req, resp);

        WebContext context = new WebContext(webExchange);

        String title = req.getParameter("wShop");
        String name = req.getParameter("participantName");
        String email = req.getParameter("participantEmail");
        int numSeats = Integer.parseInt(req.getParameter("numSeats"));

        try {
            registrationService.register(title,name,email,numSeats, req.getRemoteUser());
        } catch (IllegalArgumentException e){

            String message = URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8);
            resp.sendRedirect("/?errorMessage="+message) ;
        }

        context.setVariable("name",name);
        context.setVariable("email",email);
        context.setVariable("ip",req.getRemoteAddr());
        context.setVariable("userAgent", req.getHeader("user-agent"));
        context.setVariable("title", title);
        context.setVariable("numSeats", numSeats);

        springTemplateEngine.process("registrationConfirmation.html",context,resp.getWriter());

    }
}
