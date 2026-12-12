<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%--
  getDocument.jsp : dépôt de dossier de réinscription
--%>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Dépôt de dossier</title>
  <link rel="stylesheet" href="../css/getDocument.css">
</head>
<body>
  <main class="card">
    <section class="form-card">

      <header class="card-header">
        <span class="badge-parcours"><span class="badge-dot"></span>Parcours : Réinscription annuelle</span>
        <h1>Dossier de réinscription (L2 / L3 / Master)</h1>
        <p class="subtitle">
          Votre matricule est pré-rempli. Joignez votre pièce d'identité et votre photo,
          puis saisissez le code de référence bancaire. Taille maximale : 5 Mo par fichier.
        </p>
      </header>

      <%-- [H1][V1] Servlet attendu sur /validation-dossier (POST multipart). --%>
      <form id="upload-form" class="card-body" method="post" action="/validation-dossier" enctype="multipart/form-data" novalidate>

        <%-- [H3] Message d'échec laissé en session par le servlet : affiché une seule fois, puis supprimé. --%>
        <p class="alert" role="alert">${sessionScope.erreurDossier}</p>
        <% session.removeAttribute("erreurDossier"); %>

        <!-- 1. Identification -->
        <div class="section-block">
          <div class="section-header">
            <h2>1. Identification et parcours</h2>
            <span class="section-hint">Champs obligatoires (<span class="required">*</span>)</span>
          </div>

          <div class="form-grid">
            <div class="form-group">
              <label for="matricule">Numéro de carte d'étudiant (matricule)</label>
              <%-- [H2][V3] Affichage seulement (champ désactivé = jamais envoyé). Secours de test : TEST-0001. --%>
              <input type="text" id="matricule" disabled value="${sessionScope.etudiant.getMatricule()}">
              <span class="helper-text">Verrouillé, lié à votre dossier universitaire.</span>
            </div>

            <div class="form-group">
              <label for="parcours">Parcours choisi <span class="required">*</span></label>
              <%-- [P1][V3][V4] La mention vient de l'étudiant en session. Secours de test : MIT tant qu'aucun étudiant n'est en session. --%>
              <select id="parcours" name="parcours" required data-mention="${sessionScope.etudiant.getMention()}">
                <option value="">-- Sélectionner --</option>
              </select>
              <p class="error" id="parcours-err" role="alert"></p>
            </div>
          </div>
        </div>

        <!-- 2. Pièces justificatives -->
        <div class="section-block">
          <div class="section-header">
            <h2>2. Pièces justificatives</h2>
          </div>

          <div class="field">
            <div class="label-row">
              <%--Un seul champ pour la CIN OU l'acte de naissance. Le servlet lit le texte du document (OCR si c'est un scan) et y cherche les valeurs connues en base --%>
              <label class="label" for="pieceIdentite">Copie légalisée de la CIN / Acte de naissance <span class="required">*</span></label>
              <span class="format">PDF, JPG ou PNG (max. 5 Mo)</span>
            </div>
            <div class="drop" data-types="application/pdf,image/jpeg,image/png">
              <input type="file" id="pieceIdentite" name="pieceIdentite" accept="application/pdf,image/jpeg,image/png,.pdf,.jpg,.jpeg,.png" required>
              <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" aria-hidden="true"><path d="M14 3H7a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h10a2 2 0 0 0 2-2V8z"/><path d="M14 3v5h5"/></svg>
              <span class="drop-text"><span class="drop-main">Choisir un fichier ou le glisser ici</span><span class="drop-sub">Aucun fichier sélectionné</span></span>
            </div>
            <p class="error" id="pieceIdentite-err" role="alert"></p>
          </div>

          <div class="field">
            <div class="label-row">
              <label class="label" for="referenceBancaire">Code de référence bancaire <span class="required">*</span></label>
            </div>
            <input type="text" id="referenceBancaire" name="referenceBancaire" maxlength="40" autocomplete="off" required>
            <p class="error" id="referenceBancaire-err" role="alert"></p>
          </div>

          <div class="field">
            <div class="label-row">
              <label class="label" for="photoIdentite">Photo d'identité <span class="required">*</span></label>
              <span class="format">PNG ou JPEG (max. 5 Mo)</span>
            </div>
            <div class="drop" data-types="image/png,image/jpeg">
              <input type="file" id="photoIdentite" name="photoIdentite"
                     accept="image/png,image/jpeg,.png,.jpg,.jpeg" required>
              <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" aria-hidden="true"><rect x="3" y="4" width="18" height="16" rx="2"/><circle cx="9" cy="10" r="1.6"/><path d="m21 16-5-5-9 9"/></svg>
              <span class="drop-text"><span class="drop-main">Choisir un fichier ou le glisser ici</span><span class="drop-sub">Aucun fichier sélectionné</span></span>
            </div>
            <p class="error" id="photoIdentite-err" role="alert"></p>
          </div>
        </div>

        <div class="actions">
          <button type="reset">Réinitialiser</button>
          <button type="submit">Envoyer</button>
        </div>
        <p class="status" id="status" role="status"></p>
      </form>

    </section>
  </main>

  <script src="../js/script_getDocument.js"></script>
</body>
</html>
