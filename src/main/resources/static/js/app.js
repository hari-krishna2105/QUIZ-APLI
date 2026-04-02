// Main App Logic for Quiz App

// -- Global State --
let currentQuestions = [];
let currentQuestionIndex = 0;
let userAnswers = {};
let timerInterval;
const TIME_PER_QUESTION = 60; // seconds
let timeRemaining = TIME_PER_QUESTION;

document.addEventListener('DOMContentLoaded', () => {
    // Determine which page we are on
    const path = window.location.pathname;
    
    // Auth Check
    const user = getUser();
    const publicPages = ['/index.html', '/register.html', '/'];
    const isPublic = publicPages.some(p => path.endsWith(p));

    if (!user && !isPublic) {
        window.location.href = 'index.html';
        return;
    }

    if (user && isPublic) {
        window.location.href = 'dashboard.html';
        return;
    }

    // Page Specific Initializations
    if (path.endsWith('index.html') || path.endsWith('/')) {
        initLogin();
    } else if (path.endsWith('register.html')) {
        initRegister();
    } else if (path.endsWith('dashboard.html')) {
        initDashboard(user);
    } else if (path.endsWith('quiz.html')) {
        initQuiz(user);
    } else if (path.endsWith('result.html')) {
        initResult(user);
    } else if (path.endsWith('admin.html')) {
        initAdmin(user);
    }

    // Global Logout
    const logoutBtn = document.getElementById('logoutBtn');
    if (logoutBtn) {
        logoutBtn.addEventListener('click', () => {
            localStorage.clear();
            window.location.href = 'index.html';
        });
    }
});

// -- Login Logic --
function initLogin() {
    const form = document.getElementById('loginForm');
    const msg = document.getElementById('authMessage');

    form.addEventListener('submit', async (e) => {
        e.preventDefault();
        msg.textContent = 'Logging in...';
        
        try {
            const data = await apiCall('/auth/login', 'POST', {
                email: form.email.value,
                password: form.password.value
            });
            localStorage.setItem('token', data.token);
            localStorage.setItem('user', JSON.stringify({id: data.id, name: data.name, role: data.role}));
            window.location.href = 'dashboard.html';
        } catch (error) {
            msg.textContent = error.message;
        }
    });
}

// -- Register Logic --
function initRegister() {
    const form = document.getElementById('registerForm');
    const msg = document.getElementById('authMessage');

    form.addEventListener('submit', async (e) => {
        e.preventDefault();
        msg.textContent = 'Registering...';
        
        try {
            const data = await apiCall('/auth/register', 'POST', {
                name: form.name.value,
                email: form.email.value,
                password: form.password.value
            });
            localStorage.setItem('token', data.token);
            localStorage.setItem('user', JSON.stringify({id: data.id, name: data.name, role: data.role}));
            window.location.href = 'dashboard.html';
        } catch (error) {
            msg.textContent = error.message;
        }
    });
}

// -- Dashboard Logic --
function initDashboard(user) {
    document.getElementById('userNameDisplay').textContent = `Welcome, ${user.name}`;
    
    if (user.role === 'ADMIN') {
        document.getElementById('adminDashboardLinkDiv').style.display = 'block';
    }
}

// Triggered from HTML onclick
function startQuizFlow(category) {
    localStorage.setItem('selectedCategory', category);
    window.location.href = 'quiz.html';
}

// -- Quiz Logic --
async function initQuiz(user) {
    const category = localStorage.getItem('selectedCategory') || 'All';
    document.getElementById('quizCategoryBadge').textContent = category;
    
    try {
        currentQuestions = await apiCall(`/quiz/start?category=${category}`);
        if (currentQuestions.length === 0) {
            document.getElementById('questionText').textContent = "No questions available for this category.";
            return;
        }
        
        document.getElementById('totalQuestionsNum').textContent = currentQuestions.length;
        userAnswers = {};
        currentQuestionIndex = 0;
        
        showQuestion();
        
        // Setup Next Btn
        document.getElementById('nextBtn').addEventListener('click', handleNextQuestion);

    } catch (error) {
        document.getElementById('questionText').textContent = "Failed to load questions.";
    }
}

function showQuestion() {
    timeRemaining = TIME_PER_QUESTION;
    updateTimerDisplay();
    clearInterval(timerInterval);
    timerInterval = setInterval(timerTick, 1000);

    const q = currentQuestions[currentQuestionIndex];
    document.getElementById('currentQuestionNum').textContent = currentQuestionIndex + 1;
    document.getElementById('questionText').textContent = q.question;
    
    const optionsContainer = document.getElementById('optionsContainer');
    optionsContainer.innerHTML = '';
    
    // Randomize options
    const options = [q.option1, q.option2, q.option3, q.option4].sort(() => Math.random() - 0.5);
    
    options.forEach(opt => {
        const btn = document.createElement('button');
        btn.className = 'option-btn';
        btn.textContent = opt;
        btn.onclick = () => selectOption(btn, opt, q.id);
        optionsContainer.appendChild(btn);
    });

    const nextBtn = document.getElementById('nextBtn');
    nextBtn.classList.add('disabled');
    nextBtn.disabled = true;
    
    if (currentQuestionIndex === currentQuestions.length - 1) {
        nextBtn.textContent = "Submit Quiz";
    } else {
        nextBtn.textContent = "Next Question";
    }
}

function selectOption(selectedBtn, value, questionId) {
    // UI changes
    const buttons = document.querySelectorAll('.option-btn');
    buttons.forEach(b => {
        b.classList.remove('selected');
        b.disabled = true; // disable after select
    });
    
    selectedBtn.classList.add('selected');
    
    // Save answer
    userAnswers[questionId] = value;
    
    // Enable Next
    const nextBtn = document.getElementById('nextBtn');
    nextBtn.classList.remove('disabled');
    nextBtn.disabled = false;

    // Optional: play sound here
}

function timerTick() {
    timeRemaining--;
    updateTimerDisplay();
    
    if (timeRemaining <= 0) {
        clearInterval(timerInterval);
        // Force next or submit
        handleNextQuestion();
    }
}

function updateTimerDisplay() {
    const text = document.getElementById('timerText');
    const bar = document.getElementById('timerBar');
    
    const minutes = Math.floor(timeRemaining / 60).toString().padStart(2, '0');
    const seconds = (timeRemaining % 60).toString().padStart(2, '0');
    text.textContent = `${minutes}:${seconds}`;
    
    const percent = (timeRemaining / TIME_PER_QUESTION) * 100;
    bar.style.width = `${percent}%`;
    
    if (percent < 25) {
        bar.style.backgroundColor = 'var(--danger)';
    } else if (percent < 50) {
        bar.style.backgroundColor = 'var(--warning)';
    } else {
        bar.style.backgroundColor = 'var(--success)';
    }
}

async function handleNextQuestion() {
    clearInterval(timerInterval);
    
    if (currentQuestionIndex < currentQuestions.length - 1) {
        currentQuestionIndex++;
        showQuestion();
    } else {
        // Submit Quiz
        document.getElementById('questionText').textContent = "Submitting your answers...";
        document.getElementById('optionsContainer').innerHTML = '';
        document.getElementById('nextBtn').style.display = 'none';
        
        const user = getUser();
        const category = localStorage.getItem('selectedCategory') || 'All';
        
        try {
            const result = await apiCall('/quiz/submit', 'POST', {
                userId: user.id,
                category: category,
                answers: userAnswers
            });
            // Store result in local storage briefly to show on next page
            localStorage.setItem('latestResult', JSON.stringify(result));
            window.location.href = 'result.html';
        } catch (error) {
            alert('Failed to submit quiz: ' + error.message);
        }
    }
}

// -- Result Logic --
async function initResult(user) {
    const latestResultStr = localStorage.getItem('latestResult');
    if (latestResultStr) {
        const res = JSON.parse(latestResultStr);
        document.getElementById('latestResultSection').style.display = 'block';
        document.getElementById('finalScore').textContent = res.score;
        document.getElementById('finalTotal').textContent = res.totalQuestions;
        localStorage.removeItem('latestResult'); // clear it
    }

    try {
        const myResults = await apiCall(`/quiz/results/${user.id}`);
        const leaderboard = await apiCall('/quiz/leaderboard');
        
        const myTbody = document.querySelector('#myResultsTable tbody');
        myResults.forEach(r => {
            const row = `<tr>
                <td>${r.category}</td>
                <td>${r.score}</td>
                <td>${r.totalQuestions}</td>
                <td>${new Date(r.date).toLocaleString()}</td>
            </tr>`;
            myTbody.innerHTML += row;
        });

        const leadTbody = document.querySelector('#leaderboardTable tbody');
        leaderboard.forEach((r, idx) => {
            const row = `<tr>
                <td>#${idx + 1}</td>
                <td>UserId-${r.userId}</td>
                <td>${r.category}</td>
                <td>${r.score}</td>
            </tr>`;
            leadTbody.innerHTML += row;
        });
    } catch (e) {
        console.error("Failed to load tables", e);
    }
}

// -- Admin Logic --
async function initAdmin(user) {
    if (user.role !== 'ADMIN') {
        window.location.href = 'dashboard.html';
        return;
    }

    const form = document.getElementById('addQuestionForm');
    const msg = document.getElementById('adminMessage');

    form.addEventListener('submit', async (e) => {
        e.preventDefault();
        msg.textContent = 'Adding...';
        msg.className = 'message';
        
        try {
            await apiCall('/admin/question', 'POST', {
                category: document.getElementById('qCategory').value,
                difficulty: document.getElementById('qDifficulty').value,
                question: document.getElementById('qText').value,
                option1: document.getElementById('qOpt1').value,
                option2: document.getElementById('qOpt2').value,
                option3: document.getElementById('qOpt3').value,
                option4: document.getElementById('qOpt4').value,
                correctAnswer: document.getElementById('qCorrect').value
            });
            msg.textContent = 'Question added successfully!';
            msg.className = 'message success-text';
            form.reset();
            loadQuestions(); // Reload table
        } catch (error) {
            msg.textContent = error.message;
            msg.className = 'message error-text';
        }
    });

    loadQuestions();
}

async function loadQuestions() {
    try {
        const questions = await apiCall('/admin/questions');
        const tbody = document.querySelector('#questionsTable tbody');
        tbody.innerHTML = '';
        
        questions.forEach(q => {
            const tr = document.createElement('tr');
            tr.innerHTML = `
                <td>${q.id}</td>
                <td>${q.category}</td>
                <td>${q.question}</td>
                <td>
                    <button class="btn warning-btn" onclick="deleteQuestion(${q.id})">Delete</button>
                </td>
            `;
            tbody.appendChild(tr);
        });
    } catch (e) {
        console.error('Failed to load questions:', e);
    }
}

async function deleteQuestion(id) {
    if(confirm('Are you sure you want to delete this question?')) {
        try {
            await apiCall(`/admin/question/${id}`, 'DELETE');
            loadQuestions(); // refresh
        } catch (error) {
            alert('Delete failed');
        }
    }
}
