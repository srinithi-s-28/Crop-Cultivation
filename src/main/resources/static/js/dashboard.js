const API_BASE_URL = 'http://localhost:9090/api';
let currentUser = null;

// Check authentication on page load
document.addEventListener('DOMContentLoaded', () => {
    // For session-based auth, we don't need to check localStorage token
    // The server will handle session validation
    
    // Load dashboard data
    loadDashboardData();
    
    // Setup navigation
    setupNavigation();
    
    // Setup logout
    document.getElementById('logoutBtn').addEventListener('click', logout);
});

function setupNavigation() {
    const sidebarLinks = document.querySelectorAll('.sidebar-link');
    sidebarLinks.forEach(link => {
        link.addEventListener('click', (e) => {
            e.preventDefault();
            const section = link.dataset.section;
            showSection(section);
            
            // Update active link
            sidebarLinks.forEach(l => l.classList.remove('active'));
            link.classList.add('active');
        });
    });
}

function showSection(sectionName) {
    const sections = document.querySelectorAll('.content-section');
    sections.forEach(section => section.classList.remove('active'));
    
    const targetSection = document.getElementById(`${sectionName}-section`);
    if (targetSection) {
        targetSection.classList.add('active');
        
        // Load section-specific data
        switch(sectionName) {
            case 'fields':
                loadFields();
                break;
            case 'crops':
                loadCrops();
                break;
            case 'schedules':
                loadSchedules();
                break;
        }
    }
}

async function loadDashboardData() {
    try {
        const options = {
            credentials: 'include',
            headers: {
                'Content-Type': 'application/json'
            }
        };
        
        // Load fields count
        const fieldsResponse = await fetch(`${API_BASE_URL}/fields`, options);
        if (fieldsResponse.ok) {
            const fields = await fieldsResponse.json();
            document.getElementById('totalFields').textContent = fields.length;
        } else if (fieldsResponse.status === 401) {
            // Session expired, redirect to login
            window.location.href = '/farmer-login';
            return;
        }
        
        // Load schedules count
        const schedulesResponse = await fetch(`${API_BASE_URL}/schedules`, options);
        if (schedulesResponse.ok) {
            const schedules = await schedulesResponse.json();
            const activeSchedules = schedules.filter(s => s.status === 'GROWING' || s.status === 'PLANTED');
            document.getElementById('activeSchedules').textContent = activeSchedules.length;
        }
        
        // Load upcoming harvests (if endpoint exists)
        try {
            const harvestsResponse = await fetch(`${API_BASE_URL}/schedules/upcoming-harvests?days=30`, options);
            if (harvestsResponse.ok) {
                const harvests = await harvestsResponse.json();
                document.getElementById('upcomingHarvests').textContent = harvests.length;
            }
        } catch (e) {
            // Endpoint might not exist, set default
            document.getElementById('upcomingHarvests').textContent = '0';
        }
        
    } catch (error) {
        console.error('Error loading dashboard data:', error);
    }
}

async function loadFields() {
    try {
        const response = await fetch(`${API_BASE_URL}/fields`, {
            credentials: 'include',
            headers: {
                'Content-Type': 'application/json'
            }
        });
        
        if (response.ok) {
            const fields = await response.json();
            displayFields(fields);
        }
    } catch (error) {
        console.error('Error loading fields:', error);
    }
}

function displayFields(fields) {
    const container = document.getElementById('fieldsContainer');
    if (fields.length === 0) {
        container.innerHTML = '<p>No fields found. Add your first field!</p>';
        return;
    }
    
    container.innerHTML = fields.map(field => `
        <div class="card">
            <h3>${field.fieldName}</h3>
            <p><strong>Location:</strong> ${field.location || 'Not specified'}</p>
            <p><strong>Area:</strong> ${field.areaHectares} hectares</p>
            <p><strong>Soil Type:</strong> ${field.soilType || 'Not specified'}</p>
            <div class="card-actions">
                <button class="btn btn-secondary" onclick="editField(${field.id})">Edit</button>
                <button class="btn btn-danger" onclick="deleteField(${field.id})">Delete</button>
            </div>
        </div>
    `).join('');
}

async function loadCrops() {
    try {
        const response = await fetch(`${API_BASE_URL}/crops`);
        if (response.ok) {
            const crops = await response.json();
            displayCrops(crops);
        }
    } catch (error) {
        console.error('Error loading crops:', error);
    }
}

function displayCrops(crops) {
    const container = document.getElementById('cropsContainer');
    container.innerHTML = crops.map(crop => `
        <div class="card">
            <h3>${crop.cropName}</h3>
            <p><strong>Variety:</strong> ${crop.variety || 'Not specified'}</p>
            <p><strong>Growth Duration:</strong> ${crop.growthDurationDays} days</p>
            <p><strong>Planting Season:</strong> ${crop.plantingSeason || 'Any season'}</p>
            <p>${crop.description || ''}</p>
        </div>
    `).join('');
}

async function loadSchedules() {
    try {
        const response = await fetch(`${API_BASE_URL}/schedules`, {
            credentials: 'include',
            headers: {
                'Content-Type': 'application/json'
            }
        });
        
        if (response.ok) {
            const schedules = await response.json();
            displaySchedules(schedules);
        } else if (response.status === 401) {
            window.location.href = '/farmer-login';
        }
    } catch (error) {
        console.error('Error loading schedules:', error);
    }
}

function displaySchedules(schedules) {
    const container = document.getElementById('schedulesContainer');
    if (schedules.length === 0) {
        container.innerHTML = '<p>No schedules found. Create your first crop schedule!</p>';
        return;
    }
    
    container.innerHTML = schedules.map(schedule => `
        <div class="card">
            <h3>${schedule.crop.cropName} - ${schedule.field.fieldName}</h3>
            <p><strong>Status:</strong> <span class="status-${schedule.status.toLowerCase()}">${schedule.status}</span></p>
            <p><strong>Planting Date:</strong> ${new Date(schedule.plantingDate).toLocaleDateString()}</p>
            <p><strong>Expected Harvest:</strong> ${new Date(schedule.expectedHarvestDate).toLocaleDateString()}</p>
            ${schedule.actualHarvestDate ? `<p><strong>Actual Harvest:</strong> ${new Date(schedule.actualHarvestDate).toLocaleDateString()}</p>` : ''}
            <p>${schedule.notes || ''}</p>
        </div>
    `).join('');
}

// Modal functions
function showAddFieldModal() {
    document.getElementById('addFieldModal').style.display = 'block';
}

function closeModal(modalId) {
    document.getElementById(modalId).style.display = 'none';
}

// Add field form submission
document.getElementById('addFieldForm')?.addEventListener('submit', async (e) => {
    e.preventDefault();
    
    const formData = new FormData(e.target);
    const fieldData = {
        fieldName: formData.get('fieldName'),
        location: formData.get('location'),
        areaHectares: parseFloat(formData.get('areaHectares')),
        soilType: formData.get('soilType')
    };
    
    try {
        const response = await fetch(`${API_BASE_URL}/fields`, {
            method: 'POST',
            credentials: 'include',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(fieldData)
        });
        
        if (response.ok) {
            closeModal('addFieldModal');
            loadFields();
            loadDashboardData(); // Refresh dashboard counts
            e.target.reset();
        } else {
            alert('Error adding field');
        }
    } catch (error) {
        console.error('Error adding field:', error);
        alert('Network error');
    }
});

function logout() {
    // For session-based auth, redirect to logout endpoint
    window.location.href = '/logout';
}

// Close modal when clicking outside
window.onclick = function(event) {
    const modals = document.querySelectorAll('.modal');
    modals.forEach(modal => {
        if (event.target === modal) {
            modal.style.display = 'none';
        }
    });
}