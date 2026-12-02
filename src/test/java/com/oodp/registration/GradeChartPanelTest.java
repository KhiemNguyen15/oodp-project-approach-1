package com.oodp.registration;

import com.oodp.registration.domain.Grade;
import com.oodp.registration.domain.Student;
import com.oodp.registration.domain.UndergraduateStudent;
import com.oodp.registration.gui.GradeChartPanel;
import org.junit.jupiter.api.Test;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.assertTrue;

class GradeChartPanelTest {
    @Test
    void rendersGradeBarsWithoutAVisibleDesktop() {
        Student student = new UndergraduateStudent("U1", "Avery");
        student.getTranscript().addGrade(new Grade("Software Design", 90.0));
        student.getTranscript().addGrade(new Grade("Algorithms", 80.0));

        GradeChartPanel panel = new GradeChartPanel();
        panel.setSize(800, 480);
        panel.showTranscript(student, true, "Student request via Canvas");

        BufferedImage image = new BufferedImage(800, 480, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = image.createGraphics();
        panel.paint(graphics);
        graphics.dispose();

        int barColor = new Color(37, 99, 235).getRGB();
        int bluePixelCount = 0;
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                if (image.getRGB(x, y) == barColor) {
                    bluePixelCount++;
                }
            }
        }

        assertTrue(bluePixelCount > 1_000, "Expected the graphical view to paint visible grade bars");
    }
}
