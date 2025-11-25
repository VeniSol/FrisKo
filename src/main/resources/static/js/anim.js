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
