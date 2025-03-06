const messageBarForm = document.querySelector('#message-bar-container');
messageBarForm.addEventListener('submit', (event) => {
    event.preventDefault();
    const message = messageBarForm.querySelector('#text-input');
    if (message.value.length > 0) {
        messageBarForm.submit();
    }
    messageBarForm.reset();
})

const viewSwitch = document.querySelector('#view-switch');
viewSwitch.addEventListener('click', (event) => {
    event.preventDefault();
    const viewGroups = document.querySelector('#view-groups');
    const viewFriends = document.querySelector('#view-friends');
    if (viewSwitch.classList.contains('left')) {
        switchViewToFriends(viewGroups, viewFriends)
    } else if (viewSwitch.classList.contains('right')) {
        switchViewToGroup(viewGroups, viewFriends)
    }

})

function switchViewToGroup(viewGroups,viewFriends) {
    viewSwitch.classList.replace('right','left');
    viewFriends.classList.add('d-none');
    viewGroups.classList.remove('d-none');
    console.log("switchViewToGroup");
}

function switchViewToFriends(viewGroups,viewFriends) {
    viewSwitch.classList.replace('left','right');
    viewGroups.classList.add('d-none');
    viewFriends.classList.remove('d-none');
    console.log("switchViewToFriends");
}

window.addEventListener("load", (event) => {
    let params = new URLSearchParams(document.location.search);
    if(params.get("select-view") === "friend"){
        const viewGroups = document.querySelector('#view-groups');
        const viewFriends = document.querySelector('#view-friends');
        switchViewToFriends(viewGroups, viewFriends);
    }
});

const groupModalIndex = document.querySelector("#groupModalIndex");
const newGroupButton = document.querySelector("#newGroupButton");
newGroupButton.addEventListener("click", e=> {
    groupModalIndex.value = "-1";
})

const editGroupButton = document.querySelector("#editGroupButton");
editGroupButton.addEventListener("click",e =>{
    const params = new URLSearchParams(document.location.search);
    groupModalIndex.value = params.get();
})
