package com.creativeusername6.qrcodegenerator;

import javafx.embed.swing.SwingFXUtils;
import javafx.scene.image.Image;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ImageSaver {
    public static boolean saveImageToFile (Image fxImage, File file) {
        try {
            BufferedImage bufferedImage = SwingFXUtils.fromFXImage(fxImage, null);
            ImageIO.write(bufferedImage, "png", file);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}
