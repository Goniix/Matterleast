const messageBarForm = document.querySelector('#message-bar-container');
messageBarForm.addEventListener('submit', (event) => {
    event.preventDefault();
    const message = messageBarForm.querySelector('#text-input');
    if(message.value.length > 0) {
        messageBarForm.submit();
    }
    messageBarForm.reset();
})