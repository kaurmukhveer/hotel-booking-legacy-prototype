document.addEventListener('DOMContentLoaded', function() {
    const form = document.getElementById('registrationForm');

    form.addEventListener('submit', function(event) {
        event.preventDefault(); // Prevent form submission

        // Validate form fields
        const fullName = form.fullName.value.trim();
        const address = form.address.value.trim();
        const ssn = form.ssn.value.trim();
        const role = form.role.value;

        let isValid = true;
        let errorMessage = '';

        if (!fullName) {
            errorMessage += 'Please enter employee\'s full name.\n';
            isValid = false;
        }

        if (!address) {
            errorMessage += 'Please enter employee\'s address.\n';
            isValid = false;
        }

        if (!ssn) {
            errorMessage += 'Please enter employee\'s SSN/SIN.\n';
            isValid = false;
        }

        if (!role) {
            errorMessage += 'Please select employee\'s role/position.\n';
            isValid = false;
        }

        if (!isValid) {
            alert(errorMessage);
            return;
        }

        // If form is valid, submit it
        // You can implement AJAX request to submit the form data to the backend here
        // Example: sendFormData(fullName, address, ssn, role);
        console.log('Form submitted successfully!');
    });
});
