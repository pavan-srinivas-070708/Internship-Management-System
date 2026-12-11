const APPLICATION_API = 'http://localhost:8080/api';

async function applyForOpportunity() {
    const user = getUser();
    const id = new URLSearchParams(window.location.search).get('id');
    if (!user || user.role !== 'STUDENT') {
        alert('Please login as a student first.');
        window.location.href = 'login.html';
        return;
    }
    if (!id) return;
    try {
        const response = await fetch(`${APPLICATION_API}/applications/apply?studentId=${user.id}&opportunityId=${id}`, { method: 'POST' });
        const text = await response.text();
        if (!response.ok) throw new Error(text || 'Application failed');
        alert('Application submitted successfully.');
        window.location.href = 'my-applications.html';
    } catch (e) {
        alert(e.message);
    }
}

async function loadMyApplications() {
    const user = requireRole('STUDENT');
    if (!user) return;
    const list = document.getElementById('applicationList');
    try {
        const response = await fetch(`${APPLICATION_API}/applications/student/${user.id}`);
        const apps = await response.json();
        if (!apps.length) { list.innerHTML = '<div class="notice">You have not applied for any opportunity.</div>'; return; }
        list.innerHTML = apps.map(a => `<div class="card"><h3>${a.opportunityTitle}</h3><p><strong>${a.companyName}</strong></p><p>Applied on: ${a.applicationDate}</p><span class="badge">${a.status}</span></div>`).join('');
    } catch (e) { list.innerHTML = `<div class="notice error">Unable to load applications.</div>`; }
}
