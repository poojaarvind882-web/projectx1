// Quiz Questions Array
const quizQuestions = [
  {
    question: "What is the capital of India?",
    answer: "new delhi"
  },
  {
    question: "Which language is used for web development?",
    answer: "javascript"
  },
  {
    question: "What does HTML stand for?",
    answer: "hypertext markup language"
  },
  {
    question: "Which symbol is used for comments in JavaScript?",
    answer: "//"
  },
  {
    question: "What keyword is used to declare a variable in JavaScript?",
    answer: "let"
  }
];

// Function to Run the Quiz
function runQuiz() {
  let score = 0;

  for (let i = 0; i < quizQuestions.length; i++) {
    let userAnswer = prompt(
      "Question " + (i + 1) + ":\n" + quizQuestions[i].question
    );

    // Handle cancel button
    if (userAnswer === null) {
      alert("Quiz cancelled.");
      return;
    }

    // Normalize input
    userAnswer = userAnswer.toLowerCase().trim();

    // Check the answer
    if (userAnswer === quizQuestions[i].answer) {
      alert("✅ Correct!");
      score++;
    } else {
      alert(
        "❌ Wrong!\nCorrect Answer: " + quizQuestions[i].answer
      );
    }
  }

  // Display Final Score
  alert(
    "Quiz Completed!\nYour Score: " +
      score +
      " out of " +
      quizQuestions.length
  );
}

// Run the Quiz
runQuiz();
