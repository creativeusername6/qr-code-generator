package com.creativeusername6.qrcodegenerator;

import com.google.zxing.common.BitMatrix;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QRCodeMatrixGeneratorTest {
    @Test
    void generateMatrix() throws Exception {
        BitMatrix bitMatrix = QRCodeMatrixGenerator.generateMatrix("test");
        assertNotNull(bitMatrix);
    }

    @Test
    void generateMatrixWithNullInput() {
        assertThrows(IllegalArgumentException.class, () -> QRCodeMatrixGenerator.generateMatrix(null));
    }
}