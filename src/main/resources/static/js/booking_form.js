document.addEventListener('DOMContentLoaded', function() {
    const bookingForm = document.getElementById('bookingForm');

    bookingForm.addEventListener('submit', function(event) {
        event.preventDefault(); // Prevent form submission
        
        // Fetch form data
        const customerName = bookingForm.customerName.value;
        const checkInDate = bookingForm.checkInDate.value;
        const checkOutDate = bookingForm.checkOutDate.value;
        const roomId = bookingForm.roomId.value;
        const paymentAmount = bookingForm.paymentAmount.value;

        // Here, you would typically send a request to the backend API
        // to process the booking and handle any necessary operations
        
        // For demonstration purposes, log the form data
        console.log('Customer Name:', customerName);
        console.log('Check-In Date:', checkInDate);
        console.log('Check-Out Date:', checkOutDate);
        console.log('Room ID:', roomId);
        console.log('Payment Amount:', paymentAmount);

        // Optionally, you can redirect the user to a confirmation page
        // window.location.href = 'booking_confirmation.html';
    });
});
