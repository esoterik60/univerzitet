const API_URL = 'http://localhost:8080/api';

let studenti = [];
let predmeti = [];
let smerovi = [];
let departmani = [];

/* ------------------------------------------------------------------ boot */

document.addEventListener('DOMContentLoaded', function () {
    setupNavigation();
    loadAllData();
});

function setupNavigation() {
    document.querySelectorAll('.nav-btn').forEach(function (btn) {
        btn.addEventListener('click', function () {
            switchTab(this.getAttribute('data-tab'));
        });
    });
}

function switchTab(tabName) {
    document.querySelectorAll('.nav-btn').forEach(function (btn) {
        btn.classList.toggle('active', btn.getAttribute('data-tab') === tabName);
    });
    document.querySelectorAll('.tab-content').forEach(function (tab) {
        tab.classList.toggle('active', tab.id === tabName);
    });

    if (tabName === 'statistika') {
        loadStatistics();
    }
}

/* ------------------------------------------------------------- data load */

async function loadAllData() {
    await Promise.all([
        loadStudenti(),
        loadPredmeti(),
        loadSmerovi(),
        loadDepartmani()
    ]);

    populateDropdowns();
}

async function fetchJson(path, options) {
    const response = await fetch(`${API_URL}${path}`, options);
    if (!response.ok) {
        throw new Error(`Request failed with status ${response.status}`);
    }

    // DELETE endpoints answer with 200 and an empty body, so parse only when needed.
    const body = await response.text();
    return body ? JSON.parse(body) : null;
}

function setOffline(isOffline) {
    const banner = document.getElementById('offlineBanner');
    if (banner) {
        banner.hidden = !isOffline;
    }
}

async function loadStudenti() {
    try {
        studenti = await fetchJson('/studenti');
        setOffline(false);
        displayStudenti(studenti);
    } catch (error) {
        console.error('Failed to load students:', error);
        setOffline(true);
        displayStudenti([]);
    }
}

async function loadPredmeti() {
    try {
        predmeti = await fetchJson('/predmeti');
        displayPredmeti(predmeti);
    } catch (error) {
        console.error('Failed to load courses:', error);
        displayPredmeti([]);
    }
}

async function loadSmerovi() {
    try {
        smerovi = await fetchJson('/smerovi');
        displaySmerovi(smerovi);
    } catch (error) {
        console.error('Failed to load study programmes:', error);
        displaySmerovi([]);
    }
}

async function loadDepartmani() {
    try {
        departmani = await fetchJson('/departmani');
    } catch (error) {
        console.error('Failed to load departments:', error);
    }
}

/* --------------------------------------------------------------- render */

function displayStudenti(list) {
    const tbody = document.getElementById('studentiTableBody');
    tbody.innerHTML = '';

    if (list.length === 0) {
        tbody.innerHTML = '<tr class="empty-row"><td colspan="7">No student records match this view.</td></tr>';
        updateCount('studentiCount', 0);
        return;
    }

    list.forEach(function (student) {
        const prosek = calculateProsek(student.ocene);
        const smerNaziv = student.smer ? student.smer.naziv : 'Unassigned';
        const gpaClass = prosek >= 9 ? 'gpa gpa-high' : (prosek < 8 ? 'gpa gpa-low' : 'gpa');
        const grades = (student.ocene || [])
            .map(function (ocena) { return `<span class="grade-chip">${ocena}</span>`; })
            .join('');

        tbody.innerHTML += `
            <tr>
                <td class="muted">${student.id}</td>
                <td><span class="student-name">${escapeHtml(student.ime)}</span></td>
                <td>${student.smer
                    ? `<span class="programme-tag">${escapeHtml(smerNaziv)}</span>`
                    : '<span class="muted">Unassigned</span>'}</td>
                <td>${student.brojGodina}</td>
                <td><div class="grade-list">${grades}</div></td>
                <td><span class="${gpaClass}">${prosek.toFixed(2)}</span></td>
                <td>
                    <div class="action-buttons">
                        <button class="btn btn-edit" onclick="editStudent(${student.id})">Edit</button>
                        <button class="btn btn-delete" onclick="deleteStudent(${student.id})">Delete</button>
                    </div>
                </td>
            </tr>
        `;
    });

    updateCount('studentiCount', list.length);
}

function displayPredmeti(list) {
    const tbody = document.getElementById('predmetiTableBody');
    tbody.innerHTML = '';

    if (list.length === 0) {
        tbody.innerHTML = '<tr class="empty-row"><td colspan="6">No courses match this view.</td></tr>';
        updateCount('predmetiCount', 0);
        return;
    }

    list.forEach(function (predmet) {
        const obavezan = predmet.brojPoena > 7;
        const badge = obavezan
            ? '<span class="badge badge-success">Mandatory</span>'
            : '<span class="badge badge-warning">Elective</span>';

        tbody.innerHTML += `
            <tr>
                <td class="muted">${predmet.id}</td>
                <td><span class="student-name">${escapeHtml(predmet.naziv)}</span></td>
                <td>${predmet.brojPoena} ECTS</td>
                <td>Year ${predmet.godina}</td>
                <td>${badge}</td>
                <td>
                    <div class="action-buttons">
                        <button class="btn btn-edit" onclick="editPredmet(${predmet.id})">Edit</button>
                        <button class="btn btn-delete" onclick="deletePredmet(${predmet.id})">Delete</button>
                    </div>
                </td>
            </tr>
        `;
    });

    updateCount('predmetiCount', list.length);
}

function displaySmerovi(list) {
    const grid = document.getElementById('smeroviGrid');
    grid.innerHTML = '';

    if (list.length === 0) {
        grid.innerHTML = '<p class="is-empty">No study programmes have been created yet.</p>';
        return;
    }

    list.forEach(function (smer) {
        const departmanNaziv = smer.departman ? smer.departman.naziv : 'No department';
        const brojStudenata = studenti.filter(function (s) { return s.smer && s.smer.id === smer.id; }).length;
        const brojPredmeta = predmeti.filter(function (p) { return p.smer && p.smer.id === smer.id; }).length;

        grid.innerHTML += `
            <article class="card">
                <h3>${escapeHtml(smer.naziv)}</h3>
                <p class="card-department">${escapeHtml(departmanNaziv)}</p>
                <div class="card-metrics">
                    <div>
                        <span class="metric-value">${brojStudenata}</span>
                        <span class="metric-label">Students</span>
                    </div>
                    <div>
                        <span class="metric-value">${brojPredmeta}</span>
                        <span class="metric-label">Courses</span>
                    </div>
                </div>
                <div class="action-buttons">
                    <button class="btn btn-delete" onclick="deleteSmer(${smer.id})">Delete programme</button>
                </div>
            </article>
        `;
    });
}

function updateCount(elementId, count) {
    const element = document.getElementById(elementId);
    if (element) {
        element.textContent = `${count} ${count === 1 ? 'record' : 'records'}`;
    }
}

/* ------------------------------------------------------------ dropdowns */

function populateDropdowns() {
    const studentSmerSelect = document.getElementById('studentSmer');
    const predmetSmerSelect = document.getElementById('predmetSmer');
    const filterSmerSelect = document.getElementById('filterSmer');

    [studentSmerSelect, predmetSmerSelect].forEach(function (select) {
        const currentValue = select.value;
        select.innerHTML = '<option value="">Select a programme</option>';
        smerovi.forEach(function (smer) {
            select.innerHTML += `<option value="${smer.id}">${escapeHtml(smer.naziv)}</option>`;
        });
        select.value = currentValue;
    });

    const currentFilter = filterSmerSelect.value;
    filterSmerSelect.innerHTML = '<option value="">All programmes</option>';
    smerovi.forEach(function (smer) {
        filterSmerSelect.innerHTML += `<option value="${smer.id}">${escapeHtml(smer.naziv)}</option>`;
    });
    filterSmerSelect.value = currentFilter;

    const smerDepartmanSelect = document.getElementById('smerDepartman');
    const currentDepartman = smerDepartmanSelect.value;
    smerDepartmanSelect.innerHTML = '<option value="">Select a department</option>';
    departmani.forEach(function (dep) {
        smerDepartmanSelect.innerHTML += `<option value="${dep.id}">${escapeHtml(dep.naziv)}</option>`;
    });
    smerDepartmanSelect.value = currentDepartman;
}

/* -------------------------------------------------------- search & filter */

function searchStudenti() {
    const term = document.getElementById('searchStudent').value.trim().toLowerCase();
    const filtered = studenti.filter(function (s) {
        return s.ime.toLowerCase().includes(term);
    });
    displayStudenti(filtered);
}

function filterStudentiBySmjer() {
    const smerId = document.getElementById('filterSmer').value;
    if (smerId === '') {
        displayStudenti(studenti);
        return;
    }
    displayStudenti(studenti.filter(function (s) {
        return s.smer && String(s.smer.id) === smerId;
    }));
}

function searchPredmeti() {
    const term = document.getElementById('searchPredmet').value.trim().toLowerCase();
    const filtered = predmeti.filter(function (p) {
        return p.naziv.toLowerCase().includes(term);
    });
    displayPredmeti(filtered);
}

function filterPredmeti() {
    const filterValue = document.getElementById('filterPredmet').value;
    let filtered = predmeti;

    if (filterValue === 'obavezni') {
        filtered = predmeti.filter(function (p) { return p.brojPoena > 7; });
    } else if (filterValue === 'godina1') {
        filtered = predmeti.filter(function (p) { return p.godina === 1; });
    } else if (filterValue === 'godina2') {
        filtered = predmeti.filter(function (p) { return p.godina === 2; });
    }

    displayPredmeti(filtered);
}

/* ------------------------------------------------------------- students */

function showAddStudentModal() {
    document.getElementById('studentModalTitle').textContent = 'New student';
    document.getElementById('studentForm').reset();
    document.getElementById('studentId').value = '';
    openModal('studentModal');
}

function closeStudentModal() {
    closeModal('studentModal');
}

function editStudent(id) {
    const student = studenti.find(function (s) { return s.id === id; });
    if (!student) return;

    document.getElementById('studentModalTitle').textContent = 'Edit student';
    document.getElementById('studentId').value = student.id;
    document.getElementById('studentIme').value = student.ime;
    document.getElementById('studentBrojGodina').value = student.brojGodina;
    document.getElementById('studentSmer').value = student.smer ? student.smer.id : '';
    document.getElementById('studentOcene').value = (student.ocene || []).join(', ');
    openModal('studentModal');
}

async function saveStudent(event) {
    event.preventDefault();

    const id = document.getElementById('studentId').value;
    const ime = document.getElementById('studentIme').value.trim();
    const brojGodina = parseInt(document.getElementById('studentBrojGodina').value, 10);
    const smerId = document.getElementById('studentSmer').value;
    const ocene = document.getElementById('studentOcene').value
        .split(',')
        .map(function (o) { return parseFloat(o.trim()); })
        .filter(function (o) { return !isNaN(o); });

    if (ocene.length === 0) {
        showToast('Enter at least one grade.', true);
        return;
    }

    const studentData = {
        ime: ime,
        brojGodina: brojGodina,
        ocene: ocene,
        smer: smerId ? { id: parseInt(smerId, 10) } : null
    };

    try {
        await fetchJson(id ? `/studenti/${id}` : '/studenti', {
            method: id ? 'PUT' : 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(studentData)
        });

        closeStudentModal();
        await loadStudenti();
        await loadSmerovi();
        showToast(id ? 'Student record updated.' : 'Student enrolled.');
    } catch (error) {
        console.error('Failed to save student:', error);
        showToast('The student record could not be saved.', true);
    }
}

async function deleteStudent(id) {
    if (!confirm('Delete this student record? This cannot be undone.')) {
        return;
    }

    try {
        await fetchJson(`/studenti/${id}`, { method: 'DELETE' });
        await loadStudenti();
        await loadSmerovi();
        showToast('Student record deleted.');
    } catch (error) {
        console.error('Failed to delete student:', error);
        showToast('The student record could not be deleted.', true);
    }
}

/* -------------------------------------------------------------- courses */

function showAddPredmetModal() {
    document.getElementById('predmetModalTitle').textContent = 'New course';
    document.getElementById('predmetForm').reset();
    document.getElementById('predmetId').value = '';
    openModal('predmetModal');
}

function closePredmetModal() {
    closeModal('predmetModal');
}

function editPredmet(id) {
    const predmet = predmeti.find(function (p) { return p.id === id; });
    if (!predmet) return;

    document.getElementById('predmetModalTitle').textContent = 'Edit course';
    document.getElementById('predmetId').value = predmet.id;
    document.getElementById('predmetNaziv').value = predmet.naziv;
    document.getElementById('predmetPoena').value = predmet.brojPoena;
    document.getElementById('predmetGodina').value = predmet.godina;
    document.getElementById('predmetSmer').value = predmet.smer ? predmet.smer.id : '';
    openModal('predmetModal');
}

async function savePredmet(event) {
    event.preventDefault();

    const id = document.getElementById('predmetId').value;
    const smerId = document.getElementById('predmetSmer').value;

    const predmetData = {
        naziv: document.getElementById('predmetNaziv').value.trim(),
        brojPoena: parseInt(document.getElementById('predmetPoena').value, 10),
        godina: parseInt(document.getElementById('predmetGodina').value, 10),
        smer: smerId ? { id: parseInt(smerId, 10) } : null
    };

    try {
        await fetchJson(id ? `/predmeti/${id}` : '/predmeti', {
            method: id ? 'PUT' : 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(predmetData)
        });

        closePredmetModal();
        await loadPredmeti();
        await loadSmerovi();
        showToast(id ? 'Course updated.' : 'Course added to the catalogue.');
    } catch (error) {
        console.error('Failed to save course:', error);
        showToast('The course could not be saved.', true);
    }
}

async function deletePredmet(id) {
    if (!confirm('Remove this course from the catalogue?')) {
        return;
    }

    try {
        await fetchJson(`/predmeti/${id}`, { method: 'DELETE' });
        await loadPredmeti();
        await loadSmerovi();
        showToast('Course removed.');
    } catch (error) {
        console.error('Failed to delete course:', error);
        showToast('The course could not be deleted.', true);
    }
}

/* ------------------------------------------------------------ programmes */

function showAddSmerModal() {
    document.getElementById('smerForm').reset();
    openModal('smerModal');
}

function closeSmerModal() {
    closeModal('smerModal');
}

async function saveSmer(event) {
    event.preventDefault();

    const departmanId = document.getElementById('smerDepartman').value;
    const smerData = {
        naziv: document.getElementById('smerNaziv').value.trim(),
        departman: departmanId ? { id: parseInt(departmanId, 10) } : null
    };

    try {
        await fetchJson('/smerovi', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(smerData)
        });

        closeSmerModal();
        await loadSmerovi();
        populateDropdowns();
        showToast('Study programme created.');
    } catch (error) {
        console.error('Failed to save study programme:', error);
        showToast('The study programme could not be saved.', true);
    }
}

async function deleteSmer(id) {
    const brojStudenata = studenti.filter(function (s) { return s.smer && s.smer.id === id; }).length;
    const brojPredmeta = predmeti.filter(function (p) { return p.smer && p.smer.id === id; }).length;

    if (brojStudenata > 0 || brojPredmeta > 0) {
        showToast(`This programme still has ${brojStudenata} student(s) and ${brojPredmeta} course(s). Reassign them first.`, true);
        return;
    }

    if (!confirm('Delete this study programme?')) {
        return;
    }

    try {
        await fetchJson(`/smerovi/${id}`, { method: 'DELETE' });
        await loadSmerovi();
        populateDropdowns();
        showToast('Study programme deleted.');
    } catch (error) {
        console.error('Failed to delete study programme:', error);
        showToast('The study programme could not be deleted.', true);
    }
}

/* ----------------------------------------------------------- statistics */

async function loadStatistics() {
    document.getElementById('totalStudents').textContent = studenti.length;
    document.getElementById('totalPredmeti').textContent = predmeti.length;
    document.getElementById('totalSmerovi').textContent = smerovi.length;

    let totalGrades = 0;
    let gradeCount = 0;
    studenti.forEach(function (s) {
        totalGrades += s.ocene.reduce(function (a, b) { return a + b; }, 0);
        gradeCount += s.ocene.length;
    });
    document.getElementById('avgGrade').textContent =
        gradeCount > 0 ? (totalGrades / gradeCount).toFixed(2) : '0.00';

    await renderBestStudent();
    await renderBrucosi();
    await renderObavezni();
}

async function renderBestStudent() {
    const container = document.getElementById('bestStudent');

    try {
        const najbolji = await fetchJson('/studenti/najbolji');
        const prosek = calculateProsek(najbolji.ocene);

        container.innerHTML = `
            <div class="best-avatar">${initials(najbolji.ime)}</div>
            <div>
                <div class="best-name">${escapeHtml(najbolji.ime)}</div>
                <div class="best-detail">${escapeHtml(najbolji.smer ? najbolji.smer.naziv : 'Unassigned')} · Age ${najbolji.brojGodina}</div>
            </div>
            <div class="best-figures">
                <div>
                    <span class="metric-value">${prosek.toFixed(2)}</span>
                    <span class="metric-label">GPA</span>
                </div>
                <div>
                    <span class="metric-value">${najbolji.ocene.length}</span>
                    <span class="metric-label">Grades</span>
                </div>
            </div>
        `;
    } catch (error) {
        console.error('Failed to load the best student:', error);
        container.innerHTML = '<p class="is-empty">No student data available.</p>';
    }
}

async function renderBrucosi() {
    const container = document.getElementById('brucosiList');

    try {
        const brucosi = await fetchJson('/studenti/brucosi');

        if (brucosi.length === 0) {
            container.innerHTML = '<p class="is-empty">No first-year students recorded.</p>';
            return;
        }

        container.innerHTML = brucosi.map(function (b) {
            return `
                <div class="tile">
                    <strong>${escapeHtml(b.ime)}</strong>
                    <span>${escapeHtml(b.smer ? b.smer.naziv : 'Unassigned')}</span>
                    <span>GPA ${calculateProsek(b.ocene).toFixed(2)} · Age ${b.brojGodina}</span>
                </div>
            `;
        }).join('');
    } catch (error) {
        console.error('Failed to load first-year students:', error);
        container.innerHTML = '<p class="is-empty">First-year students could not be loaded.</p>';
    }
}

async function renderObavezni() {
    const container = document.getElementById('obavezniList');

    try {
        const obavezni = await fetchJson('/predmeti/obavezni');

        if (obavezni.length === 0) {
            container.innerHTML = '<p class="is-empty">No mandatory courses recorded.</p>';
            return;
        }

        container.innerHTML = obavezni.map(function (p) {
            return `
                <div class="tile">
                    <strong>${escapeHtml(p.naziv)}</strong>
                    <span>${p.brojPoena} ECTS · Year ${p.godina}</span>
                </div>
            `;
        }).join('');
    } catch (error) {
        console.error('Failed to load mandatory courses:', error);
        container.innerHTML = '<p class="is-empty">Mandatory courses could not be loaded.</p>';
    }
}

/* ---------------------------------------------------------------- utils */

function calculateProsek(ocene) {
    if (!ocene || ocene.length === 0) return 0;
    const suma = ocene.reduce(function (acc, val) { return acc + val; }, 0);
    return suma / ocene.length;
}

function initials(name) {
    return (name || '')
        .split(' ')
        .filter(Boolean)
        .slice(0, 2)
        .map(function (part) { return part.charAt(0).toUpperCase(); })
        .join('');
}

function escapeHtml(value) {
    return String(value == null ? '' : value)
        .replace(/&/g, '&amp;')
        .replace(/</g, '&lt;')
        .replace(/>/g, '&gt;')
        .replace(/"/g, '&quot;');
}

let toastTimer = null;

function showToast(message, isError) {
    const toast = document.getElementById('toast');
    toast.textContent = message;
    toast.classList.toggle('error', Boolean(isError));
    toast.hidden = false;

    clearTimeout(toastTimer);
    toastTimer = setTimeout(function () {
        toast.hidden = true;
    }, 4000);
}

function openModal(id) {
    document.getElementById(id).classList.add('open');
}

function closeModal(id) {
    document.getElementById(id).classList.remove('open');
}

document.addEventListener('keydown', function (event) {
    if (event.key === 'Escape') {
        document.querySelectorAll('.modal.open').forEach(function (modal) {
            modal.classList.remove('open');
        });
    }
});

window.addEventListener('click', function (event) {
    if (event.target.classList.contains('modal')) {
        event.target.classList.remove('open');
    }
});
