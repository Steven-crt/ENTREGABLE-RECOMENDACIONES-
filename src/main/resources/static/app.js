function getRecommendations() {
    const userId = document.getElementById('userId').value;
    fetch('/api/recommend/' + userId)
        .then(res => res.json())
        .then(data => {
            const list = document.getElementById('recommendations');
            list.innerHTML = '';
            data.forEach(movie => {
                const li = document.createElement('li');
                li.textContent = movie.title + ' (' + movie.genre + ', ' + movie.year + ') [Rating: ' + movie.rating + ']';
                list.appendChild(li);
            });
        })
        .catch(err => {
            console.error(err);
            alert('Error al obtener recomendaciones');
        });
}
