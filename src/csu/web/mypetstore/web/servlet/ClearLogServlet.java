package csu.web.mypetstore.web.servlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

import static csu.web.mypetstore.service.LogService.clearLogs;

public class ClearLogServlet extends HttpServlet {
    private static final String LOG_FORM = "/WEB-INF/jsp/log/logging.jsp";

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        clearLogs(session);
        req.getRequestDispatcher(LOG_FORM).forward(req, resp);
    }
}
