const API_URL = 'http://localhost:8080/api';

async function loadOpportunities() {
    const list = document.getElementById('opportunityList');
    if (!list) return;
    try {
        const response = await fetch(`${API_URL}/opportunities`);
        if (!response.ok) throw new Error('Unable to load opportunities');
        const opportunities = await response.json();
        renderOpportunities(opportunities);
    } catch (e) {
        list.innerHTML = `<div class="notice error">${e.message}</div>`;
    }
}

function renderOpportunities(opportunities) {
    const list = document.getElementById('opportunityList');
    const search = (document.getElementById('search')?.value || '').toLowerCase();
    const filtered = opportunities.filter(o =>
        `${o.title} ${o.companyName} ${o.location} ${o.skills}`.toLowerCase().includes(search)
    );
    if (!filtered.length) {
        list.innerHTML = '<div class="notice">No opportunities found.</div>';
        return;
    }
    list.innerHTML = filtered.map(o => `
        <div class="card">
            <span class="badge">Internship</span>
            <h2>${o.title}</h2>
            <p><strong>${o.companyName}</strong> • ${o.location || 'Not specified'}</p>
            <p class="muted">Minimum CGPA: ${o.minimumCgpa} | Graduation: ${o.eligibleGraduationYear}</p>
            <p>${o.description || ''}</p>
            <a class="btn" href="opportunity-details.html?id=${o.id}">View Details</a>
        </div>`).join('');
}

document.addEventListener('DOMContentLoaded', () => {
    loadOpportunities();
    document.getElementById('search')?.addEventListener('input', loadOpportunities);
});
