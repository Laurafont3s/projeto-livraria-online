document.addEventListener('DOMContentLoaded', (event) => {
    // Adiciona um listener de clique a todos os links de exclusão
    const deleteLinks = document.querySelectorAll('a[href*="/excluir/"]');
    
    deleteLinks.forEach(link => {
        link.addEventListener('click', function (e) {
            // Exibe um pop-up de confirmação antes de prosseguir com a exclusão
            if (!confirm('Tem certeza que deseja excluir este livro? Esta ação não pode ser desfeita.')) {
                e.preventDefault(); // Impede a navegação se o usuário clicar em "Cancelar"
            }
        });
    });
});
