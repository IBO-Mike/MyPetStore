<%@ include file="../common/top.jsp"%>

<div id="Catalog">
    <form action="signOn" method="post">
        <p>Please enter your username and password.</p>
        <c:if test="${requestScope.signOnMsg != null}">
            <font color="red">${requestScope.signOnMsg}</font>
        </c:if>
        <table>
            <tr>
                <td>Username:</td>
                <td><input type="text" name="username" /></td>
            </tr>
            <tr>
                <td>password:</td>
                <td><input type="password" name="password" /></td>
            </tr>
            <tr>
                <td><img src="newCaptcha" onclick="this.src='newCaptcha?'+Math.random()" style="cursor:pointer;"></td>
                <td><input type="text" name="inputCaptcha"></td>
            </tr>
        </table>
        <input type="submit" name="signon" value="Login">
    </form>
    Need a user name and password?
    <a href="newAccountForm">Register Now!</a>
</div>

<%@ include file="../common/bottom.jsp"%>