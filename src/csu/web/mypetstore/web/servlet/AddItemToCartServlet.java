package csu.web.mypetstore.web.servlet;

import csu.web.mypetstore.domain.CartItem;
import csu.web.mypetstore.domain.Item;
import csu.web.mypetstore.domain.Product;
import csu.web.mypetstore.service.CartService;
import csu.web.mypetstore.service.CatalogService;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static csu.web.mypetstore.service.LogService.logCartAction1;
import static csu.web.mypetstore.service.LogService.logView;

public class AddItemToCartServlet extends HttpServlet {

    public static final String CART_FORM = "/WEB-INF/jsp/cart/cart.jsp";
    CatalogService catalogService = new CatalogService();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String itemId = req.getParameter("workingItemId");
        HttpSession session = req.getSession();
        Item item = catalogService.getItem(itemId);
        Product product = item.getProduct();

        String userId = (String) session.getAttribute("loginUserId");
        if (userId == null) {
            logView(session,req,"登录界面");
            session.setAttribute("nowPage","/WEB-INF/jsp/account/signon.jsp");
            resp.sendRedirect("signOnForm");
            return;
        }
        CartService cartService = new CartService();
        int cartId = cartService.getCartId(userId);
        int quantity=0;
        List<CartItem> cartList=new ArrayList<CartItem>(cartService.loadCart(cartId));
        for(CartItem cartItem:cartList){
            if(cartItem.getItem().getItemId().equals(itemId)) {
                quantity=cartItem.getQuantity();
                break;
            }
        }
        if(quantity==0) {
            cartService.addItem(cartId, itemId);
        } else {
            cartService.changeQuantity(cartId, itemId,quantity+1);
        }
        req.setAttribute("cartList", cartService.loadCart(cartId));
        req.setAttribute("subTotal", cartService.calculateSubTotal(cartId));
        session.setAttribute("nowPage",CART_FORM);
        logCartAction1(session,req,"添加",itemId, product.getName(), 1);
        req.getRequestDispatcher(CART_FORM).forward(req, resp);
    }
}
