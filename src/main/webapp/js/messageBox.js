document.addEventListener("DOMContentLoaded", (e) => {
    const messageContainer = document.querySelector("#messages-scroll-container");

    document.documentElement.style.scrollBehavior = 'auto';

    if(messageContainer != null) messageContainer.firstElementChild.scrollIntoView({ behavior: 'auto' });

    document.documentElement.style.scrollBehavior = '';
});

