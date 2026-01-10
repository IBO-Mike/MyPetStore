<%@ include file="../common/top.jsp"%>

<div id="BackLink">
    <a href="mainForm">Return to Main Menu</a>
</div>

<div id="Catalog">

    <div id="Cart">

        <h2>Shopping Cart</h2>

        <form action="updateCart" method="post">
            <table>
                <tr>
                    <th><b>Item ID</b></th>
                    <th><b>Product ID</b></th>
                    <th><b>Description</b></th>
                    <th><b>In Stock?</b></th>
                    <th><b>Quantity</b></th>
                    <th><b>List Price</b></th>
                    <th><b>Total Cost</b></th>
                    <th>&nbsp;</th>
                </tr>

                <c:if test="${empty cartList}">
                    <tr>
                        <td colspan="8"><b>Your cart is empty.</b></td>
                    </tr>
                </c:if>

                <c:forEach var="ci" items="${cartList}">
                    <tr>
                        <td>
                            <a href="itemForm?itemId=${ci.item.itemId}">
                                    ${ci.item.itemId}
                            </a>
                        </td>

                        <td>${ci.item.product.productId}</td>

                        <td>
                                ${ci.item.attribute1} ${ci.item.attribute2}
                                ${ci.item.attribute3} ${ci.item.attribute4}
                                ${ci.item.attribute5} ${ci.item.product.name}
                        </td>

                        <td>${ci.inStock}</td>

                        <td>
                            <input type="text"
                                   class="cart-quantity"
                                   data-item-id="${ci.item.itemId}"
                                   name="${ci.item.itemId}"
                                   value="${ci.quantity}"
                                   size="3">
                        </td>

                        <td>
                            <fmt:formatNumber value="${ci.item.listPrice}" pattern="$#,##0.00" />
                        </td>

                        <td>
                            <fmt:formatNumber value="${ci.item.listPrice * ci.quantity}" pattern="$#,##0.00" />
                        </td>

                        <td>
                            <a href="removeCartItem?workingItemId=${ci.item.itemId}"
                               class="Button remove-cart-item"
                               data-item-id="${ci.item.itemId}">
                                Remove
                            </a>
                        </td>

                    </tr>
                </c:forEach>

                <tr>
                    <td colspan="7">
                        Sub Total:
                        <fmt:formatNumber value="${subTotal}" pattern="$#,##0.00" />
<%--                        <input type="button" value="Update Cart" disabled>--%>
                    </td>
                    <td>&nbsp;</td>
                </tr>
            </table>
        </form>

        <c:if test="${not empty cartList}">
            <a href="newOrderForm" class="Button">Proceed to Checkout</a>
        </c:if>

    </div>

    <div id="MyList">
        <c:if test="${sessionScope.loginAccount != null}">
            <%@ include file="includeMyList.jsp"%>
        </c:if>
    </div>

    <div id="Separator">&nbsp;</div>
</div>

<%@ include file="../common/bottom.jsp"%>
