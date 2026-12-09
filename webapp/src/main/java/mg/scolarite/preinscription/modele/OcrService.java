package mg.scolarite.preinscription.modele;

import net.sourceforge.tess4j.ITessAPI;
import boofcv.alg.filter.binary.ThresholdImageOps;
import boofcv.io.image.ConvertBufferedImage;
import boofcv.struct.image.GrayU8;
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

            // 2. Prétraiter
            BufferedImage clean = src;  //Pas de pré-traitement maintenant car c'est probablement le BoofCV qui détruit l'image
            File cleanFile = File.createTempFile("clean-", ".png");
            ImageIO.write(clean, "png", cleanFile);

            // 3. OCR
            ITesseract tesseract = new Tesseract();
            tesseract.setDatapath(TESSDATA_PATH);
            tesseract.setLanguage("fra");
            tesseract.setPageSegMode(ITessAPI.TessPageSegMode.PSM_SINGLE_BLOCK);

            String texte = tesseract.doOCR(cleanFile);
            cleanFile.delete();

            return new OcrResult(texte);

        } catch (Exception e) 
        {
            throw new IOException("Erreur OCR : " + e.getMessage(), e);
        }
    }

    private BufferedImage pretraiter(BufferedImage src) 
    {
        GrayU8 gray = ConvertBufferedImage.convertFrom(src, (GrayU8) null);
        GrayU8 binary = new GrayU8(gray.width, gray.height);
        ThresholdImageOps.threshold(gray, binary, 0, true);
        return ConvertBufferedImage.convertTo(binary, null, true);
    }
}