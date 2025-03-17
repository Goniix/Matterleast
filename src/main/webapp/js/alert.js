const alertPlaceholder = document.getElementById('alertHolder')

function appendAlert(message, type) {
	const wrapper = document.createElement('div')
	wrapper.innerHTML = [
		`<div class="alert alert-${type} alert-dismissible z-3" role="alert">`,
		`   <div>${message}</div>`,
		'   <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>',
		'</div>'
	].join('')

	alertPlaceholder.append(wrapper)
}

const params = new URLSearchParams(document.location.search);
const alert = params.get("alert");
if (alert) {
	appendAlert(alert, 'danger');
	const url = new URL(window.location.href)
	const params = new URLSearchParams(url.search.slice(1))
	params.delete('alert')
	window.history.replaceState(
		{},
		'',
		`${window.location.pathname}?${params}${window.location.hash}`,
	)
}