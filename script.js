const gradeForm = document.getElementById("gradeForm");
const resultSection = document.getElementById("result");

gradeForm.addEventListener("submit", function (event) {
  event.preventDefault();

  const name = document.getElementById("studentName").value.trim();
  const registerNumber = document.getElementById("registerNumber").value.trim();
  const marks = [
    Number(document.getElementById("mark1").value),
    Number(document.getElementById("mark2").value),
    Number(document.getElementById("mark3").value)
  ];

  if (!name || !registerNumber) {
    alert("Please enter the student name and register number.");
    return;
  }

  if (marks.some(mark => !Number.isFinite(mark) || mark < 0 || mark > 100)) {
    alert("Each subject mark must be between 0 and 100.");
    return;
  }

  const total = marks.reduce((sum, mark) => sum + mark, 0);
  const percentage = total / 3;

  // Grade bands use total marks out of 300.
  // Example: 85 + 90 + 80 = 255, which gives Grade B.
  let grade;
  if (total >= 270) {
    grade = "A";
  } else if (total >= 240) {
    grade = "B";
  } else if (total >= 210) {
    grade = "C";
  } else if (total >= 180) {
    grade = "D";
  } else {
    grade = "F";
  }

  document.getElementById("studentOutput").textContent =
    `Student: ${name} · Register No.: ${registerNumber}`;
  document.getElementById("totalOutput").textContent = `${total} / 300`;
  document.getElementById("percentageOutput").textContent = `${percentage.toFixed(2)}%`;
  document.getElementById("gradeOutput").textContent = grade;
  document.getElementById("statusOutput").textContent =
    percentage >= 35 ? "Status: Pass" : "Status: Fail";

  resultSection.hidden = false;
});

gradeForm.addEventListener("reset", function () {
  resultSection.hidden = true;
});
