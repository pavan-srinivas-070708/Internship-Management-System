const API_URL = 'http://localhost:8080/api';

function showMessage(id, message, error = false) {
    const el = document.getElementById(id);
    if (!el) return;
    el.textContent = message;
    el.className = 'notice ' + (error ? 'error' : 'success');
    el.hidden = false;
}

async function login(event) {
    event.preventDefault();
    const email = document.getElementById('email').value.trim();
    const password = document.getElementById('password').value;
    const role = document.getElementById('role').value;

    try {
        const response = await fetch(`${API_URL}/auth/login`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ email, password, role })
        });
        const text = await response.text();
        if (!response.ok) throw new Error(text || 'Login failed');
        const user = JSON.parse(text);
        localStorage.setItem('loggedInUser', JSON.stringify(user));
        localStorage.setItem('userId', user.id);
        localStorage.setItem('userRole', user.role);
        showMessage('message', 'Login successful. Redirecting...');
        setTimeout(() => {
            window.location.href = user.role === 'STUDENT' ? 'student-dashboard.html' : 'company-dashboard.html';
        }, 400);
    } catch (e) {
        showMessage('message', e.message || 'Unable to connect to backend.', true);
    }
}

async function register(event) {
    event.preventDefault();
    const role = document.getElementById('registerRole').value;
    const common = {
        name: document.getElementById('name').value.trim(),
        email: document.getElementById('email').value.trim(),
        phone: document.getElementById('phone').value.trim(),
        password: document.getElementById('password').value
    };

    let payload;
    let endpoint;
    if (role === 'STUDENT') {
        payload = {
            ...common,
            rollNumber: document.getElementById('rollNumber').value.trim(),
            department: document.getElementById('department').value.trim(),
            cgpa: Number(document.getElementById('cgpa').value),
            graduationYear: Number(document.getElementById('graduationYear').value),
            skills: document.getElementById('skills').value.trim(),
            bio: document.getElementById('bio').value.trim()
        };
        endpoint = '/auth/register/student';
    } else {
        payload = {
            ...common,
            companyName: document.getElementById('companyName').value.trim(),
            website: document.getElementById('website').value.trim(),
            description: document.getElementById('description').value.trim()
        };
        endpoint = '/auth/register/company';
    }

    try {
        const response = await fetch(`${API_URL}${endpoint}`, {
            method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(payload)
        });
        const text = await response.text();
        if (!response.ok) throw new Error(text || 'Registration failed');
        showMessage('message', 'Registration successful. You can now login.');
        document.getElementById('registerForm').reset();
    } catch (e) {
        showMessage('message', e.message || 'Unable to connect to backend.', true);
    }
}

function toggleRegisterFields() {
    const role = document.getElementById('registerRole').value;
    document.getElementById('studentFields').hidden = role !== 'STUDENT';
    document.getElementById('companyFields').hidden = role !== 'COMPANY';
}
