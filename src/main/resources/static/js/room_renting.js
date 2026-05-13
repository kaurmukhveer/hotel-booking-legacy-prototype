document.addEventListener('DOMContentLoaded', function() {
    const roomRentingForm = document.getElementById('roomRentingForm');

    roomRentingForm.addEventListener('submit', function(event) {
        event.preventDefault(); // Prevent form submission
        
        // Fetch form data
        const customerName = roomRentingForm.customerName.value;
        const roomId = roomRentingForm.roomId.value;
        const paymentAmount = roomRentingForm.paymentAmount.value;

        // Here, you would typically send a request to the backend API
        // to process the room renting and handle any necessary operations
        
        // For demonstration purposes, log the form data
        console.log('Customer Name:', customerName);
        console.log('Room ID:', roomId);
        console.log('Payment Amount:', paymentAmount);

        // Optionally, you can redirect the user to a confirmation page
        // window.location.href = 'room_renting_confirmation.html';
    });
});
