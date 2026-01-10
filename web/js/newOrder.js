$(document).ready(function() {
    // 点击.editPart进入编辑模式
    $('.editPart').on('click', function(e) {

        if ($(this).hasClass('editing')) {
            return;
        }
        $('.editPart.editing').each(function() {
            exitEditMode($(this), true);
        });
        enterEditMode($(this));
    });

    // 保存按钮点击事件
    $(document).on('click', '.saveBtn', function(e) {
        e.stopPropagation(); // 阻止事件冒泡
        var $editPart = $(this).closest('.editPart');
        saveEdit($editPart);
    });

    // 取消按钮点击事件
    $(document).on('click', '.cancelBtn', function(e) {
        e.stopPropagation(); // 阻止事件冒泡
        var $editPart = $(this).closest('.editPart');
        exitEditMode($editPart, true); // 取消编辑，恢复原始值
    });

    // 点击编辑框外部保存
    $(document).on('click', function(e) {
        if (!$(e.target).closest('.editPart').length && $('.editPart.editing').length) {
            var $editing = $('.editPart.editing');
            saveEdit($editing);
        }
    });

    // 进入编辑模式函数
    function enterEditMode($element) {
        $element.addClass('editing');
        $element.find('.displayText').hide();
        $element.find('.editInput').show().focus().select();
        $element.find('.editControls').show();
    }

    // 退出编辑模式函数
    function exitEditMode($element, isCancel) {
        if (isCancel) {
            // 恢复原始值
            var originalValue = $element.find('.displayText').text();
            $element.find('.editInput').val(originalValue);
        }

        $element.removeClass('editing');
        $element.find('.displayText').show();
        $element.find('.editInput').hide();
        $element.find('.editControls').hide();
    }

    // 保存编辑函数
    function saveEdit($element) {
        var newValue = $element.find('.editInput').val().trim();
        var fieldName = $element.data('field');
        var originalValue = $element.find('.displayText').text().trim();

        // 如果值没有变化，直接退出编辑模式
        if (newValue === originalValue) {
            exitEditMode($element, false);
            return;
        }

        $element.find('.displayText').text(newValue);
        exitEditMode($element, false);
        showMessage('保存成功', 'success');
    }

});