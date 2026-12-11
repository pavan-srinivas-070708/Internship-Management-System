const COMPANY_API = 'http://localhost:8080/api';


async function postOpportunity(event) {

    event.preventDefault();

    const user = requireRole('COMPANY');

    if (!user) return;


    const type =
        document.getElementById('opportunityType').value;


    const payload = {

        type: type,

        title:
            document.getElementById('title').value.trim(),

        location:
            document.getElementById('location').value.trim(),

        description:
            document.getElementById('description').value.trim(),

        responsibilities:
            document.getElementById('responsibilities').value.trim(),

        skills:
            document.getElementById('skills').value.trim(),

        minimumCgpa:
            Number(
                document.getElementById('minimumCgpa').value
            ),

        eligibleGraduationYear:
            Number(
                document.getElementById('graduationYear').value
            ),

        deadline:
            document.getElementById('deadline').value
    };


    /*
     * INTERNSHIP
     */
    if (type === 'INTERNSHIP') {

        payload.duration =
            document.getElementById('duration').value.trim();

        payload.stipend =
            Number(
                document.getElementById('stipend').value
            );

    }


    /*
     * FULL-TIME JOB
     */
    if (type === 'FULL_TIME') {

        payload.jobRole =
            document.getElementById('jobRole').value.trim();

        payload.salary =
            Number(
                document.getElementById('salary').value
            );
    }


    try {

        const response = await fetch(
            `${COMPANY_API}/opportunities/company/${user.id}`,
            {
                method: 'POST',

                headers: {
                    'Content-Type': 'application/json'
                },

                body: JSON.stringify(payload)
            }
        );


        const text = await response.text();


        if (!response.ok) {

            throw new Error(
                text || 'Unable to post opportunity'
            );
        }


        alert(
            type === 'INTERNSHIP'
                ? 'Internship posted successfully. Students can now see it.'
                : 'Full-time job posted successfully. Students can now see it.'
        );


        window.location.href =
            'company-opportunities.html';


    } catch (e) {

        alert(e.message);

    }
}



async function loadCompanyOpportunities() {

    const user = requireRole('COMPANY');

    if (!user) return;


    const list =
        document.getElementById(
            'companyOpportunityList'
        );


    try {

        const response = await fetch(
            `${COMPANY_API}/opportunities/company/${user.id}`
        );


        if (!response.ok) {

            throw new Error(
                'Unable to load opportunities'
            );
        }


        const opportunities =
            await response.json();


        if (!opportunities.length) {

            list.innerHTML =
                '<div class="notice">You have not posted any opportunities yet.</div>';

            return;
        }


        list.innerHTML = opportunities.map(o => `

            <div class="card">

                <span class="badge">
                    Published
                </span>

                <h2>
                    ${o.title}
                </h2>

                <p>
                    ${o.location || ''}
                </p>

                <p>
                    <strong>
                        ${o.opportunityType === 'INTERNSHIP'
                            ? 'INTERNSHIP'
                            : 'FULL-TIME'}
                    </strong>
                </p>

                <p class="muted">
                    CGPA ${o.minimumCgpa}
                    •
                    Graduation ${o.eligibleGraduationYear}
                </p>

                <div class="button-row">

                    <a
                        class="btn secondary"
                        href="opportunity-details.html?id=${o.id}">
                        View
                    </a>

                    <a
                        class="btn"
                        href="applicants.html?opportunityId=${o.id}">
                        View Applicants
                    </a>

                </div>

            </div>

        `).join('');


    } catch (e) {

        list.innerHTML =
            '<div class="notice error">Unable to load your opportunities.</div>';

    }
}