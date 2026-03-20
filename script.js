document.getElementById('registrationForm').addEventListener('submit', function(e) {
    e.preventDefault();
    
    // Getting values
    const name = document.getElementById('name').value.trim();
    const email = document.getElementById('email').value.trim();
    const mobile = document.getElementById('mobile').value.trim();
    const course = document.getElementById('course').value;
    const gender = document.querySelector('input[name="gender"]:checked');
    const feedback = document.getElementById('feedback').value.trim();
    const errorArea = document.getElementById('errorArea');

    // Sub Task 3 Validation Rules
    
    // 1. Student Name should not be empty
    if (name === "") {
        showError("Student Name is required.");
        return;
    }

    // 2. Email should be in proper format
    const emailReg = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailReg.test(email)) {
        showError("Please enter a valid Email Address.");
        return;
    }

    // 3. Mobile Number validation (Digits only)
    const mobileReg = /^\d+$/;
    if (!mobileReg.test(mobile) || mobile.length < 10) {
        showError("Mobile Number must be valid digits (10+ characters).");
        return;
    }

    // 4. Department should be selected
    if (course === "") {
        showError("Please select your Department.");
        return;
    }

    // 5. Gender selection check
    if (!gender) {
        showError("Please select a Gender.");
        return;
    }

    // 6. Feedback length (Minimum 10 words)
    const words = feedback.split(/\s+/).filter(word => word.length > 0);
    if (feedback === "" || words.length < 10) {
        showError("Feedback must be at least 10 words long. Currently: " + words.length);
        return;
    }

    // Successful Submission
    errorArea.innerText = "";
    document.getElementById('userDisplay').innerText = name;
    document.getElementById('successModal').style.display = 'flex';
});

function showError(msg) {
    const errorArea = document.getElementById('errorArea');
    errorArea.innerText = "❌ " + msg;
}

function closeModal() {
    document.getElementById('successModal').style.display = 'none';
    document.getElementById('registrationForm').reset();
}

// Ensure error message clears on reset button click
document.getElementById('registrationForm').addEventListener('reset', function() {
    document.getElementById('errorArea').innerText = "";
});