function login() {
    var data = { email: $('#email').val(), password: $('#password').val() };
    $.ajax({
        url: '/auth/login',
        type: 'POST',
        contentType: 'application/json',
        data: JSON.stringify(data),
        success: function(response) {
            localStorage.setItem('token', response.token);
            window.location.href = '/profile.html';
        },
        error: function() { alert('Login failed'); }
    });
}

function getProfile() {
    $.ajax({
        url: '/users/me',
        type: 'GET',
        headers: { 'Authorization': 'Bearer ' + localStorage.getItem('token') },
        success: function(response) {
            $('#name').text(response.name);
        },
        error: function() { alert('Unauthorized'); }
    });
}