package mg.scolarite.preinscription.service.ocr;

import net.sourceforge.tess4j.ITessAPI;
import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class OcrService 
{

    // ⚠️ ADAPTE CE CHEMIN selon ton OS (voir Étape 2)
    private static final String TESSDATA_PATH =
            "/usr/share/tesseract-ocr/5/tessdata";

    public OcrResult process(File image) throws IOException {
        try 
        {
            // 1. Charger l'image
            BufferedImage src = ImageIO.read(image);
            if (src == null) throw new IOException("Fichier image invalide");

            // 3. OCR
            ITesseract tesseract = new Tesseract();
            tesseract.setDatapath(TESSDATA_PATH);
            tesseract.setLanguage("fra");
            tesseract.setPageSegMode(ITessAPI.TessPageSegMode.PSM_SINGLE_BLOCK);

            String texte = tesseract.doOCR(src);

            return new OcrResult(texte);

        } catch (Exception e) 
        {
            throw new IOException("Erreur OCR : " + e.getMessage(), e);
        }
    }

}