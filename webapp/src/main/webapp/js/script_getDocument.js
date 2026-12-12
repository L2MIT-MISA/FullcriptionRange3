/*
 * script_getDocument.js : contrôles côté navigateur du formulaire de dépôt de dossier
 */

// Taille maximale par fichier : 5 Mo
const MAX = 5 * 1024 * 1024;

const PARCOURS_PAR_MENTION = {
  MIT: [
    { value: "GB", label: "Génie logiciel et Base de données" },
    { value: "SR", label: "Administration systèmes et réseaux" },
    { value: "IG", label: "Informatique générale" },
  ],
};

const form = document.getElementById("upload-form");
const statusEl = document.getElementById("status");
const submitBtn = form.querySelector('button[type="submit"]');
const select = document.getElementById("parcours");
const reference = document.getElementById("referenceBancaire");

const formatSize = (b) =>
  b < 1024 * 1024
    ? (b / 1024).toFixed(0) + " Ko"
    : (b / 1024 / 1024).toFixed(1) + " Mo";

const setError = (id, message) => {
  document.getElementById(id + "-err").textContent = message;
};

// Valide une zone de dépôt ; "requis" = afficher une erreur si aucun fichier
function validateFile(drop, requis) {
  const input = drop.querySelector("input");
  const main = drop.querySelector(".drop-main");
  const sub = drop.querySelector(".drop-sub");
  const types = drop.dataset.types.split(",");
  const file = input.files[0];

  drop.classList.remove("filled", "invalid");
  setError(input.id, "");

  if (!file) {
    main.textContent = "Choisir un fichier ou le glisser ici";
    sub.textContent = "Aucun fichier sélectionné";
    if (requis) {
      setError(input.id, "Ce fichier est requis.");
      drop.classList.add("invalid");
    }
    return false;
  }

  main.textContent = file.name;
  sub.textContent = formatSize(file.size);

  if (!types.includes(file.type)) {
    setError(input.id, "Format non accepté.");
    drop.classList.add("invalid");
    return false;
  }
  if (file.size > MAX) {
    setError(input.id, "Le fichier dépasse 5 Mo.");
    drop.classList.add("invalid");
    return false;
  }
  drop.classList.add("filled");
  return true;
}

// [V2] Pour l'instant : seulement « non vide » (40 caractères max via maxlength).
// À resserrer dès que le format réel de la référence bancaire est connu.
function validateReference() {
  if (reference.value.trim() === "") {
    setError("referenceBancaire", "Le code de référence est requis.");
    return false;
  }
  setError("referenceBancaire", "");
  return true;
}

function validateParcours() {
  if (select.value === "") {
    setError("parcours", "Veuillez choisir un parcours.");
    return false;
  }
  setError("parcours", "");
  return true;
}

// Remplit la liste des parcours selon la mention fournie par la session
function remplirParcours() {
  const liste = PARCOURS_PAR_MENTION[select.dataset.mention] || [];
  select.length = 1; // conserve uniquement l'option "-- Sélectionner --"
  liste.forEach((item) => select.add(new Option(item.label, item.value)));
}

const drops = document.querySelectorAll(".drop");

drops.forEach((drop) => {
  drop.querySelector("input").addEventListener("change", () => {
    statusEl.textContent = "";
    validateFile(drop, false);
  });
  ["dragenter", "dragover"].forEach((e) =>
    drop.addEventListener(e, () => drop.classList.add("dragging")),
  );
  ["dragleave", "drop"].forEach((e) =>
    drop.addEventListener(e, () => drop.classList.remove("dragging")),
  );
});

reference.addEventListener("input", () => setError("referenceBancaire", ""));
select.addEventListener("change", () => setError("parcours", ""));

form.addEventListener("reset", () => {
  // Le reset natif vide les champs APRÈS l'événement : on attend avant de redessiner
  setTimeout(() => {
    statusEl.textContent = "";
    submitBtn.disabled = false;
    drops.forEach((drop) => validateFile(drop, false));
    setError("referenceBancaire", "");
    setError("parcours", "");
  });
});

form.addEventListener("submit", (e) => {
  let ok = true;
  drops.forEach((drop) => {
    if (!validateFile(drop, true)) ok = false;
  });
  if (!validateReference()) ok = false;
  if (!validateParcours()) ok = false;

  if (!ok) {
    e.preventDefault(); // on bloque l'envoi : il y a des erreurs
    statusEl.textContent = "Corrigez les erreurs ci-dessus avant d'envoyer.";
    return;
  }
  // Pas de preventDefault : le navigateur envoie réellement le formulaire au servlet.
  // [H4] Si le servlet rejette le dossier, l'étudiant revient sur une page vierge.
  statusEl.textContent = "Envoi en cours…";
  submitBtn.disabled = true;
});

remplirParcours();
