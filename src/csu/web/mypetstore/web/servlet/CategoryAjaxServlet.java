package csu.web.mypetstore.web.servlet;

import csu.web.mypetstore.domain.Category;
import csu.web.mypetstore.domain.Product;
import csu.web.mypetstore.service.CatalogService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/CategoryAjaxServlet")
public class CategoryAjaxServlet extends HttpServlet {
    private String escapeJson(String value) {
        if (value == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            switch (c) {
                case '"':
                    sb.append("\\\"");
                    break;
                case '\\':
                    sb.append("\\\\");
                    break;
                case '/':
                    sb.append("\\/");
                    break;
                case '\b':
                    sb.append("\\b");
                    break;
                case '\f':
                    sb.append("\\f");
                    break;
                case '\n':
                    sb.append("\\n");
                    break;
                case '\r':
                    sb.append("\\r");
                    break;
                case '\t':
                    sb.append("\\t");
                    break;
                default:
                    sb.append(c);
            }
        }
        return sb.toString();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String categoryId = req.getParameter("categoryId");
        if (categoryId == null || categoryId.isEmpty()) {
            categoryId = req.getParameter("categoryId");
        }
        if (categoryId == null || categoryId.isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.setContentType("application/json;charset=UTF-8");
            PrintWriter out = resp.getWriter();
            out.print("{\"error\":\"missing categoryId\"}");
            out.flush();
            out.close();
            return;
        }
        CatalogService catalogservice = new CatalogService();
        Category category = catalogservice.getCategory(categoryId);
        if (category == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            resp.setContentType("application/json;charset=UTF-8");
            PrintWriter out = resp.getWriter();
            out.print("{\"error\":\"category not found\"}");
            out.flush();
            out.close();
            return;
        }
        List<Product> productlist = catalogservice.getProductListByCategory(categoryId);

        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        StringBuilder json = new StringBuilder();
        json.append("{");
        json.append("\"categoryname\":\"").append(escapeJson(category.getName())).append("\",");
        json.append("\"description\":\"").append(escapeJson(category.getDescription())).append("\",");
        json.append("\"products\":[");

        for (int i = 0; i < productlist.size(); i++) {
            Product product = productlist.get(i);
            json.append("{");
            json.append("\"productId\":\"").append(escapeJson(product.getProductId())).append("\",");
            json.append("\"productname\":\"").append(escapeJson(product.getName())).append("\"");
            json.append("}");
            if (i < productlist.size() - 1) {
                json.append(",");
            }
        }

        json.append("]}");

        out.print(json.toString());
        out.flush();
        out.close();
    }
}
