document.addEventListener("DOMContentLoaded", function () {
    var header = document.querySelector(".practice-header");
    if (header) {
        header.addEventListener("click", function () {
            alert("Welcome to Practice Project!");
        });
    }
});
