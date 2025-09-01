package com.creativeusername6.qrcodegenerator;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

public class QRCodeMatrixGenerator {
    public static BitMatrix generateMatrix(String url) throws WriterException {
        if (url == null)
        {
            throw new IllegalArgumentException("url must not be null");
        }

        int width = 300;
        int height = 300;

        QRCodeWriter writer = new QRCodeWriter();
        return writer.encode(url,
                BarcodeFormat.QR_CODE,
                width,
                height);
    }
}
