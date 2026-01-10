    </div>

    <div id="Footer">

        <div id="PoweredBy">&nbsp<a href="http://www.csu.edu.cn " style="color: black">www.csu.edu.cn</a></div>

        <div id="Banner">
            <c:if test="${sessionScope.loginAccount != null }">
                    ${sessionScope.loginAccount.bannerName}
            </c:if>
        </div>

    </div>
    <script src="js/productAuto.js"></script>
    <script src="js/cartAuto.js"></script>
    <script src="js/hover-effect.js"></script>
    <script src="js/newOrder.js"></script>
    <script src="js/checkUsernameExist.js"></script>
    </body>
</html>