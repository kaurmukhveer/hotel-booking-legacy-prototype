document.addEventListener('DOMContentLoaded', function() {
    const searchForm = document.getElementById('searchForm');
    const searchResults = document.getElementById('searchResults');
    const resultsList = document.getElementById('resultsList');

    searchForm.addEventListener('submit', function(event) {
        event.preventDefault(); // Prevent form submission

        // Fetch form data
        const checkInDate = searchForm.checkInDate.value;
        const checkOutDate = searchForm.checkOutDate.value;
        const roomType = searchForm.roomType.value;
        const amenities = searchForm.amenities.value.split(',');

        // Here, you would send a request to the backend API
        // to fetch available rooms based on the customer's criteria
        // and display the search results to the customer
        // For demonstration purposes, let's assume we have some mock data
        const mockResults = [
            { id: 1, roomNumber: '101', price: '$100', amenities: ['Wi-Fi', 'TV'] },
            { id: 2, roomNumber: '102', price: '$120', amenities: ['Wi-Fi', 'TV', 'Mini Fridge'] },
            // Add more mock results as needed
        ];

        // Clear previous search results
        resultsList.innerHTML = '';

        // Display search results
        mockResults.forEach(result => {
            const listItem = document.createElement('li');
            listItem.textContent = `Room ${result.roomNumber} - Price: ${result.price} - Amenities: ${result.amenities.join(', ')}`;
            resultsList.appendChild(listItem);
        });

        // Show the search results section
        searchResults.classList.remove('hidden');
    });
});
