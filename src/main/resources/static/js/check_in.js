document.addEventListener('DOMContentLoaded', function() {
    const checkInForm = document.getElementById('checkInForm');

    checkInForm.addEventListener('submit', function(event) {
        event.preventDefault(); // Prevent form submission
        
        // Fetch form data
        const customerName = checkInForm.customerName.value;
        const roomId = checkInForm.roomId.value;

        // Here, you would typically send a request to the backend API
        // to process the check-in and handle any necessary operations
        
        // For demonstration purposes, log the form data
        console.log('Customer Name:', customerName);
        console.log('Room ID:', roomId);

        // Optionally, you can redirect the user to a confirmation page
        // window.location.href = 'check_in_confirmation.html';
    });
});
