document.addEventListener('DOMContentLoaded', function() {
    const hotelManagementForm = document.getElementById('hotelManagementForm');

    hotelManagementForm.addEventListener('submit', function(event) {
        event.preventDefault(); // Prevent form submission
        
        // Fetch form data
        const hotelName = hotelManagementForm.hotelName.value;
        const hotelCategory = hotelManagementForm.hotelCategory.value;
        const numberOfRooms = hotelManagementForm.numberOfRooms.value;
        const hotelAddress = hotelManagementForm.hotelAddress.value;
        const contactEmail = hotelManagementForm.contactEmail.value;
        const contactPhoneNumber = hotelManagementForm.contactPhoneNumber.value;

        // Here, you would typically send a request to the backend API
        // to process the hotel management data and handle any necessary operations
        
        // For demonstration purposes, log the form data
        console.log('Hotel Name:', hotelName);
        console.log('Hotel Category:', hotelCategory);
        console.log('Number of Rooms:', numberOfRooms);
        console.log('Hotel Address:', hotelAddress);
        console.log('Contact Email:', contactEmail);
        console.log('Contact Phone Number:', contactPhoneNumber);

        // Optionally, you can display a success message or redirect the user
        // window.location.href = 'success.html';
    });
});
