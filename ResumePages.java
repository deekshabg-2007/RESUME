import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;

public class ResumePages {
    public static void home(HttpExchange exchange) throws IOException {

        if (!exchange.getRequestMethod().equals("GET")) {
            ARE3.send(exchange, 405, "Method not allowed", "text/plain");
            return;
        }

        String html = """
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>ResumeIQ | Smart Resume Evaluator</title>

<style>

* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: Arial, sans-serif;
}

body {
    background: #080e0b;
    color: #effff3;
}

/* SIDEBAR */

.sidebar {
    width: 245px;
    height: 100vh;
    background: #0d1711;
    border-right: 1px solid #203c2a;
    position: fixed;
    left: 0;
    top: 0;
    padding: 28px 17px;
    display: flex;
    flex-direction: column;
    z-index: 10;
}

.logo {
    font-size: 25px;
    font-weight: bold;
    color: #65ff91;
    margin: 5px 10px 45px;
}

.logo span {
    color: white;
}

.menu-title {
    color: #738c7b;
    font-size: 11px;
    letter-spacing: 2px;
    margin: 0 12px 15px;
}

.nav-btn {
    border: none;
    background: transparent;
    color: #a5b8aa;
    text-align: left;
    padding: 14px 13px;
    margin-bottom: 7px;
    border-radius: 9px;
    cursor: pointer;
    font-size: 14px;
    width: 100%;
    transition: .2s;
}

.nav-btn:hover,
.nav-btn.active {
    background: #193523;
    color: #65ff91;
}

.nav-btn .ico {
    display: inline-block;
    width: 29px;
    font-size: 17px;
}

.sidebar-bottom {
    margin-top: auto;
    color: #718678;
    font-size: 12px;
    line-height: 1.7;
    padding: 12px;
}

/* MAIN */

.main {
    margin-left: 245px;
    min-height: 100vh;
}

.topbar {
    height: 75px;
    border-bottom: 1px solid #1d3826;
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 0 40px;
    background: #0b130e;
}

.topbar small {
    color: #91a698;
}

.avatar {
    width: 41px;
    height: 41px;
    border-radius: 50%;
    background: #65ff91;
    color: #07140b;
    display: flex;
    align-items: center;
    justify-content: center;
    font-size: 19px;
    font-weight: bold;
    box-shadow: 0 0 17px #65ff9155;
}

.content {
    max-width: 1200px;
    margin: auto;
    padding: 38px 40px 65px;
}

.page {
    display: none;
    animation: appear .3s ease;
}

.page.active {
    display: block;
}

@keyframes appear {
    from { opacity: 0; transform: translateY(7px); }
    to { opacity: 1; transform: translateY(0); }
}

.heading {
    font-size: 28px;
    margin-bottom: 10px;
}

.heading span {
    color: #65ff91;
}

.description {
    color: #93a99a;
    font-size: 14px;
    line-height: 1.7;
    margin-bottom: 28px;
}

.card {
    background: #101b14;
    border: 1px solid #254530;
    border-radius: 15px;
    padding: 25px;
    margin-bottom: 20px;
}

.card h3 {
    color: #65ff91;
    font-size: 17px;
    margin-bottom: 15px;
}

.card p {
    color: #aabdaf;
    font-size: 14px;
    line-height: 1.7;
}

.grid {
    display: grid;
    grid-template-columns: repeat(2, 1fr);
    gap: 18px;
}

.stat-grid {
    display: grid;
    grid-template-columns: repeat(3, 1fr);
    gap: 17px;
    margin-bottom: 23px;
}

.stat-card {
    background: #101b14;
    border: 1px solid #254530;
    padding: 23px;
    border-radius: 14px;
}

.stat-card small {
    color: #94a99a;
    font-size: 13px;
}

.stat-card h2 {
    color: #65ff91;
    font-size: 30px;
    margin-top: 12px;
}

/* OVERVIEW */

.welcome {
    background: linear-gradient(120deg, #102a19, #101b14);
    border: 1px solid #326743;
    padding: 30px;
    border-radius: 16px;
    margin-bottom: 23px;
}

.welcome h2 {
    font-size: 24px;
    margin-bottom: 10px;
}

.welcome h2 span {
    color: #65ff91;
}

.score-layout {
    display: flex;
    align-items: center;
    gap: 30px;
    flex-wrap: wrap;
}

.score-circle {
    height: 155px;
    width: 155px;
    border-radius: 50%;
    border: 9px solid #65ff91;
    box-shadow: 0 0 25px #65ff9144;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    flex-shrink: 0;
}

.score-circle strong {
    color: #65ff91;
    font-size: 39px;
}

.score-circle small {
    color: #a4b9aa;
    font-size: 12px;
}

.score-info h2 {
    margin-bottom: 12px;
}

.score-info p {
    color: #aabdaf;
    margin: 10px 0;
    font-size: 14px;
}

/* UPLOAD */

.upload-box {
    border: 2px dashed #397c4c;
    background: #0b160f;
    border-radius: 13px;
    padding: 40px 20px;
    text-align: center;
    cursor: pointer;
    margin-top: 15px;
    transition: .2s;
}

.upload-box:hover {
    border-color: #65ff91;
    background: #13291a;
}

.upload-box .symbol {
    font-size: 40px;
    margin-bottom: 15px;
}

.upload-box strong {
    color: #65ff91;
}

.upload-box p {
    color: #8fa697;
    font-size: 13px;
    margin-top: 10px;
}

input[type=file] {
    display: none;
}

select {
    width: 100%;
    padding: 14px;
    border-radius: 8px;
    background: #09120c;
    color: white;
    border: 1px solid #345c40;
    outline: none;
    margin-top: 12px;
}

label {
    display: block;
    color: #d9e8dd;
    margin-top: 22px;
    font-size: 14px;
}

.file-name {
    color: #65ff91;
    font-size: 13px;
    margin-top: 14px;
}

/* BUTTONS */

.btn {
    background: #65ff91;
    color: #07140b;
    border: none;
    padding: 15px 23px;
    border-radius: 8px;
    cursor: pointer;
    font-weight: bold;
    font-size: 14px;
    margin-top: 20px;
    transition: .2s;
}

.btn:hover {
    background: #3be879;
    box-shadow: 0 0 18px #65ff9155;
}

.btn:disabled {
    opacity: .5;
    cursor: wait;
}

.btn-secondary {
    background: #1c3825;
    color: #65ff91;
}

.error {
    color: #ff9292;
    font-size: 13px;
    margin-top: 14px;
}

/* SKILL TAGS */

.tag {
    display: inline-block;
    padding: 9px 13px;
    margin: 5px;
    border-radius: 7px;
    font-size: 13px;
}

.good {
    background: #153d24;
    color: #65ff91;
    border: 1px solid #34784a;
}

.bad {
    background: #3a211d;
    color: #ff9c86;
    border: 1px solid #814438;
}

/* LISTS */

.result-list {
    list-style: none;
}

.result-list li {
    padding: 13px 5px;
    border-bottom: 1px solid #243b2b;
    color: #c2d1c6;
    font-size: 14px;
    line-height: 1.6;
}

.result-list li:last-child {
    border-bottom: none;
}

.progress {
    width: 100%;
    height: 9px;
    background: #25372a;
    border-radius: 20px;
    overflow: hidden;
    margin: 15px 0 22px;
}

.progress-fill {
    height: 100%;
    background: #65ff91;
    border-radius: 20px;
    width: 0;
    transition: .5s;
}

/* JOB RECOMMENDATIONS */

.recommendation-card {
    background: #101b14;
    border: 1px solid #31583b;
    border-radius: 13px;
    padding: 21px;
    margin-bottom: 15px;
}

.recommendation-top {
    display: flex;
    align-items: center;
    justify-content: space-between;
    gap: 15px;
    flex-wrap: wrap;
    margin-bottom: 12px;
}

.recommendation-top h3 {
    color: #65ff91;
    font-size: 18px;
    margin: 0;
}

.match-pill {
    background: #193d25;
    color: #65ff91;
    border: 1px solid #397c4c;
    border-radius: 20px;
    padding: 7px 12px;
    font-size: 13px;
    font-weight: bold;
}

.recommendation-card p {
    color: #aabdaf;
    font-size: 13px;
    line-height: 1.7;
    margin: 8px 0;
}

.recommendation-card strong {
    color: #e4f5e9;
}

.recommendation-card .progress {
    margin: 10px 0 14px;
}

.recommendation-card .progress-fill {
    width: 0;
}

/* EMPTY STATE */

.empty {
    text-align: center;
    padding: 45px 20px;
    color: #91a698;
}

.empty .symbol {
    font-size: 42px;
    margin-bottom: 15px;
}

.footer {
    color: #718678;
    text-align: center;
    font-size: 12px;
    padding: 25px;
    border-top: 1px solid #1c3826;
}

@media(max-width: 850px) {
    .sidebar {
        width: 75px;
        padding: 20px 8px;
    }

    .logo {
        font-size: 0;
        margin: 10px auto 35px;
    }

    .logo:first-letter {
        font-size: 24px;
    }

    .menu-title,
    .nav-text,
    .sidebar-bottom {
        display: none;
    }

    .nav-btn {
        text-align: center;
        padding: 13px 4px;
    }

    .nav-btn .ico {
        width: auto;
    }

    .main {
        margin-left: 75px;
    }

    .content {
        padding: 25px 17px;
    }

    .topbar {
        padding: 0 20px;
    }

    .stat-grid {
        grid-template-columns: 1fr;
    }
}

@media(max-width: 550px) {
    .grid {
        grid-template-columns: 1fr;
    }

    .score-layout {
        justify-content: center;
        text-align: center;
    }

    .heading {
        font-size: 23px;
    }
}

@media print {
    body {
        background: white;
        color: black;
    }

    .sidebar, .topbar, .footer, .no-print {
        display: none !important;
    }

    .main {
        margin: 0;
    }

    .content {
        padding: 10px;
    }

    .page {
        display: none !important;
    }

    #reportPage {
        display: block !important;
    }

    .card, .stat-card, .welcome {
        background: white;
        color: black;
        border: 1px solid #aaa;
        box-shadow: none;
        break-inside: avoid;
    }

    .card h3, .heading span, .stat-card h2 {
        color: #087b35;
    }

    .card p, .result-list li, .stat-card small {
        color: #222;
    }
}

</style>
</head>

<body>

<!-- SIDEBAR -->

<aside class="sidebar">

    <div class="logo">Resume<span>IQ.</span></div>

    <div class="menu-title">MAIN MENU</div>

    <button class="nav-btn active" data-page="overviewPage">
        <span class="ico">⌂</span><span class="nav-text">Overview</span>
    </button>

    <button class="nav-btn" data-page="uploadPage">
        <span class="ico">▤</span><span class="nav-text">Upload Resume</span>
    </button>

    <button class="nav-btn" data-page="skillsPage">
        <span class="ico">✓</span><span class="nav-text">Skills Match</span>
    </button>

    <button class="nav-btn" data-page="completePage">
        <span class="ico">▦</span><span class="nav-text">Completeness</span>
    </button>

    <button class="nav-btn" data-page="suggestPage">
        <span class="ico">✧</span><span class="nav-text">Suggestions</span>
    </button>

    <button class="nav-btn" data-page="jobsPage">
        <span class="ico">✧</span><span class="nav-text">Job Recommendations</span>
    </button>

    <button class="nav-btn" data-page="reportPage">
        <span class="ico">↓</span><span class="nav-text">Download Report</span>
    </button>

</aside>

<!-- MAIN CONTENT -->

<div class="main">

    <header class="topbar">
        <small id="pageLabel">Dashboard / Overview</small>
        <div class="avatar">D</div>
    </header>

    <div class="content">

        <!-- OVERVIEW PAGE -->

        <section class="page active" id="overviewPage">

            <h1 class="heading">Welcome to <span>ResumeIQ.</span></h1>

            <p class="description">
                Your personal resume evaluation dashboard.
                Understand your strengths and improve your career profile.
            </p>

            <div class="welcome">
                <h2>Your Resume, <span>Your Future.</span></h2>
                <p>
                    Evaluate your resume against your desired job role
                    and discover areas where you can improve.
                </p>

                <button class="btn no-print"
                    onclick="navigate('uploadPage')">
                    + Upload Your Resume
                </button>
            </div>

            <div id="overviewEmpty" class="card empty">
                <div class="symbol">📄</div>
                <h3>No Evaluation Yet</h3>
                <p>Upload your resume to see your evaluation results here.</p>
            </div>

            <div id="overviewResults" style="display:none">

                <div class="stat-grid">

                    <div class="stat-card">
                        <small>Overall Resume Score</small>
                        <h2 id="overviewScore">0/100</h2>
                    </div>

                    <div class="stat-card">
                        <small>Job Role Match</small>
                        <h2 id="overviewMatch">0%</h2>
                    </div>

                    <div class="stat-card">
                        <small>Resume Completeness</small>
                        <h2 id="overviewComplete">0%</h2>
                    </div>

                </div>

                <div class="card">
                    <h3>Evaluation Summary</h3>

                    <div class="score-layout">

                        <div class="score-circle">
                            <strong id="circleScore">0</strong>
                            <small>OUT OF 100</small>
                        </div>

                        <div class="score-info">
                            <h2 id="grade">Evaluation</h2>
                            <p id="overviewRole"></p>
                            <p id="overviewSkills"></p>
                            <p id="overviewFilename"></p>
                        </div>

                    </div>
                </div>

                <div class="grid">

                    <div class="card">
                        <h3>✓ Strengths</h3>
                        <ul class="result-list" id="overviewStrengths"></ul>
                    </div>

                    <div class="card">
                        <h3>! Areas to Improve</h3>
                        <ul class="result-list" id="overviewImprovements"></ul>
                    </div>

                </div>

            </div>

        </section>

        <!-- UPLOAD PAGE -->

        <section class="page" id="uploadPage">

            <h1 class="heading">Upload Your <span>Resume</span></h1>

            <p class="description">
                Upload your PDF resume and select your target job role.
            </p>

            <div class="card">

                <h3>Resume Evaluation</h3>

                <p>
                    Select a job role to check the relevant skills
                    in your resume.
                </p>

                <label>Select Target Job Role</label>

                <select id="role">
                    <option>Java Developer</option>
                    <option>Python Developer</option>
                    <option>Web Developer</option>
                    <option>Data Analyst</option>
                </select>

                <label>Upload PDF Resume</label>

                <label class="upload-box" for="resume">
                    <div class="symbol">📄</div>
                    <strong>Click here to upload your resume</strong>
                    <p>PDF format only | Maximum 8 MB</p>
                    <div class="file-name" id="filename">
                        No file selected
                    </div>
                </label>

                <input type="file" id="resume" accept=".pdf,application/pdf">

                <button class="btn" id="evaluateBtn"
                    onclick="evaluateResume()">
                    ✦ Evaluate My Resume
                </button>

                <p class="error" id="error"></p>

            </div>

        </section>

        <!-- SKILLS PAGE -->

        <section class="page" id="skillsPage">

            <h1 class="heading">Skills <span>Analysis</span></h1>

            <p class="description">
                Check how your technical skills match your selected job role.
            </p>

            <div id="skillsEmpty" class="card empty">
                <div class="symbol">🎯</div>
                <h3>Skills Analysis Not Available</h3>
                <p>Upload a resume first to view your skills analysis.</p>
            </div>

            <div id="skillsResults" style="display:none">

                <div class="stat-grid">

                    <div class="stat-card">
                        <small>Matched Skills</small>
                        <h2 id="skillCount">0</h2>
                    </div>

                    <div class="stat-card">
                        <small>Missing Skills</small>
                        <h2 id="missingCount">0</h2>
                    </div>

                    <div class="stat-card">
                        <small>Job Match</small>
                        <h2 id="skillPercentage">0%</h2>
                    </div>

                </div>

                <div class="card">
                    <h3>✓ Matched Skills</h3>
                    <p>Skills found in your resume.</p>
                    <div id="matchedTags"></div>
                </div>

                <div class="card">
                    <h3>! Missing Skills</h3>
                    <p>Skills not detected for your selected role.</p>
                    <div id="missingTags"></div>
                </div>

            </div>

        </section>

        <!-- COMPLETENESS PAGE -->

        <section class="page" id="completePage">

            <h1 class="heading">Resume <span>Completeness</span></h1>

            <p class="description">
                Check whether important sections are included in your resume.
            </p>

            <div id="completeEmpty" class="card empty">
                <div class="symbol">📋</div>
                <h3>No Completeness Report</h3>
                <p>Upload a resume to check its important sections.</p>
            </div>

            <div id="completeResults" style="display:none">

                <div class="card">
                    <h3>Overall Completeness</h3>
                    <h2 style="color:#65ff91;font-size:35px"
                        id="completeNumber">0%</h2>

                    <div class="progress">
                        <div class="progress-fill" id="completeBar"></div>
                    </div>

                    <ul class="result-list" id="completeList"></ul>
                </div>

            </div>

        </section>

        <!-- SUGGESTIONS PAGE -->

        <section class="page" id="suggestPage">

            <h1 class="heading">Improvement <span>Suggestions</span></h1>

            <p class="description">
                Small improvements can make your resume stronger.
            </p>

            <div id="suggestEmpty" class="card empty">
                <div class="symbol">✧</div>
                <h3>No Suggestions Yet</h3>
                <p>Complete a resume evaluation to receive suggestions.</p>
            </div>

            <div id="suggestResults" style="display:none">

                <div class="card">
                    <h3>✧ Recommended Improvements</h3>
                    <ul class="result-list" id="suggestList"></ul>
                </div>

                <div class="card">
                    <h3>Remember</h3>
                    <p>
                        Keep your resume updated with relevant skills,
                        academic projects, certifications and achievements.
                        Only include information that is accurate.
                    </p>
                </div>

            </div>

        </section>

        <!-- JOB RECOMMENDATIONS PAGE -->

        <section class="page" id="jobsPage">

            <h1 class="heading">Career <span>Recommendations</span></h1>

            <p class="description">
                Discover job roles that best match the skills and experience
                detected in your uploaded resume.
            </p>

            <div id="jobsEmpty" class="card empty">
                <div class="symbol">🧭</div>
                <h3>No Job Recommendations Yet</h3>
                <p>Upload and evaluate a resume to discover suitable career paths.</p>
            </div>

            <div id="jobsResults" style="display:none">
                <div class="card">
                    <h3>Your Best-Fit Career Matches</h3>
                    <p>
                        These roles are ranked by the percentage of their listed
                        skills found in your resume. Review the missing skills
                        before choosing a career path.
                    </p>
                </div>
                <div id="jobRecommendationList"></div>
                <div class="card">
                    <h3>How to use these recommendations</h3>
                    <p>
                        Start with the highest match, compare the missing skills,
                        and build small projects or complete relevant training.
                        A match score is an indication of keyword overlap, not a
                        guarantee of job eligibility or employment.
                    </p>
                </div>
            </div>

        </section>

        <!-- REPORT PAGE -->

        <section class="page" id="reportPage">

            <h1 class="heading">Evaluation <span>Report</span></h1>

            <p class="description">
                Your complete resume evaluation summary.
            </p>

            <div id="reportEmpty" class="card empty no-print">
                <div class="symbol">📑</div>
                <h3>Report Not Ready</h3>
                <p>Upload and evaluate a resume to generate your report.</p>
            </div>

            <div id="reportResults" style="display:none">

                <div class="card">
                    <h3>ResumeIQ Evaluation Report</h3>

                    <p id="reportFilename"></p>
                    <p id="reportRole"></p>

                    <hr style="border-color:#34543c;margin:20px 0">

                    <div class="stat-grid">

                        <div class="stat-card">
                            <small>Resume Score</small>
                            <h2 id="reportScore">0</h2>
                        </div>

                        <div class="stat-card">
                            <small>Job Match</small>
                            <h2 id="reportMatch">0%</h2>
                        </div>

                        <div class="stat-card">
                            <small>Completeness</small>
                            <h2 id="reportComplete">0%</h2>
                        </div>

                    </div>

                    <h3>Suggested Job Roles</h3>
                    <ul class="result-list" id="reportJobRecommendations"></ul>

                    <br>

                    <h3>Strengths</h3>
                    <ul class="result-list" id="reportStrengths"></ul>

                    <br>

                    <h3>Missing Skills</h3>
                    <ul class="result-list" id="reportMissing"></ul>

                    <br>

                    <h3>Completeness</h3>
                    <ul class="result-list" id="reportChecklist"></ul>

                    <br>

                    <h3>Suggestions</h3>
                    <ul class="result-list" id="reportSuggestions"></ul>

                </div>

                <button class="btn no-print" onclick="window.print()">
                    ↓ Download / Save Report as PDF
                </button>

            </div>

        </section>

    </div>


</div>

<script>

// NAVIGATION

function navigate(pageId) {

    document.querySelectorAll(".page").forEach(page => {
        page.classList.remove("active");
    });

    document.getElementById(pageId).classList.add("active");

    document.querySelectorAll(".nav-btn").forEach(button => {
        button.classList.toggle(
            "active",
            button.dataset.page === pageId
        );
    });

    const labels = {
        overviewPage: "Dashboard / Overview",
        uploadPage: "Dashboard / Upload Resume",
        skillsPage: "Dashboard / Skills Match",
        completePage: "Dashboard / Completeness",
        suggestPage: "Dashboard / Suggestions",
        jobsPage: "Dashboard / Job Recommendations",
        reportPage: "Dashboard / Download Report"
    };

    document.getElementById("pageLabel").textContent = labels[pageId];

    window.scrollTo({top: 0, behavior: "smooth"});
}

document.querySelectorAll(".nav-btn").forEach(button => {
    button.addEventListener("click", () => {
        navigate(button.dataset.page);
    });
});

// RESUME FILE

const fileInput = document.getElementById("resume");

fileInput.addEventListener("change", function() {

    const file = this.files[0];

    document.getElementById("filename").textContent =
        file ? file.name : "No file selected";

    document.getElementById("error").textContent = "";
});

// DISPLAY LIST

function showList(id, items) {

    const list = document.getElementById(id);
    list.replaceChildren();

    items.forEach(item => {

        const li = document.createElement("li");
        li.textContent = item;
        list.appendChild(li);

    });
}

// DISPLAY SKILL TAGS

function showTags(id, items, className, emptyText) {

    const container = document.getElementById(id);
    container.replaceChildren();

    if (items.length === 0) {
        const message = document.createElement("p");
        message.textContent = emptyText;
        container.appendChild(message);
        return;
    }

    items.forEach(item => {

        const span = document.createElement("span");
        span.className = "tag " + className;
        span.textContent = item;

        container.appendChild(span);

    });
}

// DISPLAY AUTOMATIC JOB RECOMMENDATIONS

function showRecommendations(recommendations) {
    const container = document.getElementById("jobRecommendationList");
    container.replaceChildren();

    recommendations.forEach((job, index) => {
        const card = document.createElement("div");
        card.className = "recommendation-card";

        const top = document.createElement("div");
        top.className = "recommendation-top";

        const title = document.createElement("h3");
        title.textContent = (index === 0 ? "★ " : "") + (index + 1) + ". " + job.role;

        const pill = document.createElement("span");
        pill.className = "match-pill";
        pill.textContent = job.match + "% skill match";

        top.append(title, pill);

        const progress = document.createElement("div");
        progress.className = "progress";
        const fill = document.createElement("div");
        fill.className = "progress-fill";
        fill.style.width = job.match + "%";
        progress.appendChild(fill);

        const matched = document.createElement("p");
        matched.textContent = "Matching skills: " +
            (job.matchedSkills.length ? job.matchedSkills.join(", ") : "No listed skills detected yet.");

        const missing = document.createElement("p");
        missing.textContent = "Skills to develop: " +
            (job.missingSkills.length ? job.missingSkills.join(", ") : "All listed skills detected.");

        const next = document.createElement("p");
        next.textContent = "Suggested next steps: " +
            (job.nextSteps.length ? job.nextSteps.join(", ") : "Build an advanced project in this area.");

        card.append(top, progress, matched, missing, next);
        container.appendChild(card);
    });
}

// EVALUATE RESUME

async function evaluateResume() {

    const file = fileInput.files[0];
    const role = document.getElementById("role").value;
    const button = document.getElementById("evaluateBtn");
    const error = document.getElementById("error");

    error.textContent = "";

    if (!file) {
        error.textContent = "Please upload your PDF resume.";
        return;
    }

    if (!file.name.toLowerCase().endsWith(".pdf")) {
        error.textContent = "Please upload a PDF file.";
        return;
    }

    if (file.size > 8 * 1024 * 1024) {
        error.textContent = "File must be smaller than 8 MB.";
        return;
    }

    button.disabled = true;
    button.textContent = "Analyzing Resume...";

    try {

        const response = await fetch(
            "/evaluate?role=" + encodeURIComponent(role),
            {
                method: "POST",
                headers: {
                    "X-File-Name": encodeURIComponent(file.name)
                },
                body: file
            }
        );

        const data = await response.json();

        if (!response.ok) {
            throw new Error(data.error || "Evaluation failed.");
        }

        displayResults(data);

        navigate("overviewPage");

    } catch (e) {

        error.textContent = e.message;

    } finally {

        button.disabled = false;
        button.textContent = "✦ Evaluate My Resume";

    }
}

// SHOW RESULTS IN ALL SECTIONS

function displayResults(data) {

    // OVERVIEW

    document.getElementById("overviewEmpty").style.display = "none";
    document.getElementById("overviewResults").style.display = "block";

    document.getElementById("overviewScore").textContent =
        data.score + "/100";

    document.getElementById("overviewMatch").textContent =
        data.match + "%";

    document.getElementById("overviewComplete").textContent =
        data.complete + "%";

    document.getElementById("circleScore").textContent = data.score;
    document.getElementById("grade").textContent = data.grade;

    document.getElementById("overviewRole").textContent =
        "Selected role: " + data.role;

    document.getElementById("overviewSkills").textContent =
        "Matched skills: " + data.matched + " / " + data.total;

    document.getElementById("overviewFilename").textContent =
        "Resume: " + data.filename;

    showList("overviewStrengths", data.strengths);
    showList("overviewImprovements", data.suggestions);

    // SKILLS

    document.getElementById("skillsEmpty").style.display = "none";
    document.getElementById("skillsResults").style.display = "block";

    document.getElementById("skillCount").textContent = data.matched;
    document.getElementById("missingCount").textContent =
        data.missingCount;

    document.getElementById("skillPercentage").textContent =
        data.match + "%";

    showTags(
        "matchedTags",
        data.matchedSkills,
        "good",
        "No matching skills detected."
    );

    showTags(
        "missingTags",
        data.missingSkills,
        "bad",
        "All selected role skills were detected."
    );

    // COMPLETENESS

    document.getElementById("completeEmpty").style.display = "none";
    document.getElementById("completeResults").style.display = "block";

    document.getElementById("completeNumber").textContent =
        data.complete + "%";

    document.getElementById("completeBar").style.width =
        data.complete + "%";

    showList("completeList", data.completeness);

    // SUGGESTIONS

    document.getElementById("suggestEmpty").style.display = "none";
    document.getElementById("suggestResults").style.display = "block";

    showList("suggestList", data.suggestions);

    // AUTOMATIC JOB RECOMMENDATIONS

    document.getElementById("jobsEmpty").style.display = "none";
    document.getElementById("jobsResults").style.display = "block";
    showRecommendations(data.jobRecommendations || []);

    // REPORT

    document.getElementById("reportEmpty").style.display = "none";
    document.getElementById("reportResults").style.display = "block";

    document.getElementById("reportFilename").textContent =
        "Resume: " + data.filename;

    document.getElementById("reportRole").textContent =
        "Target Role: " + data.role;

    document.getElementById("reportScore").textContent =
        data.score + "/100";

    document.getElementById("reportMatch").textContent =
        data.match + "%";

    document.getElementById("reportComplete").textContent =
        data.complete + "%";

    showList("reportJobRecommendations",
        (data.jobRecommendations || []).map(job =>
            job.role + " — " + job.match + "% match | Skills found: " +
            (job.matchedSkills.length ? job.matchedSkills.join(", ") : "none") +
            " | Skills to develop: " +
            (job.missingSkills.length ? job.missingSkills.join(", ") : "none")
        )
    );

    showList("reportStrengths", data.strengths);
    showList("reportMissing", data.missingSkills);
    showList("reportChecklist", data.completeness);
    showList("reportSuggestions", data.suggestions);
}

</script>

</body>
</html>
""";

        ARE3.send(exchange, 200, html, "text/html; charset=UTF-8");
    }

}
