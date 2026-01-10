$(function () {

    //Update
    $(document).on('blur', '.cart-quantity', function () {
        const quantity = $(this).val();
        const itemId = $(this).data('item-id');

        if (quantity === '' || isNaN(quantity)) return;

        const data = {};
        data[itemId] = quantity;

        $.ajax({
            type: 'POST',
            url: 'updateCart',
            data: data,
            success: function () {
                refreshCart();
            },
            error: function (errorMsg) {
                console.log(errorMsg);
                alert('更新失败');
            }
        });
    });

    //Remove
    $(document).on('click', '.remove-cart-item', function (e) {
        e.preventDefault();

        const itemId = $(this).data('item-id');

        $.ajax({
            type: 'GET',
            url: 'removeCartItem',
            data: { workingItemId: itemId },
            success: function () {
                refreshCart();
            },
            error: function (errorMsg) {
                console.log(errorMsg);
                alert('移除物品失败');
            }
        });
    });

    function refreshCart() {
        $('#Cart').load('cartForm #Cart > *');
    }
});