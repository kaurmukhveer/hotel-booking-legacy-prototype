document.addEventListener('DOMContentLoaded', function() {
    const form = document.getElementById('registrationForm');

    form.addEventListener('submit', function(event) {
        event.preventDefault(); // Prevent form submission

        // Validate form fields
        const fullName = form.fullName.value.trim();
        const address = form.address.value.trim();
        const idType = form.idType.value;
        const registrationDate = form.registrationDate.value;

        let isValid = true;
        let errorMessage = '';

        if (!fullName) {
            errorMessage += 'Please enter your full name.\n';
            isValid = false;
        }

        if (!address) {
            errorMessage += 'Please enter your address.\n';
            isValid = false;
        }

        if (!idType) {
            errorMessage += 'Please select a type of ID.\n';
            isValid = false;
        }

        if (!registrationDate) {
            errorMessage += 'Please select a registration date.\n';
            isValid = false;
        }

        if (!isValid) {
            alert(errorMessage);
            return;
        }

        // If form is valid, submit it
        // You can implement AJAX request to submit the form data to the backend here
        // Example: sendFormData(fullName, address, idType, registrationDate);
        console.log('Form submitted successfully!');
    });
});
