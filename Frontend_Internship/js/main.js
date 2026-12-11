function getUser() {
    try { return JSON.parse(localStorage.getItem('loggedInUser') || 'null'); }
    catch (e) { return null; }
}

function logout() {
    localStorage.removeItem('loggedInUser');
    localStorage.removeItem('userId');
    localStorage.removeItem('userRole');
    window.location.href = 'login.html';
}

function requireRole(role) {
    const user = getUser();
    if (!user || localStorage.getItem('userRole') !== role) {
        window.location.href = 'login.html';
        return null;
    }
    return user;
}

function nav() {
    const user = getUser();
    const links = document.getElementById('navLinks');
    if (!links) return;
    if (!user) {
        links.innerHTML = '<a href="../index.html">Home</a><a href="opportunities.html">Opportunities</a><a href="login.html">Login</a><a href="register.html">Register</a>';
    } else if (user.role === 'STUDENT') {
        links.innerHTML = '<a href="student-dashboard.html">Dashboard</a><a href="opportunities.html">Opportunities</a><a href="my-applications.html">My Applications</a><a href="#" onclick="logout()">Logout</a>';
    } else {
        links.innerHTML = '<a href="company-dashboard.html">Dashboard</a><a href="post-opportunity.html">Post Opportunity</a><a href="company-opportunities.html">My Opportunities</a><a href="#" onclick="logout()">Logout</a>';
    }
}

document.addEventListener('DOMContentLoaded', nav);
