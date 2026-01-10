package csu.web.mypetstore.service;

import csu.web.mypetstore.domain.CartItem;
import csu.web.mypetstore.domain.Item;
import csu.web.mypetstore.persistance.CartDao;
import csu.web.mypetstore.persistance.impl.CartDaoImpl;

import java.math.BigDecimal;
import java.util.List;

public class CartService {

    private final CartDao cartDao = new CartDaoImpl();
    private final CatalogService catalogService = new CatalogService();

    public int getCartId(String userId){
        return cartDao.getOrCreateCartId(userId);
    }

    public List<CartItem> loadCart(int cartId){
        return cartDao.getCartItemList(cartId);
    }

    public void addItem(int cartId, String itemId){
        Item item = catalogService.getItem(itemId);
        boolean isInStock = catalogService.isItemInStock(itemId);
        CartItem cartItem = new CartItem();
        cartItem.setItem(item);
        cartItem.setQuantity(1);
        cartItem.setInStock(isInStock);

        cartDao.addItem(cartId, cartItem);
    }

    public void changeQuantity(int cartId, String itemId, int quantity){
        cartDao.updateItemQuantity(cartId, itemId, quantity);
    }

    public void removeItem(int cartId, String itemId){
        cartDao.deleteItem(cartId, itemId);
    }

    public void clear(int cartId){
        cartDao.clearCart(cartId);
    }

    public BigDecimal calculateSubTotal(int cartId) {
        List<CartItem> cartItems = loadCart(cartId);
        BigDecimal sum = new BigDecimal("0");

        for (CartItem ci : cartItems) {
            BigDecimal price = ci.getItem().getListPrice();
            BigDecimal quantity = new BigDecimal(ci.getQuantity());
            sum = sum.add(price.multiply(quantity));
        }
        return sum;
    }
}