function loadDashboard() {
    const user = getUser();
    if (!user) return;
    document.querySelectorAll('[data-user-name]').forEach(el => el.textContent = user.name || user.companyName || 'User');
}

document.addEventListener('DOMContentLoaded', loadDashboard);
