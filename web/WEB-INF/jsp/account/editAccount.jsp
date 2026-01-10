<%@ page import="java.util.Enumeration" %>
<%@ include file="../common/top.jsp"%>

<div id="Catalog">
    <form action="${pageContext.request.contextPath}/editAccount" method="post">
        <h3>User Information</h3>

        <h3>Account Information</h3>
        <table>
            <tr>
                <td>First name:</td>
                <td><input size="40" name="account.firstName" placeholder="optional" value="${sessionScope.loginAccount.firstName}" /></td>
            </tr>
            <tr>
                <td>Last name:</td>
                <td><input size="40" name="account.lastName" placeholder="optional" value="${sessionScope.loginAccount.lastName}" /></td>
            </tr>
            <tr>
                <td>Email:</td>
                <td><input size="40" name="account.email" placeholder="optional" value="${sessionScope.loginAccount.email}" /></td>
            </tr>
            <tr>
                <td>Phone:</td>
                <td><input size="40" name="account.phone" placeholder="optional" value="${sessionScope.loginAccount.phone}" /></td>
            </tr>
            <tr>
                <td>Address 1:</td>
                <td><input size="40" name="account.address1" placeholder="optional" value="${sessionScope.loginAccount.address1}" /></td>
            </tr>
            <tr>
                <td>Address 2:</td>
                <td><input size="40" name="account.address2" placeholder="optional" value="${sessionScope.loginAccount.address2}" /></td>
            </tr>
            <tr>
                <td>City:</td>
                <td><input size="40" name="account.city" placeholder="optional" value="${sessionScope.loginAccount.city}" /></td>
            </tr>
            <tr>
                <td>State:</td>
                <td><input size="40" name="account.state" placeholder="optional" value="${sessionScope.loginAccount.state}" /></td>
            </tr>
            <tr>
                <td>Zip:</td>
                <td><input size="40" name="account.zip" placeholder="optional" value="${sessionScope.loginAccount.zip}" /></td>
            </tr>
            <tr>
                <td>Country:</td>
                <td><input size="40" name="account.country" placeholder="optional" value="${sessionScope.loginAccount.country}" /></td>
            </tr>
        </table>

        <h3>Profile Information</h3>
        <table>
            <tr>
                <td>Language Preference:</td>
                <td><select name="account.languagePreference">
                    <c:forEach var="lang" items="${sessionScope.languages}">
                        <option value="${lang}">${lang}</option>
                    </c:forEach>
                </select></td>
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

        <input type="submit" name="editAccount" value="Save Account Information" />
    </form>
</div>

<%@ include file="../common/bottom.jsp"%>
