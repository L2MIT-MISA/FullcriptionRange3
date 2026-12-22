(function () {
  var form = document.getElementById('form');
  var etapes = [].slice.call(form.querySelectorAll('.etape'));
  var pas = [].slice.call(document.querySelectorAll('.step-item'));
  var bilan = [].slice.call(document.querySelectorAll('#checklist .check-item b'));
  var noms = ['Identité', 'Baccalauréat', 'Formation', 'Pièces', 'Paiement', 'Vérification'];
  var N = etapes.length, cur = 0;
  var btnPrec = document.getElementById('btnPrec'), btnSuiv = document.getElementById('btnSuiv'),
      btnEnv = document.getElementById('btnEnvoyer'), zoneErr = document.getElementById('erreur');

  var d = new Date(), today = new Date(d - d.getTimezoneOffset() * 60000).toISOString().slice(0, 10);
  form.dateNaissance.max = today; form.datePaiement.max = today;

  function champs(i) { return [].slice.call(etapes[i].querySelectorAll('input, select, textarea')); }

  function premierInvalide(i) {
    var cs = champs(i);
    for (var k = 0; k < cs.length; k++) {
      var c = cs[k], txt = c.tagName === 'TEXTAREA' || c.type === 'text' || c.type === 'tel';
      c.setCustomValidity(c.required && txt && !c.value.trim() ? 'Ce champ est obligatoire.' : '');
      if (!c.checkValidity()) return c;
    }
    return null;
  }

  function signaler(c) {
    var g = c.closest('[data-nom], .form-group'), lab = g && (g.dataset.nom || (g.querySelector('label, .label') || {}).textContent);
    var cible = c.closest('.radio-cards, .certif') || c;
    cible.classList.add('is-invalid');
    zoneErr.textContent = (lab ? lab.replace('*', '').trim() + ' : ' : '') + c.validationMessage;
    zoneErr.hidden = false;
    c.focus();
  }

  function maj(sansFocus) 
  {
    etapes.forEach(function (e, k) { e.classList.toggle('active', k === cur); });
    pas.forEach(function (p, k) {
      p.className = 'step-item ' + (k < cur ? 'step-done' : k === cur ? 'step-active' : 'step-pending');
      p.querySelector('.step-circle').textContent = k < cur ? '✓' : k + 1;
      k === cur ? p.setAttribute('aria-current', 'step') : p.removeAttribute('aria-current');
      bilan[k].textContent = k < cur ? 'Complet' : k === cur ? 'En cours' : 'À faire';
      bilan[k].className = k < cur ? 'ok' : k === cur ? 'now' : 'todo';
    });
    document.getElementById('mobTexte').textContent = 'Étape ' + (cur + 1) + ' sur ' + N + ' : ' + noms[cur];
    var pct = Math.round((cur + 1) / N * 100);
    document.getElementById('mobPct').textContent = pct + '%';
    document.getElementById('mobBarre').style.width = pct + '%';
    btnPrec.hidden = cur === 0; btnSuiv.hidden = cur === N - 1; btnEnv.hidden = cur !== N - 1;
    zoneErr.hidden = true;
    if (!sansFocus) { form.scrollIntoView({ block: 'start' }); champs(cur)[0].focus({ preventScroll: true }); }
    
  }

  function allerA(cible) {
    if (cible <= cur) { cur = cible; maj(); return; }
    for (var i = cur; i < cible; i++) {
      var c = premierInvalide(i);
      if (c) { cur = i; maj(); signaler(c); return; }
    }
    cur = cible; maj();
  }

  btnSuiv.onclick = function () { allerA(cur + 1); };
  btnPrec.onclick = function () { cur--; maj(); };
  pas.forEach(function (p, k) { p.onclick = function () { allerA(k); }; });

  form.addEventListener('input', function () {
    zoneErr.hidden = true;
    [].forEach.call(form.querySelectorAll('.is-invalid'), function (e) { e.classList.remove('is-invalid'); });
    document.getElementById('sCandidat').textContent = (form.prenom.value + ' ' + form.nom.value).trim() || '—';
  });
  form.formationId.addEventListener('change', function () {
    var o = form.formationId.selectedOptions[0];
    document.getElementById('sFormation').textContent = o && o.value ? o.textContent : '—';
  });

  // Pièces : passage à l'état « fichier prêt »
  [].forEach.call(form.querySelectorAll('.doc-item input[type=file]'), function (f) {
    f.addEventListener('change', function () {
      var row = f.closest('.doc-item'), fic = f.files[0];
      row.classList.toggle('doc-verified', !!fic);
      row.querySelector('.doc-sub').textContent = fic ? fic.name + ' (' + Math.max(1, Math.round(fic.size / 1024)) + ' Ko) — Prêt pour contrôle' : 'Aucun fichier téléversé pour le moment';
      row.querySelector('.btn-upload-sm span').textContent = fic ? 'Remplacer' : '+ Importer';
    });
  });

  form.addEventListener('submit', function (e) {
    if (cur < N - 1) { e.preventDefault(); allerA(cur + 1); return; }
    for (var i = 0; i < N; i++) {
      var c = premierInvalide(i);
      if (c) { e.preventDefault(); cur = i; maj(); signaler(c); return; }
    }
    btnEnv.disabled = true;
  });
  window.addEventListener('pageshow', function () { btnEnv.disabled = false; });

  maj(true);
})();