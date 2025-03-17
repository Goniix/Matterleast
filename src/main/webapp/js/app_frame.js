const messageBarForm = document.querySelector('#message-bar-container');
messageBarForm.addEventListener('submit', (event) => {
	event.preventDefault();
	const fileInput = messageBarForm.querySelector("#file-input");
	const message = messageBarForm.querySelector('#text-input');
	if (message.value.length > 0 || (fileInput.files && fileInput.files.length > 0)) {
		messageBarForm.submit();
	}
	const label = document.getElementById('file-button');
	label.classList.remove('has-file');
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

function switchViewToGroup(viewGroups, viewFriends) {
	viewSwitch.classList.replace('right', 'left');
	viewFriends.classList.add('d-none');
	viewGroups.classList.remove('d-none');
	console.log("switchViewToGroup");
}

function switchViewToFriends(viewGroups, viewFriends) {
	viewSwitch.classList.replace('left', 'right');
	viewGroups.classList.add('d-none');
	viewFriends.classList.remove('d-none');
	console.log("switchViewToFriends");
}

const iframe = document.querySelector('iframe');
setInterval(() => {
	try {
		// Reload the iframe (force bypass cache)
		iframe.src = iframe.src + "#";
		console.log('iframe reloaded');
	} catch (e) {
		console.error("Cross-origin iframe reload blocked.");
	}
}, 10000);

document.querySelector('#file-input').addEventListener('change', function (e) {
	const label = document.getElementById('file-button');
	if (this.files.length > 0) {
		label.classList.add('has-file');
	} else {
		label.classList.remove('has-file');
	}
});