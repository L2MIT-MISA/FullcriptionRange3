/*
 * script_getDocument.js : contrôles côté navigateur du formulaire de dépôt de dossier
 */

// Taille maximale par fichier : 5 Mo
const MAX = 5 * 1024 * 1024;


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
function dynamiserSelectParSession(selectId, listeParcours) {
  // 1. Récupérer la valeur injectée par ${requestScope...}
  const mention = document.getElementById(selectId).dataset.mention;
  const niveau = document.getElementById(selectId).dataset.niveau;

  // 2. Vider le select
  select.innerHTML = '<option value="">-- Sélectionner --</option>';

  // 3. filtrer le parcours selon la mention et le niveau
  const parcoursFiltrer = listeParcours.filter(parcours => {
    const mentionTrouver=parcours.mention == mention;
    const niveauTrouver=parcours.niveaux.includes(niveau);
    return(mentionTrouver && niveauTrouver);
  });

  if(parcoursFiltrer.length === 0) {
    select.innerHTML = '<option value="">Aucun parcours disponible</option>';
    select.disabled = true;
    return;
  }

  select.disabled = false;
  // 4. Générer les options
  parcoursFiltrer.forEach((item) => {
    select.add(new Option(item.nom, item.id));
  });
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
  statusEl.textContent = "Envoi en cours…";
  submitBtn.disabled = true;
});

document.addEventListener("DOMContentLoaded", () => {
  dynamiserSelectParSession("parcours", tousLesParcours);
});


const tousLesParcours = [
  // MENTION : INFORMATIQUE ET TECHNOLOGIE (MIT)
  { 
    id: 'IT', 
    nom: 'Informatique et Technologie (IT)', 
    mention: 'Informatique et Technologie', 
    niveaux: ['L1', 'L2', 'L3', 'M1', 'M2'] 
  },
  { 
    id: 'MISA', 
    nom: 'Mathématiques, Informatique et Statistiques Appliquées (MISA)', 
    mention: 'Informatique et Technologie', 
    niveaux: ['L3', 'M1', 'M2'] 
  },
  { 
    id: 'INT', 
    nom: 'Innovation et Technologie (INT)', 
    mention: 'Informatique et Technologie', 
    niveaux: ['M1', 'M2'] 
  },

  // MENTION : MATHÉMATIQUES ET INFORMATIQUE (MI)
  { 
    id: 'DMC', 
    nom: 'Disciplines Mathématiques Communes (Tronc commun)', 
    mention: 'Mathématiques et Informatique', 
    niveaux: ['L1', 'L2'] 
  },
  { 
    id: 'MF', 
    nom: 'Mathématiques Fondamentales', 
    mention: 'Mathématiques et Informatique', 
    niveaux: ['L3'] 
  },
  { 
    id: 'MA', 
    nom: 'Mathématiques Appliquées', 
    mention: 'Mathématiques et Informatique', 
    niveaux: ['L3', 'M1', 'M2'] 
  },
  { 
    id: 'PAAC', 
    nom: 'Probabilité-Statistique, Algèbre Algorithmique et Calcul Numérique (PAAC)', 
    mention: 'Mathématiques et Informatique', 
    niveaux: ['L3'] 
  },
  { 
    id: 'MS', 
    nom: 'Mathématiques et Structures', 
    mention: 'Mathématiques et Informatique', 
    niveaux: ['M1', 'M2'] 
  },

  // MENTION : PHYSIQUE ET APPLICATIONS (PA)
  { 
    id: 'PA_TC', 
    nom: 'Physique et Applications (Tronc commun)', 
    mention: 'Physique et Applications', 
    niveaux: ['L1', 'L2', 'L3'] 
  },
  { 
    id: 'LIGCRR', 
    nom: 'Licence d’Ingénierie en Gestion des Catastrophes et Réduction des Risques (LIGCRR)', 
    mention: 'Physique et Applications', 
    niveaux: ['L1', 'L2', 'L3'] 
  },
  { 
    id: 'PHE', 
    nom: 'Physique des Hautes Énergies', 
    mention: 'Physique et Applications', 
    niveaux: ['M1', 'M2'] 
  },
  { 
    id: 'DACO', 
    nom: 'Dynamique de l’Atmosphère, du Climat et des Océans', 
    mention: 'Physique et Applications', 
    niveaux: ['M1', 'M2'] 
  },
  { 
    id: 'GEOPHYS', 
    nom: 'Géophysique et Ressources Naturelles', 
    mention: 'Physique et Applications', 
    niveaux: ['M1', 'M2'] 
  },

  // MENTION : CHIMIE
  { 
    id: 'FBC', 
    nom: 'Formation de Base en Chimie (Tronc commun)', 
    mention: 'Chimie', 
    niveaux: ['L1', 'L2'] 
  },
  { 
    id: 'FC', 
    nom: 'Fondamentaux en Chimie', 
    mention: 'Chimie', 
    niveaux: ['L3'] 
  },
  { 
    id: 'ACP', 
    nom: 'Arômes, Cosmétiques et Phytomédicaments (ACP)', 
    mention: 'Chimie', 
    niveaux: ['L3', 'M1', 'M2'] 
  },
  { 
    id: 'ISTE', 
    nom: 'Ingénierie en Sciences et Techniques de l’Eau', 
    mention: 'Chimie', 
    niveaux: ['L1', 'L2', 'L3', 'M1', 'M2'] 
  },
  { 
    id: 'CSN', 
    nom: 'Chimie des Substances Naturelles', 
    mention: 'Chimie', 
    niveaux: ['M1', 'M2'] 
  },
  { 
    id: 'CM', 
    nom: 'Chimie Moléculaire', 
    mention: 'Chimie', 
    niveaux: ['M1', 'M2'] 
  },

  // PORTAIL SCIENCES DE LA VIE ET DE LA TERRE (Biologie / Géosciences)
  { 
    id: 'PSVT', 
    nom: 'Portail Sciences de la Vie et de la Terre (Tronc commun)', 
    mention: 'Sciences de la Vie et de la Terre', 
    niveaux: ['L1'] 
  },
  { 
    id: 'FEB', 
    nom: 'Fondamentaux en Biologie (FEB)', 
    mention: 'Sciences de la Vie et de la Terre', 
    niveaux: ['L2'] 
  },
  { 
    id: 'BBM', 
    nom: 'Biochimie et Biologie Moléculaire (BBM)', 
    mention: 'Sciences de la Vie et de la Terre', 
    niveaux: ['L3', 'M1', 'M2'] 
  },
  { 
    id: 'BOE', 
    nom: 'Biologie des Organismes et des Écosystèmes (BOE)', 
    mention: 'Sciences de la Vie et de la Terre', 
    niveaux: ['L3', 'M1', 'M2'] 
  },
  { 
    id: 'PPC', 
    nom: 'Physiologie Animale, Pharmacologie et Cosmétologie (PPC)', 
    mention: 'Sciences de la Vie et de la Terre', 
    niveaux: ['L2', 'L3', 'M1', 'M2'] 
  },
  { 
    id: 'ENTAP', 
    nom: 'Entomologie Appliquée (ENTAP)', 
    mention: 'Sciences de la Vie et de la Terre', 
    niveaux: ['L3', 'M1', 'M2'] 
  },
  { 
    id: 'ABE', 
    nom: 'Anthropologie Biologique et Évolution (ABE)', 
    mention: 'Sciences de la Vie et de la Terre', 
    niveaux: ['L3', 'M1', 'M2'] 
  },
  { 
    id: 'GEODE', 
    nom: 'Géologie Appliquée au Développement et à l’Environnement (GÉODE)', 
    mention: 'Sciences de la Vie et de la Terre', 
    niveaux: ['L2', 'L3', 'M1', 'M2'] 
  },
  { 
    id: 'STE', 
    nom: 'Sciences de la Terre et de l’Environnement (STE)', 
    mention: 'Sciences de la Vie et de la Terre', 
    niveaux: ['L2', 'L3', 'M1', 'M2'] 
  }
];
