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
  const parcoursFiltrer = listeParcours.filter((parcours) => {
    const mentionTrouver = parcours.mention == mention;
    const niveauTrouver = parcours.niveaux.includes(niveau);
    return mentionTrouver && niveauTrouver;
  });

  if (parcoursFiltrer.length === 0) {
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
  // =========================================================================
  // MENTION : Anthropologie et Développement Durable
  // =========================================================================
  {
    id: "Tronc commun",
    nom: "Tronc commun",
    mention: "Anthropologie et Développement Durable",
    niveaux: ["L1", "L2"],
  },
  {
    id: "Anthropologie",
    nom: "Anthropologie",
    mention: "Anthropologie et Développement Durable",
    niveaux: ["L3"],
  },
  {
    id: "Développement durable",
    nom: "Développement durable",
    mention: "Anthropologie et Développement Durable",
    niveaux: ["M1", "M2"],
  },

  // =========================================================================
  // MENTION : Bassins sédimentaires – Évolution – Conservation
  // =========================================================================
  {
    id: "Tronc commun",
    nom: "Tronc commun",
    mention: "Bassins sédimentaires – Évolution – Conservation",
    niveaux: ["L1", "L2"],
  },
  {
    id: "Bassins sédimentaires",
    nom: "Bassins sédimentaires",
    mention: "Bassins sédimentaires – Évolution – Conservation",
    niveaux: ["L3"],
  },
  {
    id: "Évolution et conservation",
    nom: "Évolution et conservation",
    mention: "Bassins sédimentaires – Évolution – Conservation",
    niveaux: ["M1", "M2"],
  },

  // =========================================================================
  // MENTION : Biochimie Fondamentale et Appliquée
  // =========================================================================
  {
    id: "Tronc commun",
    nom: "Tronc commun",
    mention: "Biochimie Fondamentale et Appliquée",
    niveaux: ["L1", "L2"],
  },
  {
    id: "Biochimie fondamentale",
    nom: "Biochimie fondamentale",
    mention: "Biochimie Fondamentale et Appliquée",
    niveaux: ["L3"],
  },
  {
    id: "Biotechnologies",
    nom: "Biotechnologies",
    mention: "Biochimie Fondamentale et Appliquée",
    niveaux: ["M1", "M2"],
  },

  // =========================================================================
  // MENTION : Biologie et Écologie Végétale
  // =========================================================================
  {
    id: "Tronc commun",
    nom: "Tronc commun",
    mention: "Biologie et Écologie Végétale",
    niveaux: ["L1", "L2"],
  },
  {
    id: "Biologie végétale",
    nom: "Biologie végétale",
    mention: "Biologie et Écologie Végétale",
    niveaux: ["L3"],
  },
  {
    id: "Écologie végétale",
    nom: "Écologie végétale",
    mention: "Biologie et Écologie Végétale",
    niveaux: ["M1", "M2"],
  },

  // =========================================================================
  // MENTION : Chimie
  // =========================================================================
  {
    id: "Tronc commun",
    nom: "Tronc commun",
    mention: "Chimie",
    niveaux: ["L1", "L2"],
  },
  {
    id: "Chimie générale",
    nom: "Chimie générale",
    mention: "Chimie",
    niveaux: ["L3"],
  },
  {
    id: "Chimie moléculaire",
    nom: "Chimie moléculaire",
    mention: "Chimie",
    niveaux: ["M1", "M2"],
  },
  { id: "LISTE", nom: "LISTE", mention: "Chimie", niveaux: ["M1"] },
  { id: "ACP", nom: "ACP", mention: "Chimie", niveaux: ["M1"] },

  // =========================================================================
  // MENTION : Entomologie – Culture – Élevage – Santé
  // =========================================================================
  {
    id: "Tronc commun",
    nom: "Tronc commun",
    mention: "Entomologie – Culture – Élevage – Santé",
    niveaux: ["L1", "L2"],
  },
  {
    id: "Entomologie",
    nom: "Entomologie",
    mention: "Entomologie – Culture – Élevage – Santé",
    niveaux: ["L3"],
  },
  {
    id: "Culture et élevage",
    nom: "Culture et élevage",
    mention: "Entomologie – Culture – Élevage – Santé",
    niveaux: ["M1"],
  },
  {
    id: "Santé et entomologie",
    nom: "Santé et entomologie",
    mention: "Entomologie – Culture – Élevage – Santé",
    niveaux: ["M2"],
  },

  // =========================================================================
  // MENTION : Géologie appliquée au Développement et à l'Environnement
  // =========================================================================
  {
    id: "Tronc commun",
    nom: "Tronc commun",
    mention: "Géologie appliquée au Développement et à l'Environnement",
    niveaux: ["L1", "L2"],
  },
  {
    id: "Géologie appliquée",
    nom: "Géologie appliquée",
    mention: "Géologie appliquée au Développement et à l'Environnement",
    niveaux: ["L3"],
  },
  {
    id: "Géologie et environnement",
    nom: "Géologie et environnement",
    mention: "Géologie appliquée au Développement et à l'Environnement",
    niveaux: ["M1", "M2"],
  },

  // =========================================================================
  // MENTION : Informatique et Technologie
  // =========================================================================
  {
    id: "Tronc commun",
    nom: "Tronc commun",
    mention: "Informatique et Technologie",
    niveaux: ["L1", "L2"],
  },
  {
    id: "MISA – Mathématique, Informatique et Statistiques Appliqués",
    nom: "MISA – Mathématique, Informatique et Statistiques Appliqués",
    mention: "Informatique et Technologie",
    niveaux: ["M1", "M2"],
  },
  {
    id: "INT – Innovation et Technologie",
    nom: "INT – Innovation et Technologie",
    mention: "Informatique et Technologie",
    niveaux: ["M1", "M2"],
  },

  // =========================================================================
  // MENTION : Mathématique et Informatique
  // =========================================================================
  {
    id: "Tronc commun",
    nom: "Tronc commun",
    mention: "Mathématique et Informatique",
    niveaux: ["L1"],
  },
  {
    id: "Mathématiques communes",
    nom: "Mathématiques communes",
    mention: "Mathématique et Informatique",
    niveaux: ["L2"],
  },
  {
    id: "Mathématiques appliquées",
    nom: "Mathématiques appliquées",
    mention: "Mathématique et Informatique",
    niveaux: ["L3"],
  },
  {
    id: "Calcul numérique",
    nom: "Calcul numérique",
    mention: "Mathématique et Informatique",
    niveaux: ["M1"],
  },
  {
    id: "Algèbre appliquée",
    nom: "Algèbre appliquée",
    mention: "Mathématique et Informatique",
    niveaux: ["M2"],
  },
  {
    id: "MAFI",
    nom: "MAFI",
    mention: "Mathématique et Informatique",
    niveaux: ["M1", "M2"],
  },

  // =========================================================================
  // MENTION : Physiologie Animale, Pharmacologie et Cosmétologie
  // =========================================================================
  {
    id: "Tronc commun",
    nom: "Tronc commun",
    mention: "Physiologie Animale, Pharmacologie et Cosmétologie",
    niveaux: ["L1", "L2"],
  },
  {
    id: "Physiologie animale",
    nom: "Physiologie animale",
    mention: "Physiologie Animale, Pharmacologie et Cosmétologie",
    niveaux: ["L3"],
  },
  {
    id: "Pharmacologie",
    nom: "Pharmacologie",
    mention: "Physiologie Animale, Pharmacologie et Cosmétologie",
    niveaux: ["M1", "M2"],
  },
  {
    id: "Cosmétologie",
    nom: "Cosmétologie",
    mention: "Physiologie Animale, Pharmacologie et Cosmétologie",
    niveaux: ["M1", "M2"],
  },

  // =========================================================================
  // MENTION : Physique et Applications
  // =========================================================================
  {
    id: "Tronc commun",
    nom: "Tronc commun",
    mention: "Physique et Applications",
    niveaux: ["L1", "L2"],
  },
  {
    id: "Physique",
    nom: "Physique",
    mention: "Physique et Applications",
    niveaux: ["L3", "M1", "M2"],
  },
  {
    id: "LIPSS",
    nom: "LIPSS",
    mention: "Physique et Applications",
    niveaux: ["M1"],
  },
  {
    id: "LIER",
    nom: "LIER",
    mention: "Physique et Applications",
    niveaux: ["M1"],
  },
  {
    id: "TND",
    nom: "TND",
    mention: "Physique et Applications",
    niveaux: ["M1"],
  },
  {
    id: "LIGCRR",
    nom: "LIGCRR",
    mention: "Physique et Applications",
    niveaux: ["M1"],
  },

  // =========================================================================
  // MENTION : Procédés et Écologie Industrielle
  // =========================================================================
  {
    id: "Tronc commun",
    nom: "Tronc commun",
    mention: "Procédés et Écologie Industrielle",
    niveaux: ["L1", "L2"],
  },
  {
    id: "Procédés industriels",
    nom: "Procédés industriels",
    mention: "Procédés et Écologie Industrielle",
    niveaux: ["L3"],
  },
  {
    id: "Gestion de Diagnostic et Traitement des Eaux",
    nom: "Gestion de Diagnostic et Traitement des Eaux",
    mention: "Procédés et Écologie Industrielle",
    niveaux: ["M1", "M2"],
  },

  // =========================================================================
  // MENTION : Sciences de la Terre et de l'Environnement
  // =========================================================================
  {
    id: "Sciences de la Terre",
    nom: "Sciences de la Terre",
    mention: "Sciences de la Terre et de l'Environnement",
    niveaux: ["L2", "L3"],
  },
  {
    id: "Ressources Minérales et Environnement (RME)",
    nom: "Ressources Minérales et Environnement (RME)",
    mention: "Sciences de la Terre et de l'Environnement",
    niveaux: ["M1", "M2"],
  },
  {
    id: "Gestion des Ressources en Eau dans son Environnement Naturel (GREEN)",
    nom: "Gestion des Ressources en Eau dans son Environnement Naturel (GREEN)",
    mention: "Sciences de la Terre et de l'Environnement",
    niveaux: ["M1", "M2"],
  },
  {
    id: "Géotechnique",
    nom: "Géotechnique",
    mention: "Sciences de la Terre et de l'Environnement",
    niveaux: ["L1", "L2", "L3", "M1", "M2"],
  },
  {
    id: "Mines et Environnement",
    nom: "Mines et Environnement",
    mention: "Sciences de la Terre et de l'Environnement",
    niveaux: ["L1", "L2", "L3"],
  },
  {
    id: "Hydrogéologie",
    nom: "Hydrogéologie",
    mention: "Sciences de la Terre et de l'Environnement",
    niveaux: ["L1", "L2", "L3"],
  },
  {
    id: "Gestion des Ressources Minérales et Environnement (GRME)",
    nom: "Gestion des Ressources Minérales et Environnement (GRME)",
    mention: "Sciences de la Terre et de l'Environnement",
    niveaux: ["M1", "M2"],
  },
  {
    id: "Hydrogéologie et Assainissement (HydroAss)",
    nom: "Hydrogéologie et Assainissement (HydroAss)",
    mention: "Sciences de la Terre et de l'Environnement",
    niveaux: ["M1", "M2"],
  },

  // =========================================================================
  // MENTION : Zoologie et Biodiversité Animale
  // =========================================================================
  {
    id: "Tronc commun",
    nom: "Tronc commun",
    mention: "Zoologie et Biodiversité Animale",
    niveaux: ["L1", "L2"],
  },
  {
    id: "Biodiversité animale",
    nom: "Biodiversité animale",
    mention: "Zoologie et Biodiversité Animale",
    niveaux: ["M1", "M2"],
  },
  {
    id: "Zoologie",
    nom: "Zoologie",
    mention: "Zoologie et Biodiversité Animale",
    niveaux: ["L3"],
  },
];
