const MAX = 10 * 1024 * 1024;
const form = document.getElementById("upload-form");
const status = document.getElementById("status");

const formatSize = (b) =>
  b < 1024 * 1024
    ? (b / 1024).toFixed(0) + " Ko"
    : (b / 1024 / 1024).toFixed(1) + " Mo";

function validate(drop) {
  const input = drop.querySelector("input");
  const err = document.getElementById(input.id + "-err");
  const main = drop.querySelector(".drop-main");
  const sub = drop.querySelector(".drop-sub");
  const types = drop.dataset.types.split(",");
  const file = input.files[0];
  drop.classList.remove("filled", "invalid");
  err.textContent = "";
  if (!file) {
    main.textContent = "Choisir un fichier ou le glisser ici";
    sub.textContent = "Aucun fichier sélectionné";
    return false;
  }
  main.textContent = file.name;
  sub.textContent = formatSize(file.size);
  if (!types.includes(file.type)) {
    err.textContent = "Format non accepté.";
    drop.classList.add("invalid");
    return false;
  }
  if (file.size > MAX) {
    err.textContent = "Le fichier dépasse 10 Mo.";
    drop.classList.add("invalid");
    return false;
  }
  drop.classList.add("filled");
  return true;
}

document.querySelectorAll(".drop").forEach((drop) => {
  const input = drop.querySelector("input");
  input.addEventListener("change", () => {
    status.textContent = "";
    validate(drop);
  });
  ["dragenter", "dragover"].forEach((e) =>
    drop.addEventListener(e, () => drop.classList.add("dragging")),
  );
  ["dragleave", "drop"].forEach((e) =>
    drop.addEventListener(e, () => drop.classList.remove("dragging")),
  );
});

form.addEventListener("reset", () => {
  setTimeout(() => {
    status.textContent = "";
    document.querySelectorAll(".drop").forEach(validate);
  });
});

form.addEventListener("submit", (e) => {
  e.preventDefault();
  let ok = true;
  document.querySelectorAll(".drop").forEach((drop) => {
    const input = drop.querySelector("input");
    if (!input.files[0]) {
      document.getElementById(input.id + "-err").textContent =
        "Ce fichier est requis.";
      drop.classList.add("invalid");
      ok = false;
    } else if (!validate(drop)) ok = false;
  });
  status.textContent = ok
    ? "Les trois fichiers sont prêts à être envoyés."
    : "";
});
