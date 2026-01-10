$(function () {
    var $hoverwindow = $("#hoverwindow");

    function showCategoryInfo(categoryId, event) {
        var mouseX = event.pageX;
        var mouseY = event.pageY;
        $.ajax({
            url: "CategoryAjaxServlet",
            method: "GET",
            dataType: "json",
            cache: false,
            data: {
                categoryId: categoryId
            },
            success: function (data) {
                if (!data || !data.products) {
                    $hoverwindow.html("<h3>加载失败</h3><p>数据格式错误</p>");
                    return;
                }

                var html = "<h3>" + (data.categoryname || "") + "</h3>";
                html += "<h4>Product list:</h4><ul>";
                if (data.products.length > 0) {
                    $.each(data.products, function (i, product) {
                        html += "<li>" + (product.productname || "未知商品") + "</li>";
                    });
                } else {
                    html += "<li>暂无商品</li>";
                }
                html += "</ul>";

                $hoverwindow.html(html);
            },
            error: function (xhr) {
                $hoverwindow.html("<h3>请求失败</h3><p>错误码：" + xhr.status + "</p>");
            },
            complete: function () {
                $hoverwindow.css({
                    left: mouseX + 10,
                    top: mouseY + 10,
                    display: "block"
                });
            }
        });
    }

    function hideCategoryInfo() {
        $hoverwindow.hide().empty();
    }

    $("area").each(function () {
        var href = $(this).attr("href");
        if (href && href.indexOf("categoryId=") !== -1) {
            var categoryId = href.split("categoryId=")[1];
            $(this).on("mouseenter", function (e) {
                e.preventDefault();
                showCategoryInfo(categoryId, e);
            }).on("mouseleave", function () {
                hideCategoryInfo();
            });
        }
    });

    $(document).on("click", function () {
        hideCategoryInfo();
    });

    $hoverwindow.on("click", function (e) {
        e.stopPropagation();
    });
});