// Small enhancements - the pages still work without JavaScript.
document.addEventListener('DOMContentLoaded', function () {

    // 1. Confirm before deleting a profile
    document.querySelectorAll('form[data-confirm]').forEach(function (f) {
        f.addEventListener('submit', function (e) {
            if (!window.confirm(f.getAttribute('data-confirm'))) {
                e.preventDefault();
            }
        });
    });

    // 2. Table / card view switch on viewProfiles.jsp
    var results = document.getElementById('results');
    if (results) {
        var buttons = document.querySelectorAll('.view-toggle button');
        var apply = function (mode) {
            results.classList.remove('js-table', 'js-cards');
            results.classList.add(mode === 'cards' ? 'js-cards' : 'js-table');
            buttons.forEach(function (b) {
                b.classList.toggle('on', b.getAttribute('data-view') === mode);
            });
            try { sessionStorage.setItem('profileView', mode); } catch (e) { /* ignore */ }
        };
        buttons.forEach(function (b) {
            b.addEventListener('click', function () { apply(b.getAttribute('data-view')); });
        });
        var saved = null;
        try { saved = sessionStorage.getItem('profileView'); } catch (e) { /* ignore */ }
        apply(saved === 'cards' ? 'cards' : 'table');
    }

    // 3. Live character counter for the self-introduction box
    var intro = document.getElementById('introduction');
    var counter = document.getElementById('introCount');
    if (intro && counter) {
        var update = function () { counter.textContent = intro.value.length + ' / 500'; };
        intro.addEventListener('input', update);
        update();
    }
});
