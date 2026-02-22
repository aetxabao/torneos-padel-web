document.addEventListener("DOMContentLoaded", function() {
    const arbitro = document.getElementById("arbitro");
    const alias = document.getElementById("alias");
    const password = document.getElementById("password");

    function mostrarOcultarCampos() {
        if (arbitro.checked) {
            alias.style.visibility = "visible";
            password.style.visibility = "visible";
        } else {
            alias.style.visibility = "hidden";
            password.style.visibility = "hidden";
        }
    }

    // Ejecutar al cambiar la selección
    arbitro.addEventListener("change", mostrarOcultarCampos);

    // Ejecutar al cargar la página por si ya hay algo seleccionado
    mostrarOcultarCampos();
});
