<%@ include file="../common/top.jsp"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<div id="BackLink">
    <a href="mainForm">Return to Main Menu</a>
</div>

<div id="Catalog">
    <table>
        <tr>
            <th align="center" colspan="2">Order #${sessionScope.order.orderId}
                <fmt:formatDate value="${sessionScope.order.orderDate}" pattern="yyyy/MM/dd hh:mm:ss" /></th>
        </tr>
        <tr>
            <th colspan="2">Payment Details</th>
        </tr>
        <tr>
            <td>Card Type:</td>
            <td>
                <div class="radio-group">
                    <label class="radio-label">
                        <input type="radio" name="payment" checked>
                        <span class="radio-custom"></span>
                        <span class="radio-text">支付宝</span>
                    </label>

                    <label class="radio-label">
                        <input type="radio" name="payment">
                        <span class="radio-custom"></span>
                        <span class="radio-text">微信支付</span>
                    </label>

                    <label class="radio-label">
                        <input type="radio" name="payment">
                        <span class="radio-custom"></span>
                        <span class="radio-text">信用卡</span>
                    </label>
                </div>
            </td>
        </tr>
        <tr>
            <td>User Number:</td>
            <td><input type="text"></td>
        </tr>
        <tr>
            <th colspan="2">Billing Address</th>
        </tr>
        <tr>
            <td>First name:</td>
            <td><c:out value="${sessionScope.loginAccount.firstName}" /></td>
        </tr>
        <tr>
            <td>Last name:</td>
            <td><c:out value="${sessionScope.loginAccount.lastName}" /></td>
        </tr>
        <tr>
            <td>email:</td>
            <td class="editPart" data-field="email">
        <span class="displayText">
            <c:out value="${sessionScope.loginAccount.email}" />
        </span>
                <input type="email" class="editInput" value="<c:out value='${sessionScope.loginAccount.email}' />" style="display:none;" />
                <span class="editControls" style="display:none;">
            <button class="saveBtn">保存</button>
            <button class="cancelBtn">取消</button>
        </span>
            </td>
        </tr>
        <tr>
            <td>Address 1:</td>
            <td class="editPart" data-field="address1">
        <span class="displayText">
            <c:out value="${sessionScope.loginAccount.address1}" />
        </span>
                <input type="text" class="editInput" value="<c:out value='${sessionScope.loginAccount.address1}' />" style="display:none;" />
                <span class="editControls" style="display:none;">
            <button class="saveBtn">保存</button>
            <button class="cancelBtn">取消</button>
        </span>
            </td>
        </tr>
        <tr>
            <td>Address 2:</td>
            <td class="editPart" data-field="address2">
        <span class="displayText">
            <c:out value="${sessionScope.loginAccount.address2}" />
        </span>
                <input type="text" class="editInput" value="<c:out value='${sessionScope.loginAccount.address2}' />" style="display:none;" />
                <span class="editControls" style="display:none;">
            <button class="saveBtn">保存</button>
            <button class="cancelBtn">取消</button>
        </span>
            </td>
        </tr>
        <tr>
            <td>City:</td>
            <td class="editPart" data-field="city">
        <span class="displayText">
            <c:out value="${sessionScope.loginAccount.city}" />
        </span>
                <input type="text" class="editInput" value="<c:out value='${sessionScope.loginAccount.city}' />" style="display:none;" />
                <span class="editControls" style="display:none;">
            <button class="saveBtn">保存</button>
            <button class="cancelBtn">取消</button>
        </span>
            </td>
        </tr>
        <tr>
            <td>State:</td>
            <td class="editPart" data-field="state">
        <span class="displayText">
            <c:out value="${sessionScope.loginAccount.state}" />
        </span>
                <input type="text" class="editInput" value="<c:out value='${sessionScope.loginAccount.state}' />" style="display:none;" />
                <span class="editControls" style="display:none;">
            <button class="saveBtn">保存</button>
            <button class="cancelBtn">取消</button>
        </span>
            </td>
        </tr>
        <tr>
            <td>Zip:</td>
            <td class="editPart" data-field="zip">
        <span class="displayText">
            <c:out value="${sessionScope.loginAccount.zip}" />
        </span>
                <input type="text" class="editInput" value="<c:out value='${sessionScope.loginAccount.zip}' />" style="display:none;" />
                <span class="editControls" style="display:none;">
            <button class="saveBtn">保存</button>
            <button class="cancelBtn">取消</button>
        </span>
            </td>
        </tr>
        <tr>
            <td>Country:</td>
            <td class="editPart" data-field="country">
        <span class="displayText">
            <c:out value="${sessionScope.loginAccount.country}" />
        </span>
                <input type="text" class="editInput" value="<c:out value='${sessionScope.loginAccount.country}' />" style="display:none;" />
                <span class="editControls" style="display:none;">
            <button class="saveBtn">保存</button>
            <button class="cancelBtn">取消</button>
        </span>
            </td>
        </tr>
        <script src="${pageContext.request.contextPath}/js/newOrderJS.js"></script>
        <tr>
            <td colspan="2">
                <table>
                    <tr>
                        <th><b>Item ID</b></th>
                        <th><b>Description</b></th>
                        <th><b>Quantity</b></th>
                        <th><b>List Price</b></th>
                        <th><b>Total Cost</b></th>
                    </tr>

                    <c:forEach var="ci" items="${cartList}">
                        <tr>
                            <td>
                                <a href="itemForm?itemId=${ci.item.itemId}">
                                        ${ci.item.itemId}
                                </a>
                            </td>

                            <td>
                                    ${ci.item.attribute1} ${ci.item.attribute2}
                                    ${ci.item.attribute3} ${ci.item.attribute4}
                                    ${ci.item.attribute5} ${ci.item.product.name}
                            </td>

                            <td>
                                    ${ci.quantity}
                            </td>

                            <td>
                                <fmt:formatNumber value="${ci.item.listPrice}" pattern="$#,##0.00" />
                            </td>

                            <td>
                                <fmt:formatNumber value="${ci.item.listPrice * ci.quantity}" pattern="$#,##0.00" />
                            </td>

                        </tr>
                    </c:forEach>

                    <tr>
                        <td colspan="7">
                            Sub Total:
                            <fmt:formatNumber value="${subTotal}" pattern="$#,##0.00" />
                        </td>
                        <td>&nbsp;</td>
                    </tr>
                </table>
            </td>
        </tr>

    </table>
    <a href="#" class="Button">Submit order!</a>
</div>

<%@ include file="../common/bottom.jsp"%>
