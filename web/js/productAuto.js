$(function() {
    $('#searchKeyword').on('keyup', function() {
        var keyword = $(this).val();
        if (keyword!==''&&keyword!==null) {
            $.ajax({
                url: 'http://localhost:8080/mypetstore/productAuto?keyword=' + keyword,
                type: "GET",
                success: function(data){
                    console.log(data);
                    var productListHTML='';
                    for(var i=0;i<data.length;i++){
                        productListHTML+='<li class=\"SearchAutoCompleteLi\" data-productId="';
                        productListHTML+=data[i].productId;
                        productListHTML+='">';
                        productListHTML+=data[i].categoryId;
                        productListHTML+=': ';
                        productListHTML+=data[i].name;
                        productListHTML+='</li>';
                    }
                    $('#SearchAutoCompleteUl').html(productListHTML);
                    $('#SearchAutoComplete').show();
                },
                error: function(errorMsg){
                    console.log(errorMsg);
                }
            })
        }
        else {
            $('#SearchAutoComplete').hide();
        }
    })

    $(document).on('click', '.SearchAutoCompleteLi', function () {
        var productId = $(this).data('productid');
        $('#SearchAutoComplete').hide();
        $('#searchKeyword').val('');
        window.location.href='http://localhost:8080/mypetstore/productForm?productId='+productId;
    })

    $(document).on('click', function(e) {
        if(!document.getElementById('searchKeyword').contains(e.target)){
            $('#SearchAutoComplete').hide();
        }
    })
});