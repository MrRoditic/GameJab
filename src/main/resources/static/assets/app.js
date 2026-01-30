(() => {
  const openBtn = document.querySelector('[data-chat-open]');
  const modal = document.querySelector('[data-chat-modal]');
  if (!openBtn || !modal) return;

  const closeBtn = modal.querySelector('[data-chat-close]');
  const form = modal.querySelector('[data-chat-form]');
  const input = modal.querySelector('[data-chat-input]');
  const log = modal.querySelector('[data-chat-log]');
  const statusEl = modal.querySelector('[data-chat-status]');

  const setStatus = (text) => {
    if (!statusEl) return;
    statusEl.textContent = text || '';
  };

  const appendBubble = (text, who) => {
    const div = document.createElement('div');
    div.className = `bubble ${who === 'me' ? 'me' : 'bot'}`;
    div.textContent = text;
    log.appendChild(div);
    log.scrollTop = log.scrollHeight;
  };

  const show = () => {
    modal.classList.add('show');
    setStatus('');
    setTimeout(() => input && input.focus(), 0);
  };

  const hide = () => modal.classList.remove('show');

  openBtn.addEventListener('click', show);
  closeBtn && closeBtn.addEventListener('click', hide);
  modal.addEventListener('click', (e) => {
    if (e.target === modal) hide();
  });

  if (!form) return;
  form.addEventListener('submit', async (e) => {
    e.preventDefault();
    const text = (input.value || '').trim();
    if (!text) return;
    input.value = '';
    appendBubble(text, 'me');
    setStatus('Thinking...');

    try {
      const res = await fetch(`${window.__ctx || ''}/chat`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ message: text })
      });
      const data = await res.json().catch(() => null);
      setStatus('');
      if (!res.ok) {
        appendBubble((data && data.error) ? data.error : 'Chat failed. Try again later.', 'bot');
        return;
      }
      appendBubble(data.reply || '...?', 'bot');
    } catch (err) {
      setStatus('');
      appendBubble('Network issue. Try again.', 'bot');
    }
  });
})();

