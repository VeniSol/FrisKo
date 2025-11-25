const modalOverlay = document.querySelector('.modal-overlay');
const authButton = document.querySelector('.btn-secondary');
const closeModalButton = document.querySelector('.close-modal');

const authForm = document.querySelector('.auth-form');
const registerForm = document.querySelector('.register-form');

const switchToRegister = document.querySelector('.switch-to-register');
const switchToLogin = document.querySelector('.switch-to-login');

let urlParams = new URLSearchParams(window.location.search);

const registerPassword = document.getElementById('register-password');
const registerPasswordRepeat = document.getElementById('register-password-repeat');
const registerFormElement = registerForm.querySelector('form');

function validatePassword() {
    const password = registerPassword.value;
    const passwordRepeat = registerPasswordRepeat.value;

    if (password !== passwordRepeat) {
        registerPasswordRepeat.setCustomValidity('Пароли не совпадают');
        registerPasswordRepeat.style.borderColor = 'red';
        return false;
    } else {
        registerPasswordRepeat.setCustomValidity('');
        registerPasswordRepeat.style.borderColor = '';
        return true;
    }
}

registerPassword.addEventListener('input', function () {
    validatePassword();
});
registerPasswordRepeat.addEventListener('input', validatePassword);

registerFormElement.addEventListener('submit', function (e) {
    if (!validatePassword()) {
        e.preventDefault();

        // Показываем сообщение об ошибке
        const errorElement = document.getElementById('err2');
        if (!validatePassword()) {
            errorElement.textContent = 'Пароли не совпадают';
        }
    }
});
// Открыть модальное окно
authButton.addEventListener('click', () => {
    modalOverlay.style.display = 'flex';
});

// Закрыть модальное окно
closeModalButton.addEventListener('click', () => {
    modalOverlay.style.display = 'none';
});

// Закрыть при клике вне модального окна
modalOverlay.addEventListener('click', (e) => {
    if (e.target === modalOverlay) {
        modalOverlay.style.display = 'none';
    }
});

// Переключиться на форму регистрации
switchToRegister.addEventListener('click', (e) => {
    e.preventDefault();
    authForm.classList.remove('active');
    registerForm.classList.add('active');
});

// Переключиться на форму авторизации
switchToLogin.addEventListener('click', (e) => {
    e.preventDefault();
    registerForm.classList.remove('active');
    authForm.classList.add('active');
});
if (urlParams.has('error')) {
    modalOverlay.style.display = 'flex';
    document.getElementById('err').textContent = 'Неверный логин или пароль';
}
if (urlParams.has('errorSign')) {
    modalOverlay.style.display = 'flex';
    authForm.classList.remove('active');
    registerForm.classList.add('active');
    document.getElementById('err2').textContent = 'Аккаунт с таким логином уже существует';
}
