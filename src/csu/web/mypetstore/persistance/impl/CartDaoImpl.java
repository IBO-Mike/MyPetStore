package csu.web.mypetstore.persistance.impl;

import csu.web.mypetstore.domain.CartItem;
import csu.web.mypetstore.domain.Item;
import csu.web.mypetstore.persistance.CartDao;
import csu.web.mypetstore.persistance.DBUtil;
import csu.web.mypetstore.service.CatalogService;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CartDaoImpl implements CartDao {

    private static final String GET_OR_CREATE_CART =
            "SELECT cart_id FROM cart WHERE user_id = ?";
    private static final String INSERT_CART =
            "INSERT INTO cart(user_id) VALUES(?)";

    private static final String GET_CART_ITEMS =
            "SELECT item_id, quantity, is_in_stock FROM cart_item WHERE cart_id = ?";

    private static final String INSERT_ITEM =
            "INSERT INTO cart_item(cart_id, item_id, quantity, is_in_stock) VALUES (?, ?, ?, ?)";

    private static final String UPDATE_QUANTITY =
            "UPDATE cart_item SET quantity=? WHERE cart_id=? AND item_id=?";

    private static final String DELETE_ITEM =
            "DELETE FROM cart_item WHERE cart_id=? AND item_id=?";

    private static final String CLEAR_CART =
            "DELETE FROM cart_item WHERE cart_id=?";


    @Override
    public int getOrCreateCartId(String userId) {
        int result = -1;

        try {
            Connection conn = DBUtil.getConnection();

            PreparedStatement ps = conn.prepareStatement(GET_OR_CREATE_CART);
            ps.setString(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                result = rs.getInt(1);
            } else {
                PreparedStatement insert = conn.prepareStatement(INSERT_CART, Statement.RETURN_GENERATED_KEYS);
                insert.setString(1, userId);
                insert.executeUpdate();

                ResultSet key = insert.getGeneratedKeys();
                if (key.next()) {
                    result = key.getInt(1);
                }
                key.close();
                insert.close();
            }

            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e){
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public List<CartItem> getCartItemList(int cartId) {
        List<CartItem> list = new ArrayList<>();

        try {
            Connection conn = DBUtil.getConnection();

            PreparedStatement ps = conn.prepareStatement(GET_CART_ITEMS);
            ps.setInt(1, cartId);
            ResultSet rs = ps.executeQuery();

            CatalogService catalogService = new CatalogService();

            while (rs.next()) {
                String itemId = rs.getString("item_id");
                int quantity = rs.getInt("quantity");
                boolean isInStock = rs.getInt("is_in_stock") == 1;

                Item item = catalogService.getItem(itemId);

                CartItem cartItem = new CartItem();
                cartItem.setItem(item);
                cartItem.setQuantity(quantity);
                cartItem.setInStock(isInStock);

                list.add(cartItem);
            }

            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e){
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public void addItem(int cartId, CartItem cartItem) {
        try {
            Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(INSERT_ITEM);

            ps.setInt(1, cartId);
            ps.setString(2, cartItem.getItem().getItemId());
            ps.setInt(3, cartItem.getQuantity());
            ps.setInt(4, cartItem.isInStock() ? 1 : 0);

            ps.executeUpdate();
            ps.close();
            conn.close();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void updateItemQuantity(int cartId, String itemId, int quantity) {
        try {
            Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(UPDATE_QUANTITY);

            ps.setInt(1, quantity);
            ps.setInt(2, cartId);
            ps.setString(3, itemId);

            ps.executeUpdate();
            ps.close();
            conn.close();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void deleteItem(int cartId, String itemId) {
        try {
            Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(DELETE_ITEM);

            ps.setInt(1, cartId);
            ps.setString(2, itemId);

            ps.executeUpdate();
            ps.close();
            conn.close();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void clearCart(int cartId) {
        try {
            Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(CLEAR_CART);

            ps.setInt(1, cartId);
            ps.executeUpdate();

            ps.close();
            conn.close();
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
