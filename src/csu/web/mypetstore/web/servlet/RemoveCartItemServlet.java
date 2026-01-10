package csu.web.mypetstore.web.servlet;

import csu.web.mypetstore.domain.Item;
import csu.web.mypetstore.domain.Product;
import csu.web.mypetstore.service.CartService;
import csu.web.mypetstore.service.CatalogService;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

import static csu.web.mypetstore.service.LogService.logCartAction2;
import static csu.web.mypetstore.service.LogService.logView;

public class RemoveCartItemServlet extends HttpServlet {

    private static final String CART_FORM = "/WEB-INF/jsp/cart/cart.jsp";
    private static final String ERROR_FORM = "/WEB-INF/jsp/common/error.jsp";
    CatalogService catalogService = new CatalogService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession();
        String userId = (String) session.getAttribute("loginUserId");

        if (userId == null) {
            logView(session,req,"登录界面");
            session.setAttribute("nowPage","/WEB-INF/jsp/account/signon.jsp");
            resp.sendRedirect("signOnForm");
            return;
        }

        String itemId = req.getParameter("workingItemId");
        if (itemId == null) {
            session.setAttribute("errorMsg", "No itemId provided.");
            req.getRequestDispatcher(ERROR_FORM).forward(req, resp);
            return;
        }

        CartService cartService = new CartService();
        int cartId = cartService.getCartId(userId);
        Item item = catalogService.getItem(itemId);
        Product product = item.getProduct();
        cartService.removeItem(cartId, itemId);
        req.setAttribute("cartList", cartService.loadCart(cartId));
        req.setAttribute("subTotal", cartService.calculateSubTotal(cartId));
        logCartAction2(session,req,"移除",itemId, product.getName());
        req.getRequestDispatcher(CART_FORM).forward(req, resp);
    }

}
