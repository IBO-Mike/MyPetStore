<%--<%@include file="../common/top.jsp"%>--%>
<%--<%@ page contentType="text/html;charset=UTF-8" language="java" %>--%>
<%--<%@ page pageEncoding="UTF-8" %>--%>

<%--<div id="Welcome">--%>
<%--    <div id="WelcomeContent"><c:if--%>
<%--            test="${sessionScope.accountBean != null }">--%>
<%--        <c:if test="${sessionScope.accountBean.authenticated}">--%>
<%--            Welcome ${sessionScope.accountBean.account.firstName}!--%>
<%--        </c:if>--%>
<%--    </c:if></div>--%>
<%--</div>--%>
<%--<div id="Main">--%>
<%--    <div id="Sidebar">--%>
<%--        <div id="SidebarContent">--%>
<%--            <a href="categoryForm?categoryId=FISH"><img src="images/fish_icon.gif" /></a>--%>
<%--            <br />Saltwater, Freshwater <br />--%>

<%--            <a href="categoryForm?categoryId=DOGS"><img src="images/dogs_icon.gif" /></a>--%>
<%--            <br />Various Breeds <br />--%>

<%--            <a href="categoryForm?categoryId=CATS"><img src="images/cats_icon.gif" /></a>--%>
<%--            <br />Various Breeds, Exotic Varieties <br />--%>

<%--            <a href="categoryForm?categoryId=REPTILES"><img src="images/reptiles_icon.gif" /></a>--%>
<%--            <br />Lizards, Turtles, Snakes <br />--%>

<%--            <a href="categoryForm?categoryId=BIRDS"><img src="images/birds_icon.gif" /></a>--%>
<%--            <br />Exotic Varieties</div>--%>
<%--        <br />--%>
<%--        <div id="logging">--%>
<%--            <a href="viewLog">查看日志</a>--%>
<%--        </div>--%>
<%--    </div>--%>

<%--    <div id="MainImage">--%>
<%--        <div id="MainImageContent">--%>
<%--            <map name="estoremap">--%>
<%--                <area alt="Birds" coords="72,2,280,250"--%>
<%--                      href="categoryForm?categoryId=BIRDS" shape="RECT" />--%>
<%--                <area alt="Fish" coords="2,180,72,250"--%>
<%--                      href="categoryForm?categoryId=FISH" shape="RECT" />--%>
<%--                <area alt="Dogs" coords="60,250,130,320"--%>
<%--                      href="categoryForm?categoryId=DOGS" shape="RECT" />--%>
<%--                <area alt="Reptiles" coords="140,270,210,340"--%>
<%--                      href="categoryForm?categoryId=REPTILES" shape="RECT" />--%>
<%--                <area alt="Cats" coords="225,240,295,310"--%>
<%--                      href="categoryForm?categoryId=CATS" shape="RECT" />--%>
<%--                <area alt="Birds" coords="280,180,350,250"--%>
<%--                      href="categoryForm?categoryId=BIRDS" shape="RECT" />--%>
<%--            </map>--%>
<%--            <img height="355" src="images/splash.gif" align="middle"--%>
<%--                 usemap="#estoremap" width="350" /></div>--%>
<%--    </div>--%>

<%--    <div id="Separator">&nbsp;</div>--%>
<%--</div>--%>

<%--<%@include file="../common/bottom.jsp"%>--%>

<%@include file="../common/top.jsp"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page pageEncoding="UTF-8" %>

<div id="Welcome">
    <div id="WelcomeContent">
        <c:if test="${sessionScope.accountBean != null && sessionScope.accountBean.authenticated}">
            Welcome ${sessionScope.accountBean.account.firstName}!
        </c:if>
    </div>
</div>
<div id="Main">
    <div id="Sidebar">
        <div id="SidebarContent">
            <a href="categoryForm?categoryId=FISH"><img src="images/fish_icon.gif" alt="Fish" /></a>
            <br />Saltwater, Freshwater <br />

            <a href="categoryForm?categoryId=DOGS"><img src="images/dogs_icon.gif" alt="Dogs" /></a>
            <br />Various Breeds <br />

            <a href="categoryForm?categoryId=CATS"><img src="images/cats_icon.gif" alt="Cats" /></a>
            <br />Various Breeds, Exotic Varieties <br />

            <a href="categoryForm?categoryId=REPTILES"><img src="images/reptiles_icon.gif" alt="Reptiles" /></a>
            <br />Lizards, Turtles, Snakes <br />

            <a href="categoryForm?categoryId=BIRDS"><img src="images/birds_icon.gif" alt="Birds" /></a>
            <br />Exotic Varieties
        </div>
        <br />
        <div id="logging">
            <a href="viewLog">查看日志</a>
        </div>
    </div>

    <div id="MainImage">
        <div id="MainImageContent">
            <map name="estoremap">
                <area alt="Birds" coords="72,2,280,250"
                      href="categoryForm?categoryId=BIRDS" shape="RECT" />
                <area alt="Fish" coords="2,180,72,250"
                      href="categoryForm?categoryId=FISH" shape="RECT" />
                <area alt="Dogs" coords="60,250,130,320"
                      href="categoryForm?categoryId=DOGS" shape="RECT" />
                <area alt="Reptiles" coords="140,270,210,340"
                      href="categoryForm?categoryId=REPTILES" shape="RECT" />
                <area alt="Cats" coords="225,240,295,310"
                      href="categoryForm?categoryId=CATS" shape="RECT" />
                <area alt="Birds" coords="280,180,350,250"
                      href="categoryForm?categoryId=BIRDS" shape="RECT" />
            </map>
            <img height="355" src="images/splash.gif" align="middle"
                 usemap="#estoremap" width="350" alt="Pet Store Categories" />
        </div>
    </div>

    <div id="Separator">&nbsp;</div>

    <!-- 悬浮窗 -->
    <div id="hoverwindow" class="hoverwindow"></div>
</div>

<%@include file="../common/bottom.jsp"%>