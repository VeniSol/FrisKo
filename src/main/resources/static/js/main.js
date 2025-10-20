const menuBtn = document.getElementById("menu-btn");
const navLinks = document.getElementById("nav-links");
const menuBtnIcon = menuBtn.querySelector("i");

menuBtn.addEventListener("click", (e) => {
    navLinks.classList.toggle("open");

    const isOpen = navLinks.classList.contains("open");
    menuBtnIcon.setAttribute(
        "class",
        isOpen ? "ri-close-line" : "ri-menu-3-line"
    );
});

navLinks.addEventListener("click", (e) => {
    navLinks.classList.remove("open");
    menuBtnIcon.setAttribute("class", "ri-menu-3-line");
});

const scrollRevealOption = {
    distance: "50px",
    origin: "bottom",
    duration: 1000,
};

ScrollReveal().reveal(".header__image img", {
    duration: 1000,
});
ScrollReveal().reveal(".header__content h1", {
    ...scrollRevealOption,
    delay: 500,
});
ScrollReveal().reveal(".header__content .section__description", {
    ...scrollRevealOption,
    delay: 1000,
});
ScrollReveal().reveal(".header__btn", {
    ...scrollRevealOption,
    delay: 1500,
});
ScrollReveal().reveal(".header__content .socials", {
    ...scrollRevealOption,
    delay: 2000,
});

ScrollReveal().reveal(".popular__card", {
    ...scrollRevealOption,
    interval: 500,
});

ScrollReveal().reveal(".discover__card img", {
    ...scrollRevealOption,
    origin: "left",
});
ScrollReveal().reveal(".discover__card:nth-child(2) img", {
    ...scrollRevealOption,
    origin: "right",
});
ScrollReveal().reveal(".discover__card__content h4", {
    ...scrollRevealOption,
    delay: 500,
});
ScrollReveal().reveal(".discover__card__content .section__description", {
    ...scrollRevealOption,
    delay: 1000,
});
ScrollReveal().reveal(".discover__card__content h3", {
    ...scrollRevealOption,
    delay: 1500,
});
ScrollReveal().reveal(".discover__card__btn", {
    ...scrollRevealOption,
    delay: 2000,
});

ScrollReveal().reveal(".banner__content .section__header", {
    ...scrollRevealOption,
});
ScrollReveal().reveal(".banner__content .section__description", {
    ...scrollRevealOption,
    delay: 500,
});
ScrollReveal().reveal(".banner__card", {
    ...scrollRevealOption,
    delay: 1000,
    interval: 500,
});

ScrollReveal().reveal(".subscribe__content .section__header", {
    ...scrollRevealOption,
});
ScrollReveal().reveal(".subscribe__content .section__description", {
    ...scrollRevealOption,
    delay: 500,
});
ScrollReveal().reveal(".subscribe__content form", {
    ...scrollRevealOption,
    delay: 1000,
});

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
        stt.style.opacity = "1";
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
        stt.style.opacity = "0";
    }
});