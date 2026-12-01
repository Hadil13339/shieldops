async function loadTip() {
  const res = await fetch('/api/tips/random');
  const data = await res.json();
  document.getElementById('tip').textContent = data.tip;
}

async function loadStatus() {
  const res = await fetch('/api/status');
  const data = await res.json();
  document.getElementById('status').textContent = data.status;
  const list = document.getElementById('tools');
  list.textContent = '';
  data.securityPipeline.forEach(tool => {
    const li = document.createElement('li');
    li.textContent = '✅ ' + tool;
    list.appendChild(li);
  });
}

document.getElementById('next').addEventListener('click', loadTip);
loadTip();
loadStatus();