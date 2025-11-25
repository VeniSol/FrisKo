const deliveryInput = document.getElementById('newAddress');
const suggestionsList = document.getElementById('suggestions');

deliveryInput.addEventListener('input', function () {
    const query = deliveryInput.value.trim();
    suggestionsList.classList.remove('show');
    suggestionsList.innerHTML = '';

    if (query.length > 2) {
        fetch(`https://geocode-maps.yandex.ru/1.x/?apikey=4bbc9384-4943-4f8b-97f5-dc98c46b4515&geocode=${encodeURIComponent(query)}&format=json`)
            .then(response => response.json())
            .then(data => {
                const suggestions = data.response.GeoObjectCollection.featureMember;

                if (suggestions && suggestions.length > 0) {
                    suggestions.forEach(item => {
                        const address = item.GeoObject.metaDataProperty.GeocoderMetaData.text;
                        const li = document.createElement('li');
                        li.textContent = address;
                        li.onclick = () => {
                            deliveryInput.value = address;
                            suggestionsList.classList.remove('show');
                            suggestionsList.innerHTML = '';
                        };
                        suggestionsList.appendChild(li);
                    });
                    suggestionsList.classList.add('show'); // Показываем
                }
            })
            .catch(error => {
                console.error('Ошибка:', error);
            });
    }
});

// Скрытие при клике вне
document.addEventListener('click', function (e) {
    if (!deliveryInput.contains(e.target) && !suggestionsList.contains(e.target)) {
        suggestionsList.classList.remove('show');
    }
});

deliveryInput.addEventListener('keydown', function (e) {
    if (e.key === 'Escape') {
        suggestionsList.classList.remove('show');
    }
});