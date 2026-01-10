<%@ include file="../common/top.jsp"%>

<div id="Catalog">
    <c:if test="${requestScope.newAccountMsg != null}">
        <font color="red">${requestScope.newAccountMsg}</font>
    </c:if>
    <form action="${pageContext.request.contextPath}/newAccount" method="post">
        <h3>User Information</h3>
        <table>
            <tr>
                <td>Username:</td>
                <td><input type="text" name="username" id="username" /></td>
            </tr>
            <tr>
                <td><div id="feedback"></div></td>
            </tr>
            <tr>
                <td>password:</td>
                <td><input type="password" name="password" id="password"/></td>
            </tr>
            <tr>
                <td><div id="password_feedback"></div></td>
            </tr>
            <tr>
                <td>Repeat password:</td>
                <td><input type="password" name="repeatedPassword" id="repeatedPassword"/></td>
            </tr>
            <tr>
                <td><div id="repeat_feedback"></div></td>
            </tr>
            <tr>
                <td><img src="newCaptcha" onclick="this.src='newCaptcha?'+Math.random()" style="cursor:pointer;"></td>
                <td><input type="text" name="inputCaptcha"></td>
            </tr>
            <tr>
                <td>Favourite Category:</td>
                <td><select name="account.favouriteCategoryId">
                    <c:forEach var="lang" items="${sessionScope.categories}">
                        <option value="${lang}">${lang}</option>
                    </c:forEach>
                </select></td>
            </tr>
        </table>
        <input type="submit" name="newAccount" value="Register" />
    </form>
</div>

<%@ include file="../common/bottom.jsp"%>
