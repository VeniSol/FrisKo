window.addEventListener("scroll", () => {
    const nav = document.querySelector("nav");
    const logo = document.querySelector(".nav__logo .logo");
    const links = document.querySelectorAll(".nav__links a");
    const ko = document.querySelector(".nav__logo .logo span");
    const stt = document.querySelector(".stt");

    if (window.scrollY > 50) {
        nav.style.background = "#ffe9d7b3";
        nav.style.boxShadow = "0 2px 10px rgba(0, 0, 0, 0.2)";
        logo.style.color = "black";
        links.forEach((link) => {
            link.style.color = "black";
            link.addEventListener("mouseover", () => {
                link.style.color = "#964323";
            });
            link.addEventListener('mouseout', () => {
                link.style.color = 'black';
            });
        });
        ko.style.color = "#964323";
        if (stt) stt.style.opacity = "1";
    } else {
        nav.style.background = "rgba(0, 0, 0, 0.7)";
        nav.style.boxShadow = "0 2px 5px rgba(0, 0, 0, 0.3)";
        logo.style.color = "white";
        links.forEach((link) => {
            link.style.color = "white";
            link.addEventListener("mouseover", () => {
                link.style.color = "#f3c29b";
            });
            link.addEventListener('mouseout', () => {
                link.style.color = 'white';
            });
        });
        ko.style.color = "#f3c29b";
        if (stt) stt.style.opacity = "0";
    }
});