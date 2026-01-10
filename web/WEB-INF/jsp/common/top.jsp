<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <title>MyPetStore</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/mypetstore.css?v=<%=System.currentTimeMillis()%>" />
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>

<body>

<div id="Header">

    <div id="Logo">
        <div id="LogoContent">
            <a href="mainForm"><img src="images/logo-topbar.gif" /></a>
        </div>
    </div>

    <div id="Menu">
        <div id="MenuContent">
            <a href="cartForm"><img align="middle" name="img_cart" src="images/cart.gif" /></a>
            <img align="middle" src="images/separator.gif" />
            <c:if test="${sessionScope.loginAccount == null}">
                <a href="signOnForm">Sign In</a>
                <img align="middle" src="images/separator.gif" />
            </c:if>
            <c:if test="${sessionScope.loginAccount != null}">
                <a href="accountInformationForm">${sessionScope.loginAccount.username}</a>
                <img align="middle" src="images/separator.gif" />
                <a href="signOut">Sign Out</a>
                <img align="middle" src="images/separator.gif" />
                <a href="accountInformationForm">My Account</a>
                <img align="middle" src="images/separator.gif" />
            </c:if>
            <a href="help.html">?</a>
        </div>
    </div>

    <div id="Search">
        <div id="SearchContent">
            <div>
                <input id="searchKeyword" type="text" name="keyword" size="14" placeholder="${sessionScope.searchError}">
                <input id="searchKeyword" type="submit" name="searchProducts" value="Search">
            </div>
            <div id="SearchAutoComplete">
                <ul id="SearchAutoCompleteUl">
<%--                    <li class="SearchAutoCompleteLi">Amazon Parrot</li>--%>
                </ul>
            </div>
        </div>
    </div>

    <div id="QuickLinks">
        <a href="categoryForm?categoryId=FISH"><img src="images/sm_fish.gif" /></a>
        <img src="images/separator.gif" />
        <a href="categoryForm?categoryId=DOGS"><img src="images/sm_dogs.gif" /></a>
        <img src="images/separator.gif" />
        <a href="categoryForm?categoryId=REPTILES"><img src="images/sm_reptiles.gif" /></a>
        <img src="images/separator.gif" />
        <a href="categoryForm?categoryId=CATS"><img src="images/sm_cats.gif" /></a>
        <img src="images/separator.gif" />
        <a href="categoryForm?categoryId=BIRDS"><img src="images/sm_birds.gif" /></a>
    </div>

</div>
<div id="Content">