<%@ include file="../common/top.jsp"%>

<div id="Catalog">
    <table>
        <tr>Account Information</tr>
        <tr>
            <td>Username:</td>
            <td style="width: 200px">${sessionScope.loginAccount.username}</td>
        </tr>
        <tr>
            <td>First name:</td>
            <td style="width: 200px">${sessionScope.loginAccount.firstName}</td>
        </tr>
        <tr>
            <td>Last name:</td>
            <td style="width: 200px">${sessionScope.loginAccount.lastName}</td>
        </tr>
        <tr>
            <td>Email:</td>
            <td style="width: 200px">${sessionScope.loginAccount.email}</td>
        </tr>
        <tr>
            <td>Phone:</td>
            <td style="width: 200px">${sessionScope.loginAccount.phone}</td>
        </tr>
        <tr>
            <td>Address 1:</td>
            <td style="width: 200px">${sessionScope.loginAccount.address1}</td>
        </tr>
        <tr>
            <td>Address 2:</td>
            <td style="width: 200px">${sessionScope.loginAccount.address2}</td>
        </tr>
        <tr>
            <td>City:</td>
            <td style="width: 200px">${sessionScope.loginAccount.city}</td>
        </tr>
        <tr>
            <td>State:</td>
            <td style="width: 200px">${sessionScope.loginAccount.state}</td>
        </tr>
        <tr>
            <td>Zip:</td>
            <td style="width: 200px">${sessionScope.loginAccount.zip}</td>
        </tr>
        <tr>
            <td>Country:</td>
            <td style="width: 200px">${sessionScope.loginAccount.country}</td>
        </tr>
        <tr>
            <td>Favourite Category:</td>
            <td style="width: 200px">${sessionScope.loginAccount.favouriteCategoryId}</td>
        </tr>
    </table>
    <a href="editAccountForm" class="Button">Edit account information</a>
</div>

<%@ include file="../common/bottom.jsp"%>