// JavaScript is the BEHAVIOR of your site: loading, tabs, clicking.
// Lines starting with two slashes are comments.

// ===== EDIT YOUR CONTENT HERE =====

// Words typed out under your name. Keep the quotes and commas.
const roles = ["1st Year Student", "Web Design Learner", "Debugger"];

// Your projects. To add one, copy from { to }, and paste it below.
const projects = [
  {
    name: "Portfolio Website",
    summary: "The site you are looking at.",
    details: "Built with HTML, CSS and JavaScript.",
    link: "https://github.com/your-username"   // CHANGE ME
  },
  {
    name: "2D Array Sums",
    summary: "Java: row, column and diagonal totals.",
    details: "Reads 9 numbers into a 3x3 grid using nested loops.",
    link: "projects/twoDim.java"
  },
  {
    name: "3D Array Total",
    summary: "Java: counts and adds values in a 3D array.",
    details: "Takes 8 numbers across 2 layers, with a try-again option.",
    link: "projects/threeDim.java"
  },
  {
    name: "Grade Computation",
    summary: "Java: averages three grades.",
    details: "Uses methods to show the average, letter grade and pass or fail.",
    link: "projects/GradeComputation.java"
  },
  {
    name: "Recursion Samples",
    summary: "Java: methods that call themselves.",
    details: "Countdown, sum, product and Fibonacci examples.",
    link: "projects/JusRecursion.java"
  }
];

// How long the loading screen lasts. Bigger number = slower.
const loadingSpeed = 25; // milliseconds for each 1%

// ===== LOADING SCREEN =====
let percent = 0;
const loading = setInterval(function () {   // repeats again and again
  percent++;                                // add 1
  document.getElementById("loader-fill").style.width = percent + "%";
  document.getElementById("loader-text").textContent = "Starting up... " + percent + "%";

  if (percent >= 100) {
    clearInterval(loading);                 // stop repeating
    document.getElementById("loader").classList.add("hidden"); // fade out
  }
}, loadingSpeed);

// ===== TABS =====
const tabs = document.querySelectorAll(".tab");
const panels = document.querySelectorAll(".panel");

tabs.forEach(function (tab) {
  tab.addEventListener("click", function () {   // when a tab is clicked
    // switch everything off
    tabs.forEach(function (t) { t.classList.remove("active"); });
    panels.forEach(function (p) { p.classList.remove("active"); });
    // switch on the clicked tab and its section
    tab.classList.add("active");
    document.getElementById(tab.dataset.tab).classList.add("active");
  });
});

// ===== PROJECT CARDS =====
const list = document.getElementById("project-list");

projects.forEach(function (project) {   // do this for each project
  const box = document.createElement("div");
  box.className = "project";

  const card = document.createElement("button");
  card.className = "card";
  card.innerHTML =
    "<h3>" + project.name + "</h3>" +
    "<span>" + project.summary + "</span>" +
    "<span class='details'>" + project.details + "</span>";

  // clicking shows or hides the details
  card.addEventListener("click", function () {
    card.classList.toggle("open");
  });

  const link = document.createElement("a");
  link.className = "project-link";
  link.href = project.link;
  link.target = "_blank";   // opens in a new browser tab
  link.rel = "noopener";
  link.textContent = "View project →";

  box.append(card, link);
  list.appendChild(box);
});

// ===== TYPING ANIMATION =====
let roleIndex = 0;    // which word
let letterCount = 0;  // how many letters are showing
let deleting = false;

function type() {
  const word = roles[roleIndex];
  letterCount += deleting ? -1 : 1;
  document.getElementById("typing").textContent = word.slice(0, letterCount);

  let delay = deleting ? 50 : 100;
  if (!deleting && letterCount === word.length) {
    deleting = true;
    delay = 1500;                               // pause on the full word
  } else if (deleting && letterCount === 0) {
    deleting = false;
    roleIndex = (roleIndex + 1) % roles.length; // go to the next word
  }
  setTimeout(type, delay);                      // run again
}
type();

// ===== FOOTER YEAR (updates by itself) =====
document.getElementById("year").textContent = new Date().getFullYear();
