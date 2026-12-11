// Community Water Quality Portal JavaScript

document.addEventListener("DOMContentLoaded", function () {

    console.log("Water Quality Portal Loaded Successfully!");

    // Report Water Issue button
    const reportButton = document.querySelector(".btn");

    if (reportButton) {
        reportButton.addEventListener("click", function () {
            console.log("User clicked Report Water Issue");
        });
    }

    // Navigation active link
    const navLinks = document.querySelectorAll("nav a");

    navLinks.forEach(function (link) {
        link.addEventListener("click", function () {
            console.log("Navigating to: " + link.textContent);
        });
    });

    // Welcome message
    console.log("Welcome to Community Water Quality Reporting and Awareness Portal!");

});