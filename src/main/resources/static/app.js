function showTip(text) {
  document.getElementById('tip').textContent = text;
}

function loadTip() {
  fetch('/api/tips/random')
    .then(res => res.json())
    .then(data => showTip(data.tip))
    .catch(() => showTip('Conseil indisponible pour le moment.'));
}

function loadStatus() {
  fetch('/api/status')
    .then(res => res.json())
    .then(data => {
      document.getElementById('status').textContent = data.status;
      const list = document.getElementById('tools');
      list.textContent = '';
      data.securityPipeline.forEach(tool => {
        const li = document.createElement('li');
        li.textContent = '✅ ' + tool;
        list.appendChild(li);
      });
    })
    .catch(() => {
      document.getElementById('status').textContent = 'Indisponible';
    });
}

document.getElementById('next').addEventListener('click', () => loadTip());
loadTip();
loadStatus();