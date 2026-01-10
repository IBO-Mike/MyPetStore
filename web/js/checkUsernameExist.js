$(function () {

    var $username = $('#username');
    var $password = $('#password');
    var $repeatPassword = $('#repeatedPassword');
    var $feedback = $('#feedback');
    var $password_feedback = $('#password_feedback');
    var $repeat_feedback = $('#repeat_feedback');

    //用户名校验
    $username.on('blur', function () {
        var username = $.trim($username.val());

        $feedback.text('').removeClass('error success');

        if (username.length === 0) {
            $feedback.text('用户名不能为空').addClass('error');
            return;
        }

        if (username.length <= 5) {
            $feedback.text('用户名长度必须大于 5').addClass('error');
            return;
        }

        $.ajax({
            url: 'usernameIsExist',
            type: 'GET',
            data: { username: username },
            dataType: 'text',
            cache: false,
            success: function (resp) {
                resp = $.trim(resp);

                if (resp === 'Exist') {
                    $feedback.text('用户名已存在').addClass('error');
                } else if (resp === 'Not Exist') {
                    $feedback.text('用户名可用').addClass('success');
                } else {
                    $feedback.text('').removeClass('error success');
                }
            }
        });
    });

    // 密码强度校验

    $password.on('blur', function () {
        var pwd = $.trim($password.val());

        $password_feedback.text('').removeClass('error success');

        if (pwd.length === 0) {
            $password_feedback.text('密码不能为空').addClass('error');
            return;
        }

        if (pwd.length < 8) {
            $password_feedback.text('密码长度不能少于8位').addClass('error');
            return;
        }

        var hasLetter = /[a-zA-Z]/.test(pwd);
        var hasNumber = /[0-9]/.test(pwd);

        if (!hasLetter || !hasNumber) {
            $password_feedback.text('密码必须包含字母和数字').addClass('error');
            return;
        }

        $password_feedback.text('密码格式合格').addClass('success');
    });

    //重复密码
    $repeatPassword.on('blur', function () {
        var pwd = $.trim($password.val());
        var repeatPwd = $.trim($repeatPassword.val());

        $repeat_feedback.text('').removeClass('error success');

        if (repeatPwd.length === 0) {
            $repeat_feedback.text('请再次输入密码').addClass('error');
            return;
        }

        if (pwd !== repeatPwd) {
            $repeat_feedback.text('两次输入的密码不一致').addClass('error');
            return;
        }

        $repeat_feedback.text('两次密码一致').addClass('success');
    });

});