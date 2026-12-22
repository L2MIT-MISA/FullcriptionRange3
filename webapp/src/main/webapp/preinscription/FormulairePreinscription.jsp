<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, mg.scolarite.preinscription.modele.Formation" %>
<%!
    /** Échappe le HTML pour que les caractères spéciaux ne cassent pas la page. */
    static String h(Object o) {
        if (o == null) return "";
        return o.toString()
                .replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }
%>
<%
    String ctx = request.getContextPath();
    String erreur = (String) request.getAttribute("erreur");   // message déposé par le servlet en cas d'échec
    String dateLimite = (String) request.getAttribute("dateLimitePreinscription");
    @SuppressWarnings("unchecked")
    List<Formation> formations = (List<Formation>) request.getAttribute("formations");
%>
<!DOCTYPE html>
<html lang="fr" data-parcours="preinscription">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Préinscription — Portail d'Admission Universitaire</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600&family=Playfair+Display:wght@600;700&family=Plus+Jakarta+Sans:wght@500;600;700&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="<%= ctx %>/css/FormulairePreinscription.css">
</head>
<body>

<div class="top-accent-bar"></div>

<header class="navbar">
  <a href="#" class="brand">
    <div class="brand-crest" aria-hidden="true">U</div>
    <div>
      <span class="brand-title">Portail Universitaire</span>
      <span class="brand-subtitle">Direction de la Scolarité</span>
    </div>
  </a>
  <span class="year-pill">Année 2026 — 2027</span>
</header>

<main class="page-container">
  <div class="workspace-grid">

    <!-- ============ COLONNE GAUCHE : FORMULAIRE ============ -->
    <section class="form-card">
      <div class="card-header">
        <div class="badge-parcours"><span class="badge-dot"></span>Parcours : Préinscription en 1ère année</div>
        <h1>Dossier de préinscription</h1>
        <p class="subtitle">Complétez chaque étape pour passer à la suivante. Vos informations restent saisies si vous revenez en arrière.</p>
        <% if (dateLimite != null) { %>
        <p class="subtitle">Date limite de préinscription : <strong><%= h(dateLimite) %></strong></p>
        <% } %>
      </div>

      <div class="stepper-wrapper">
        <div class="stepper-desktop">
          <button type="button" class="step-item step-active" data-pas="0"><span class="step-circle">1</span><span class="step-label">Identité</span></button>
          <button type="button" class="step-item step-pending" data-pas="1"><span class="step-circle">2</span><span class="step-label">Baccalauréat</span></button>
          <button type="button" class="step-item step-pending" data-pas="2"><span class="step-circle">3</span><span class="step-label">Formation</span></button>
          <button type="button" class="step-item step-pending" data-pas="3"><span class="step-circle">4</span><span class="step-label">Pièces</span></button>
          <button type="button" class="step-item step-pending" data-pas="4"><span class="step-circle">5</span><span class="step-label">Paiement</span></button>
          <button type="button" class="step-item step-pending" data-pas="5"><span class="step-circle">6</span><span class="step-label">Vérification</span></button>
        </div>
        <div class="stepper-mobile">
          <div class="stepper-mobile-line"><span id="mobTexte">Étape 1 sur 6 : Identité</span><span id="mobPct">17%</span></div>
          <div class="progress-bar-bg"><div class="progress-bar-fill" id="mobBarre"></div></div>
        </div>
      </div>

      <div class="card-body">
        <% if (erreur != null) { %>
        <p class="alert-error" role="alert"><%= h(erreur) %></p>
        <% } %>
        <form id="form" method="post" action="<%= ctx %>/preinscription/soumettre" enctype="multipart/form-data" novalidate>

          <!-- Étape 1 : Identité -->
          <fieldset class="etape active">
            <div class="section-header"><h2>1. Identité</h2><span class="section-hint">Champs obligatoires (<span class="required">*</span>)</span></div>
            <div class="form-grid">
              <div class="form-group"><label for="nom">Nom <span class="required">*</span></label><input type="text" id="nom" name="nom" autocomplete="family-name" required></div>
              <div class="form-group"><label for="prenom">Prénoms <span class="required">*</span></label><input type="text" id="prenom" name="prenom" autocomplete="given-name" required></div>

              <div class="form-group full-width" data-nom="Sexe">
                <span class="label">Sexe <span class="required">*</span></span>
                <div class="radio-cards">
                  <label class="radio-card"><input type="radio" name="sexe" value="F" required> Féminin</label>
                  <label class="radio-card"><input type="radio" name="sexe" value="M"> Masculin</label>
                </div>
              </div>

              <div class="form-group"><label for="nationalite">Nationalité</label><input type="text" id="nationalite" name="nationalite" value="Malagasy"></div>
              <div class="form-group"><label for="dateNaissance">Date de naissance <span class="required">*</span></label><input type="date" id="dateNaissance" name="dateNaissance" required></div>
              <div class="form-group full-width"><label for="lieuNaissance">Lieu de naissance <span class="required">*</span></label><input type="text" id="lieuNaissance" name="lieuNaissance" required></div>
              <div class="form-group"><label for="telephone">Téléphone <span class="required">*</span></label><input type="tel" id="telephone" name="telephone" placeholder="034 12 345 67" autocomplete="tel" required></div>
              <div class="form-group"><label for="email">Adresse e-mail <span class="required">*</span></label><input type="email" id="email" name="email" placeholder="nom@exemple.mg" autocomplete="email" required></div>
              <div class="form-group full-width"><label for="adresse">Adresse</label><textarea id="adresse" name="adresse" autocomplete="street-address"></textarea><span class="helper-text">Facultatif.</span></div>
            </div>
          </fieldset>

          <!-- Étape 2 : Baccalauréat -->
          <fieldset class="etape">
            <div class="section-header"><h2>2. Baccalauréat</h2><span class="section-hint">Malagasy ou étranger</span></div>
            <div class="form-grid">
              <div class="form-group"><label for="serie">Série <span class="required">*</span></label>
                <select id="serie" name="serie" required>
                  <option value="">Choisir une série</option>
                  <option>A1</option><option>A2</option><option>C</option><option>D</option>
                  <option>L</option><option>OSE</option><option>S</option><option>TECH</option>
                </select></div>
              <div class="form-group"><label for="mentionBac">Mention <span class="required">*</span></label>
                <select id="mentionBac" name="mentionBac" required>
                  <option value="">Choisir une mention</option>
                  <option>Passable</option><option>Assez bien</option><option>Bien</option><option>Très bien</option>
                </select></div>
              <div class="form-group"><label for="numeroBac">Numéro de baccalauréat <span class="required">*</span></label><input type="text" id="numeroBac" name="numeroBac" required><span class="helper-text">Figurant sur votre convocation officielle.</span></div>
              <div class="form-group"><label for="anneeObtention">Année d'obtention <span class="required">*</span></label><input type="number" id="anneeObtention" name="anneeObtention" min="1980" max="2026" placeholder="2026" required></div>
            </div>
          </fieldset>

          <!-- Étape 3 : Formation à revoire l'affichage avec les Probabilités-->
          <fieldset class="etape">
            <div class="section-header"><h2>3. Formation demandée</h2><span class="section-hint">Mention / parcours</span></div>
            <div class="form-grid">
              <div class="form-group full-width"><label for="formationId">Formation <span class="required">*</span></label>
                <select id="formationId" name="formationId" required>
                  <option value="">Choisir une formation</option>
                  <%
                    if (formations != null) {
                      for (Formation fo : formations) {
                        String parcours = fo.getParcours();
                        boolean aUnParcours = parcours != null && !parcours.trim().isEmpty();
                        String libelle = h(fo.getMention()) + (aUnParcours ? " — " + h(parcours) : "");
                  %>
                  <option value="<%= fo.getId() %>"><%= libelle %></option>
                  <%
                      }
                    }
                  %>
                </select></div>
            </div>
          </fieldset>

          <!-- Étape 4 : Pièces -->
          <fieldset class="etape">
            <div class="section-header"><h2>4. Pièces justificatives</h2><span class="section-hint">PDF, JPG ou PNG</span></div>
            <div class="documents-list">
              <div class="doc-item">
                <div class="doc-meta"><span class="doc-title">Carte d'identité nationale (CIN)</span><span class="doc-sub">Aucun fichier téléversé pour le moment</span></div>
                <label class="btn-upload-sm"><input type="file" name="piece_CIN" accept=".pdf,.jpg,.jpeg,.png"><span>+ Importer</span></label>
              </div>
              <div class="doc-item">
                <div class="doc-meta"><span class="doc-title">Acte de naissance</span><span class="doc-sub">Aucun fichier téléversé pour le moment</span></div>
                <label class="btn-upload-sm"><input type="file" name="piece_ACTE_NAISSANCE" accept=".pdf,.jpg,.jpeg,.png"><span>+ Importer</span></label>
              </div>
              <div class="doc-item">
                <div class="doc-meta"><span class="doc-title">Relevé de notes du baccalauréat</span><span class="doc-sub">Aucun fichier téléversé pour le moment</span></div>
                <label class="btn-upload-sm"><input type="file" name="piece_RELEVE_NOTES" accept=".pdf,.jpg,.jpeg,.png"><span>+ Importer</span></label>
              </div>
            </div>
          </fieldset>

          <!-- Étape 5 : Paiement -->
          <fieldset class="etape">
            <div class="section-header"><h2>5. Paiement des droits</h2><span class="section-hint">Versement bancaire</span></div>
            <div class="form-grid">
              <div class="form-group full-width"><label for="referenceBanque">Référence du versement <span class="required">*</span></label><input type="text" id="referenceBanque" name="referenceBanque" placeholder="BNI-2026-004521" required></div>
              <div class="form-group"><label for="montant">Montant versé (Ar) <span class="required">*</span></label><input type="number" id="montant" name="montant" min="1" placeholder="50000" required></div>
              <div class="form-group"><label for="datePaiement">Date du versement <span class="required">*</span></label><input type="date" id="datePaiement" name="datePaiement" required></div>
            </div>
          </fieldset>

          <!-- Étape 6 : Vérification -->
          <fieldset class="etape">
            <div class="section-header"><h2>6. Vérification</h2><span class="section-hint">Dernière étape</span></div>
            <p class="callout">Relisez votre dossier avec « Étape précédente » si besoin. Une fois envoyé, il sera examiné par la Scolarité.</p>
            <label class="certif" data-nom="Certification">
              <input type="checkbox" name="certification" value="oui" required>
              <span>Je certifie que les informations et les pièces fournies sont exactes.</span>
            </label>
          </fieldset>

          <p class="alert-error" id="erreur" role="alert" hidden></p>

          <div class="form-actions">
            <button type="button" class="btn btn-tertiary" id="btnPrec" hidden>← Étape précédente</button>
            <div class="btn-group-right">
              <button type="button" class="btn btn-primary" id="btnSuiv">Étape suivante →</button>
              <button type="submit" class="btn btn-primary" id="btnEnvoyer" hidden>Envoyer mon dossier</button>
            </div>
          </div>
        </form>
      </div>
    </section>

    <!-- ============ COLONNE DROITE : FICHE RÉCAPITULATIVE ============ -->
    <aside class="summary-sidebar" aria-label="Récapitulatif du dossier">
      <div class="summary-card">
        <div class="summary-header"><span class="summary-title">Fiche du dossier</span><span class="summary-state">● En cours</span></div>
        <div class="summary-row"><span class="summary-label">Référence dossier</span><span class="summary-value">Attribuée à l'envoi</span></div>
        <div class="summary-row"><span class="summary-label">Candidat</span><span class="summary-value" id="sCandidat">—</span></div>
        <div class="summary-row"><span class="summary-label">Démarche</span><span class="summary-value" style="color:var(--parcours-accent)">Préinscription (L1)</span></div>
        <div class="summary-row"><span class="summary-label">Formation demandée</span><span class="summary-value" id="sFormation">—</span></div>
        <div class="checklist-mini" id="checklist">
          <div class="check-item"><span>Identité</span><b></b></div>
          <div class="check-item"><span>Baccalauréat</span><b></b></div>
          <div class="check-item"><span>Formation</span><b></b></div>
          <div class="check-item"><span>Pièces justificatives</span><b></b></div>
          <div class="check-item"><span>Paiement</span><b></b></div>
          <div class="check-item"><span>Vérification</span><b></b></div>
        </div>
      </div>
      <div class="help-box"><strong>Assistance Scolarité</strong>Une étape ne peut être validée que si ses champs obligatoires sont complets. Vous pouvez revenir à tout moment sur une étape déjà faite.</div>
    </aside>

  </div>
</main>

<script src="<%= ctx %>/js/FormulairePreinscription.js"></script>
</body>
</html>