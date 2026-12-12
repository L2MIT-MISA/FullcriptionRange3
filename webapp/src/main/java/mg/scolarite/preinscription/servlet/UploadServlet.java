package mg.scolarite.preinscription.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import mg.scolarite.preinscription.service.ocr.OcrResult;
import mg.scolarite.preinscription.service.ocr.OcrService;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

@WebServlet("/preinscription/upload")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,
    maxFileSize = 10 * 1024 * 1024,
    maxRequestSize = 15 * 1024 * 1024
)
public class UploadServlet extends HttpServlet {

    private final OcrService ocrService = new OcrService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Part filePart = req.getPart("image");
        if (filePart == null || filePart.getSize() == 0) {
            req.setAttribute("erreur", "Aucun fichier reçu.");
            req.getRequestDispatcher("/index.jsp").forward(req, resp);
            return;
        }

        String fileName = Path.of(filePart.getSubmittedFileName())
                              .getFileName().toString();

        // Sauvegarde temporaire
        Path tempDir = Files.createTempDirectory("ocr-");
        File imageFile = tempDir.resolve(fileName).toFile();
        try (InputStream in = filePart.getInputStream()) {
            Files.copy(in, imageFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
        }

        try {
            OcrResult result = ocrService.process(imageFile);

            req.setAttribute("nomFichier", fileName);
            req.setAttribute("texteExtrait", result.getTexte());
            req.setAttribute("texteNettoye", result.getTexteNettoye());
            req.getRequestDispatcher("/resultat.jsp").forward(req, resp);

        } catch (Exception e) {
            req.setAttribute("erreur", "Erreur lors de l'OCR : " + e.getMessage());
            req.getRequestDispatcher("/index.jsp").forward(req, resp);
        } finally {
            imageFile.delete();
            tempDir.toFile().delete();
        }
    }
}