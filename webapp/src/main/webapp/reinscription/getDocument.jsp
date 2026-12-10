<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Dépôt de documents</title>

<link rel="stylesheet" href="../css/getDocument.css">

</head>
<body>
  <main class="card">
    <h1>Dépôt de documents</h1>
    <p class="intro">Veuillez joindre les trois fichiers demandés. Taille maximale : 10 Mo par fichier.</p>

    <form id="upload-form" novalidate>
      <div class="field">
        <div class="label-row">
          <label class="label" for="doc1">Document 1</label>
          <span class="format">PDF</span>
        </div>
        <div class="drop" data-types="application/pdf">
          <input type="file" id="doc1" name="doc1" accept="application/pdf,.pdf" required aria-describedby="doc1-err">
          <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" aria-hidden="true"><path d="M14 3H7a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h10a2 2 0 0 0 2-2V8z"/><path d="M14 3v5h5"/></svg>
          <span class="drop-text"><span class="drop-main">Choisir un fichier ou le glisser ici</span><span class="drop-sub">Aucun fichier sélectionné</span></span>
        </div>
        <p class="error" id="doc1-err" role="alert"></p>
      </div>

      <div class="field">
        <div class="label-row">
          <label class="label" for="doc2">Document 2</label>
          <span class="format">PDF</span>
        </div>
        <div class="drop" data-types="application/pdf">
          <input type="file" id="doc2" name="doc2" accept="application/pdf,.pdf" required aria-describedby="doc2-err">
          <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" aria-hidden="true"><path d="M14 3H7a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h10a2 2 0 0 0 2-2V8z"/><path d="M14 3v5h5"/></svg>
          <span class="drop-text"><span class="drop-main">Choisir un fichier ou le glisser ici</span><span class="drop-sub">Aucun fichier sélectionné</span></span>
        </div>
        <p class="error" id="doc2-err" role="alert"></p>
      </div>

      <div class="field">
        <div class="label-row">
          <label class="label" for="image">Image</label>
          <span class="format">PNG · JPEG</span>
        </div>
        <div class="drop" data-types="image/png,image/jpeg">
          <input type="file" id="image" name="image" accept="image/png,image/jpeg,.png,.jpg,.jpeg" required aria-describedby="image-err">
          <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" aria-hidden="true"><rect x="3" y="4" width="18" height="16" rx="2"/><circle cx="9" cy="10" r="1.6"/><path d="m21 16-5-5-9 9"/></svg>
          <span class="drop-text"><span class="drop-main">Choisir un fichier ou le glisser ici</span><span class="drop-sub">Aucun fichier sélectionné</span></span>
        </div>
        <p class="error" id="image-err" role="alert"></p>
      </div>

      <div class="actions">
        <button type="reset">Réinitialiser</button>
        <button type="submit">Envoyer</button>
      </div>
      <p class="status" id="status" role="status"></p>
    </form>
  </main>

<script src="../js/script_getDocument.js"></script>
</body>
</html>

