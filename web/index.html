<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Grade Tracker</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }

        body {
            font-family: 'Segoe UI', sans-serif;
            background: #f0f2f5;
            color: #333;
        }

        header {
            background: #2c3e50;
            color: white;
            padding: 20px 40px;
            font-size: 24px;
            font-weight: bold;
            letter-spacing: 1px;
        }

        .container {
            max-width: 900px;
            margin: 30px auto;
            padding: 0 20px;
        }

        .card {
            background: white;
            border-radius: 12px;
            padding: 24px;
            margin-bottom: 24px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.08);
        }

        .card h2 {
            margin-bottom: 16px;
            color: #2c3e50;
            font-size: 18px;
        }

        .input-row {
            display: flex;
            gap: 10px;
        }

        input {
            flex: 1;
            padding: 10px 14px;
            border: 1px solid #ddd;
            border-radius: 8px;
            font-size: 15px;
            outline: none;
            transition: border 0.2s;
        }

        input:focus { border-color: #3498db; }

        button {
            padding: 10px 20px;
            border: none;
            border-radius: 8px;
            font-size: 15px;
            cursor: pointer;
            transition: background 0.2s;
        }

        .btn-primary {
            background: #3498db;
            color: white;
        }

        .btn-primary:hover { background: #2980b9; }

        .btn-danger {
            background: #e74c3c;
            color: white;
            padding: 6px 14px;
            font-size: 13px;
        }

        .btn-danger:hover { background: #c0392b; }

        .btn-success {
            background: #2ecc71;
            color: white;
        }

        .btn-success:hover { background: #27ae60; }

        /* Student Table */
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 10px;
        }

        th {
            background: #2c3e50;
            color: white;
            padding: 12px;
            text-align: left;
            font-size: 14px;
        }

        td {
            padding: 12px;
            border-bottom: 1px solid #eee;
            font-size: 14px;
        }

        tr:hover td { background: #f8f9fa; }

        .badge {
            padding: 4px 10px;
            border-radius: 20px;
            font-size: 12px;
            font-weight: bold;
        }

        .badge-pass {
            background: #d5f5e3;
            color: #1e8449;
        }

        .badge-fail {
            background: #fadbd8;
            color: #922b21;
        }

        .empty-msg {
            text-align: center;
            color: #aaa;
            padding: 30px;
            font-size: 15px;
        }

        .message {
            padding: 10px 16px;
            border-radius: 8px;
            margin-top: 12px;
            font-size: 14px;
            display: none;
        }

        .message.success {
            background: #d5f5e3;
            color: #1e8449;
            display: block;
        }

        .message.error {
            background: #fadbd8;
            color: #922b21;
            display: block;
        }
    </style>
</head>
<body>

<header>🎓 Student Grade Tracker</header>

<div class="container">

    <!-- ADD STUDENT -->
    <div class="card">
        <h2>➕ Add New Student</h2>
        <div class="input-row">
            <input type="text" id="studentName" placeholder="Enter student name..."/>
            <button class="btn-primary" onclick="addStudent()">Add Student</button>
        </div>
        <div id="studentMsg" class="message"></div>
    </div>

    <!-- ADD GRADE -->
    <div class="card">
        <h2>📝 Add Grade</h2>
        <div class="input-row">
            <input type="number" id="gradeStudentId" placeholder="Student ID"/>
            <input type="number" id="gradeValue" placeholder="Grade (0-100)" min="0" max="100"/>
            <button class="btn-success" onclick="addGrade()">Add Grade</button>
        </div>
        <div id="gradeMsg" class="message"></div>
    </div>

    <!-- STUDENTS TABLE -->
    <div class="card">
        <h2>👥 All Students</h2>
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Grades</th>
                    <th>Average</th>
                    <th>Status</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody id="studentTable">
                <tr>
                    <td colspan="6" class="empty-msg">
                        No students yet. Add one above!
                    </td>
                </tr>
            </tbody>
        </table>
    </div>

</div>

<script>
    const API = 'http://localhost:8080/api';

    // ── LOAD ALL STUDENTS ──
    async function loadStudents() {
        try {
            const res = await fetch(`${API}/students`);
            const students = await res.json();
            renderTable(students);
        } catch (err) {
            console.error('Server not running?', err);
        }
    }

    // ── RENDER TABLE ──
    function renderTable(students) {
        const tbody = document.getElementById('studentTable');
        if (students.length === 0) {
            tbody.innerHTML = `
                <tr>
                    <td colspan="6" class="empty-msg">
                        No students yet. Add one above!
                    </td>
                </tr>`;
            return;
        }

        tbody.innerHTML = students.map(s => `
            <tr>
                <td>${s.id}</td>
                <td>${s.name}</td>
                <td>${s.grades.length > 0 ? s.grades.join(', ') : '—'}</td>
                <td>${s.average.toFixed(1)}</td>
                <td>
                    <span class="badge ${s.passed ? 'badge-pass' : 'badge-fail'}">
                        ${s.passed ? '✅ Pass' : '❌ Fail'}
                    </span>
                </td>
                <td>
                    <button class="btn-danger"
                        onclick="deleteStudent(${s.id})">
                        Delete
                    </button>
                </td>
            </tr>
        `).join('');
    }

    // ── ADD STUDENT ──
    async function addStudent() {
        const name = document.getElementById('studentName').value.trim();
        if (!name) {
            showMsg('studentMsg', 'Please enter a name!', 'error');
            return;
        }
        const res = await fetch(`${API}/students`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ name })
        });
        if (res.ok) {
            document.getElementById('studentName').value = '';
            showMsg('studentMsg', 'Student added successfully!', 'success');
            loadStudents();
        }
    }

    // ── ADD GRADE ──
    async function addGrade() {
        const studentId = document.getElementById('gradeStudentId').value;
        const grade     = document.getElementById('gradeValue').value;

        if (!studentId || !grade) {
            showMsg('gradeMsg', 'Please enter Student ID and Grade!', 'error');
            return;
        }
        if (grade < 0 || grade > 100) {
            showMsg('gradeMsg', 'Grade must be between 0 and 100!', 'error');
            return;
        }

        const res = await fetch(`${API}/grades`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ studentId: parseInt(studentId), grade: parseFloat(grade) })
        });

        if (res.ok) {
            document.getElementById('gradeStudentId').value = '';
            document.getElementById('gradeValue').value = '';
            showMsg('gradeMsg', 'Grade added successfully!', 'success');
            loadStudents();
        } else {
            showMsg('gradeMsg', 'Student ID not found!', 'error');
        }
    }

    // ── DELETE STUDENT ──
    async function deleteStudent(id) {
        const res = await fetch(`${API}/students/${id}`, { method: 'DELETE' });
        if (res.ok) {
            loadStudents();
        }
    }

    // ── SHOW MESSAGE ──
    function showMsg(id, text, type) {
        const el = document.getElementById(id);
        el.textContent = text;
        el.className = `message ${type}`;
        setTimeout(() => { el.className = 'message'; }, 3000);
    }

    // Load on page start
    loadStudents();
</script>

</body>
</html>