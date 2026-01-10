package csu.web.mypetstore.web.servlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

import static csu.web.mypetstore.service.LogService.logView;

public class ViewLogServlet extends HttpServlet {
    private static final String LOG_FORM = "/WEB-INF/jsp/log/logging.jsp";

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        if(!session.getAttribute("nowPage").equals(LOG_FORM))
            logView(session,req,"浏览日志");
        session.setAttribute("nowPage",LOG_FORM);
        req.getRequestDispatcher(LOG_FORM).forward(req, resp);
    }
}
