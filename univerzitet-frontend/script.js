const API_URL = 'http://localhost:8080/api';

let studenti = [];
let predmeti = [];
let smerovi = [];
let departmani = [];

// Inicijalizacija aplikacije
document.addEventListener('DOMContentLoaded', function() {
    setupNavigation();
    loadAllData();
});

// Navigacija između tabova
function setupNavigation() {
    const navButtons = document.querySelectorAll('.nav-btn');
    navButtons.forEach(btn => {
        btn.addEventListener('click', function() {
            const targetTab = this.getAttribute('data-tab');
            switchTab(targetTab);
        });
    });
}

function switchTab(tabName) {
    document.querySelectorAll('.nav-btn').forEach(btn => btn.classList.remove('active'));
    document.querySelectorAll('.tab-content').forEach(tab => tab.classList.remove('active'));

    document.querySelector(`[data-tab="${tabName}"]`).classList.add('active');
    document.getElementById(tabName).classList.add('active');

    if (tabName === 'statistika') {
        loadStatistics();
    }
}

// Učitavanje svih podataka
async function loadAllData() {
    await Promise.all([
        loadStudenti(),
        loadPredmeti(),
        loadSmerovi(),
        loadDepartmani()
    ]);

    populateDropdowns();
}

async function loadStudenti() {
    try {
        const response = await fetch(`${API_URL}/studenti`);
        studenti = await response.json();
        displayStudenti(studenti);
    } catch (error) {
        console.error('Greška pri učitavanju studenata:', error);
        alert('Greška pri učitavanju studenata. Proverite da li je backend pokrenut na portu 8080.');
    }
}

async function loadPredmeti() {
    try {
        const response = await fetch(`${API_URL}/predmeti`);
        predmeti = await response.json();
        displayPredmeti(predmeti);
    } catch (error) {
        console.error('Greška pri učitavanju predmeta:', error);
    }
}

async function loadSmerovi() {
    try {
        const response = await fetch(`${API_URL}/smerovi`);
        smerovi = await response.json();
        displaySmerovi(smerovi);
    } catch (error) {
        console.error('Greška pri učitavanju smerova:', error);
    }
}

async function loadDepartmani() {
    try {
        const response = await fetch(`${API_URL}/departmani`);
        departmani = await response.json();
    } catch (error) {
        console.error('Greška pri učitavanju departmana:', error);
    }
}

// Prikaz studenata
function displayStudenti(studentiList) {
    const tbody = document.getElementById('studentiTableBody');
    tbody.innerHTML = '';

    studentiList.forEach(student => {
        const prosek = calculateProsek(student.ocene);
        const smerNaziv = student.smer ? student.smer.naziv : 'Nema';

        const row = `
            <tr>
                <td>${student.id}</td>
                <td><strong>${student.ime}</strong></td>
                <td>${smerNaziv}</td>
                <td>${student.brojGodina}</td>
                <td>${student.ocene.join(', ')}</td>
                <td><strong>${prosek.toFixed(2)}</strong></td>
                <td>
                    <div class="action-buttons">
                        <button class="btn btn-edit" onclick="editStudent(${student.id})">✏️ Izmeni</button>
                        <button class="btn btn-delete" onclick="deleteStudent(${student.id})">🗑️ Obriši</button>
                    </div>
                </td>
            </tr>
        `;
        tbody.innerHTML += row;
    });
}

// Prikaz predmeta
function displayPredmeti(predmetiList) {
    const tbody = document.getElementById('predmetiTableBody');
    tbody.innerHTML = '';

    predmetiList.forEach(predmet => {
        const obavezan = predmet.brojPoena > 7;
        const badge = obavezan
            ? '<span class="badge badge-success">DA</span>'
            : '<span class="badge badge-warning">NE</span>';

        const row = `
            <tr>
                <td>${predmet.id}</td>
                <td><strong>${predmet.naziv}</strong></td>
                <td>${predmet.brojPoena} ESPB</td>
                <td>${predmet.godina}. godina</td>
                <td>${badge}</td>
                <td>
                    <div class="action-buttons">
                        <button class="btn btn-edit" onclick="editPredmet(${predmet.id})">✏️ Izmeni</button>
                        <button class="btn btn-delete" onclick="deletePredmet(${predmet.id})">🗑️ Obriši</button>
                    </div>
                </td>
            </tr>
        `;
        tbody.innerHTML += row;
    });
}

// Prikaz smerova
function displaySmerovi(smeroviList) {
    const grid = document.getElementById('smeroviGrid');
    grid.innerHTML = '';

    smeroviList.forEach(smer => {
        const departmanNaziv = smer.departman ? smer.departman.naziv : 'Nema departman';
        const brojStudenata = studenti.filter(s => s.smer && s.smer.id === smer.id).length;
        const brojPredmeta = predmeti.filter(p => p.smer && p.smer.id === smer.id).length;

        const card = `
            <div class="card">
                <h3>📚 ${smer.naziv}</h3>
                <p><strong>Departman:</strong> ${departmanNaziv}</p>
                <p><strong>Broj studenata:</strong> ${brojStudenata}</p>
                <p><strong>Broj predmeta:</strong> ${brojPredmeta}</p>
                <div class="action-buttons" style="margin-top: 15px;">
                    <button class="btn btn-delete" onclick="deleteSmer(${smer.id})">🗑️ Obriši</button>
                </div>
            </div>
        `;
        grid.innerHTML += card;
    });
}

// Popunjavanje dropdown menija
function populateDropdowns() {
    // Smerovi dropdown za studente
    const studentSmerSelect = document.getElementById('studentSmer');
    const predmetSmerSelect = document.getElementById('predmetSmer');
    const filterSmerSelect = document.getElementById('filterSmer');

    [studentSmerSelect, predmetSmerSelect, filterSmerSelect].forEach(select => {
        const currentValue = select.value;
        select.innerHTML = '<option value="">Izaberi smer</option>';
        smerovi.forEach(smer => {
            select.innerHTML += `<option value="${smer.id}">${smer.naziv}</option>`;
        });
        select.value = currentValue;
    });

    // Departmani dropdown
    const smerDepartmanSelect = document.getElementById('smerDepartman');
    smerDepartmanSelect.innerHTML = '<option value="">Izaberi departman</option>';
    departmani.forEach(dep => {
        smerDepartmanSelect.innerHTML += `<option value="${dep.id}">${dep.naziv}</option>`;
    });
}

// Pretraga studenata
function searchStudenti() {
    const searchTerm = document.getElementById('searchStudent').value.toLowerCase();
    const filtered = studenti.filter(s =>
        s.ime.toLowerCase().includes(searchTerm)
    );
    displayStudenti(filtered);
}

// Filtriranje studenata po smeru
function filterStudentiBySmjer() {
    const smerId = document.getElementById('filterSmer').value;
    if (smerId === '') {
        displayStudenti(studenti);
    } else {
        const filtered = studenti.filter(s =>
            s.smer && s.smer.id == smerId
        );
        displayStudenti(filtered);
    }
}

// Pretraga predmeta
function searchPredmeti() {
    const searchTerm = document.getElementById('searchPredmet').value.toLowerCase();
    const filtered = predmeti.filter(p =>
        p.naziv.toLowerCase().includes(searchTerm)
    );
    displayPredmeti(filtered);
}

// Filtriranje predmeta
function filterPredmeti() {
    const filterValue = document.getElementById('filterPredmet').value;
    let filtered = predmeti;

    switch(filterValue) {
        case 'obavezni':
            filtered = predmeti.filter(p => p.brojPoena > 7);
            break;
        case 'godina1':
            filtered = predmeti.filter(p => p.godina === 1);
            break;
        case 'godina2':
            filtered = predmeti.filter(p => p.godina === 2);
            break;
    }

    displayPredmeti(filtered);
}

// Modal funkcije za studenta
function showAddStudentModal() {
    document.getElementById('studentModalTitle').textContent = 'Dodaj studenta';
    document.getElementById('studentForm').reset();
    document.getElementById('studentId').value = '';
    document.getElementById('studentModal').style.display = 'block';
}

function closeStudentModal() {
    document.getElementById('studentModal').style.display = 'none';
}

async function editStudent(id) {
    const student = studenti.find(s => s.id === id);
    if (!student) return;

    document.getElementById('studentModalTitle').textContent = 'Izmeni studenta';
    document.getElementById('studentId').value = student.id;
    document.getElementById('studentIme').value = student.ime;
    document.getElementById('studentBrojGodina').value = student.brojGodina;
    document.getElementById('studentSmer').value = student.smer ? student.smer.id : '';
    document.getElementById('studentOcene').value = student.ocene.join(', ');
    document.getElementById('studentModal').style.display = 'block';
}

async function saveStudent(event) {
    event.preventDefault();

    const id = document.getElementById('studentId').value;
    const ime = document.getElementById('studentIme').value;
    const brojGodina = parseInt(document.getElementById('studentBrojGodina').value);
    const smerId = document.getElementById('studentSmer').value;
    const oceneStr = document.getElementById('studentOcene').value;

    const ocene = oceneStr.split(',').map(o => parseFloat(o.trim()));

    const studentData = {
        ime,
        brojGodina,
        ocene,
        smer: smerId ? { id: parseInt(smerId) } : null
    };

    try {
        let response;
        if (id) {
            response = await fetch(`${API_URL}/studenti/${id}`, {
                method: 'PUT',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(studentData)
            });
        } else {
            response = await fetch(`${API_URL}/studenti`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(studentData)
            });
        }

        if (response.ok) {
            closeStudentModal();
            await loadStudenti();
            alert('Student uspešno sačuvan!');
        }
    } catch (error) {
        console.error('Greška pri čuvanju studenta:', error);
        alert('Greška pri čuvanju studenta!');
    }
}

async function deleteStudent(id) {
    if (!confirm('Da li ste sigurni da želite da obrišete ovog studenta?')) {
        return;
    }

    try {
        const response = await fetch(`${API_URL}/studenti/${id}`, {
            method: 'DELETE'
        });

        if (response.ok) {
            await loadStudenti();
            alert('Student uspešno obrisan!');
        }
    } catch (error) {
        console.error('Greška pri brisanju studenta:', error);
        alert('Greška pri brisanju studenta!');
    }
}

// Modal funkcije za predmet
function showAddPredmetModal() {
    document.getElementById('predmetModalTitle').textContent = 'Dodaj predmet';
    document.getElementById('predmetForm').reset();
    document.getElementById('predmetId').value = '';
    document.getElementById('predmetModal').style.display = 'block';
}

function closePredmetModal() {
    document.getElementById('predmetModal').style.display = 'none';
}

async function editPredmet(id) {
    const predmet = predmeti.find(p => p.id === id);
    if (!predmet) return;

    document.getElementById('predmetModalTitle').textContent = 'Izmeni predmet';
    document.getElementById('predmetId').value = predmet.id;
    document.getElementById('predmetNaziv').value = predmet.naziv;
    document.getElementById('predmetPoena').value = predmet.brojPoena;
    document.getElementById('predmetGodina').value = predmet.godina;
    document.getElementById('predmetSmer').value = predmet.smer ? predmet.smer.id : '';
    document.getElementById('predmetModal').style.display = 'block';
}

async function savePredmet(event) {
    event.preventDefault();

    const id = document.getElementById('predmetId').value;
    const naziv = document.getElementById('predmetNaziv').value;
    const brojPoena = parseInt(document.getElementById('predmetPoena').value);
    const godina = parseInt(document.getElementById('predmetGodina').value);
    const smerId = document.getElementById('predmetSmer').value;

    const predmetData = {
        naziv,
        brojPoena,
        godina,
        smer: smerId ? { id: parseInt(smerId) } : null
    };

    try {
        let response;
        if (id) {
            response = await fetch(`${API_URL}/predmeti/${id}`, {
                method: 'PUT',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(predmetData)
            });
        } else {
            response = await fetch(`${API_URL}/predmeti`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(predmetData)
            });
        }

        if (response.ok) {
            closePredmetModal();
            await loadPredmeti();
            alert('Predmet uspešno sačuvan!');
        }
    } catch (error) {
        console.error('Greška pri čuvanju predmeta:', error);
        alert('Greška pri čuvanju predmeta!');
    }
}

async function deletePredmet(id) {
    if (!confirm('Da li ste sigurni da želite da obrišete ovaj predmet?')) {
        return;
    }

    try {
        const response = await fetch(`${API_URL}/predmeti/${id}`, {
            method: 'DELETE'
        });

        if (response.ok) {
            await loadPredmeti();
            alert('Predmet uspešno obrisan!');
        }
    } catch (error) {
        console.error('Greška pri brisanju predmeta:', error);
        alert('Greška pri brisanju predmeta!');
    }
}

// Modal funkcije za smer
function showAddSmerModal() {
    document.getElementById('smerForm').reset();
    document.getElementById('smerModal').style.display = 'block';
}

function closeSmerModal() {
    document.getElementById('smerModal').style.display = 'none';
}

async function saveSmer(event) {
    event.preventDefault();

    const naziv = document.getElementById('smerNaziv').value;
    const departmanId = document.getElementById('smerDepartman').value;

    const smerData = {
        naziv,
        departman: departmanId ? { id: parseInt(departmanId) } : null
    };

    try {
        const response = await fetch(`${API_URL}/smerovi`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(smerData)
        });

        if (response.ok) {
            closeSmerModal();
            await loadSmerovi();
            populateDropdowns();
            alert('Smer uspešno sačuvan!');
        }
    } catch (error) {
        console.error('Greška pri čuvanju smera:', error);
        alert('Greška pri čuvanju smera!');
    }
}

async function deleteSmer(id) {
    const brojStudenata = studenti.filter(s => s.smer && s.smer.id === id).length;
    const brojPredmeta = predmeti.filter(p => p.smer && p.smer.id === id).length;

    if (brojStudenata > 0 || brojPredmeta > 0) {
        alert(`Ne možete obrisati smer koji ima studente (${brojStudenata}) ili predmete (${brojPredmeta})!`);
        return;
    }

    if (!confirm('Da li ste sigurni da želite da obrišete ovaj smer?')) {
        return;
    }

    try {
        const response = await fetch(`${API_URL}/smerovi/${id}`, {
            method: 'DELETE'
        });

        if (response.ok) {
            await loadSmerovi();
            populateDropdowns();
            alert('Smer uspešno obrisan!');
        }
    } catch (error) {
        console.error('Greška pri brisanju smera:', error);
        alert('Greška pri brisanju smera!');
    }
}

// Statistika
async function loadStatistics() {
    // Ukupno
    document.getElementById('totalStudents').textContent = studenti.length;
    document.getElementById('totalPredmeti').textContent = predmeti.length;
    document.getElementById('totalSmerovi').textContent = smerovi.length;

    // Prosečna ocena
    let totalGrades = 0;
    let gradeCount = 0;
    studenti.forEach(s => {
        totalGrades += s.ocene.reduce((a, b) => a + b, 0);
        gradeCount += s.ocene.length;
    });
    const avgGrade = gradeCount > 0 ? (totalGrades / gradeCount).toFixed(2) : '0.00';
    document.getElementById('avgGrade').textContent = avgGrade;

    // Najbolji student
    try {
        const response = await fetch(`${API_URL}/studenti/najbolji`);
        if (response.ok) {
            const najbolji = await response.json();
            const prosek = calculateProsek(najbolji.ocene);
            document.getElementById('bestStudent').innerHTML = `
                <h4>🏆 ${najbolji.ime}</h4>
                <p><strong>Prosek:</strong> ${prosek.toFixed(2)}</p>
                <p><strong>Smer:</strong> ${najbolji.smer ? najbolji.smer.naziv : 'Nema'}</p>
                <p><strong>Broj godina:</strong> ${najbolji.brojGodina}</p>
                <p><strong>Ocene:</strong> ${najbolji.ocene.join(', ')}</p>
            `;
        }
    } catch (error) {
        console.error('Greška pri učitavanju najboljeg studenta:', error);
    }

    // Brucoši
    try {
        const response = await fetch(`${API_URL}/studenti/brucosi`);
        if (response.ok) {
            const brucosi = await response.json();
            const brucosiDiv = document.getElementById('brucosiList');
            brucosiDiv.innerHTML = '';

            if (brucosi.length === 0) {
                brucosiDiv.innerHTML = '<p>Nema brucoša</p>';
            } else {
                brucosi.forEach(b => {
                    const prosek = calculateProsek(b.ocene);
                    brucosiDiv.innerHTML += `
                        <div class="brucosi-item">
                            <strong>${b.ime}</strong><br>
                            Smer: ${b.smer ? b.smer.naziv : 'Nema'}<br>
                            Prosek: ${prosek.toFixed(2)}
                        </div>
                    `;
                });
            }
        }
    } catch (error) {
        console.error('Greška pri učitavanju brucoša:', error);
    }

    // Obavezni predmeti
    try {
        const response = await fetch(`${API_URL}/predmeti/obavezni`);
        if (response.ok) {
            const obavezni = await response.json();
            const obavezniDiv = document.getElementById('obavezniList');
            obavezniDiv.innerHTML = '';

            if (obavezni.length === 0) {
                obavezniDiv.innerHTML = '<p>Nema obaveznih predmeta</p>';
            } else {
                obavezni.forEach(p => {
                    obavezniDiv.innerHTML += `
                        <div class="predmet-item">
                            <strong>${p.naziv}</strong><br>
                            Poena: ${p.brojPoena} ESPB<br>
                            Godina: ${p.godina}
                        </div>
                    `;
                });
            }
        }
    } catch (error) {
        console.error('Greška pri učitavanju obaveznih predmeta:', error);
    }
}

// Helper funkcije
function calculateProsek(ocene) {
    if (!ocene || ocene.length === 0) return 0;
    const suma = ocene.reduce((acc, val) => acc + val, 0);
    return suma / ocene.length;
}

// Zatvaranje modala klikom van njega
window.onclick = function(event) {
    if (event.target.classList.contains('modal')) {
        event.target.style.display = 'none';
    }
}
