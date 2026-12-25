package me.nos1qnal.imagemotd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;

class ImageMOTDGeneratorTest {

    @Test
    void generateWithValidImageSucceeds() throws Exception {
        Path dataFolder = Files.createTempDirectory("imagemotd-test-");
        try {
            Path images = dataFolder.resolve("images");
            Files.createDirectories(images);
            Path imageFile = images.resolve("image.png");

            // Écrit une image PNG 4x4 (rouge) comme image source.
            BufferedImage image = new BufferedImage(4, 4, BufferedImage.TYPE_INT_ARGB);
            for (int y = 0; y < 4; y++) {
                for (int x = 0; x < 4; x++) {
                    image.setRGB(x, y, 0xFFFF0000); // rouge opaque
                }
            }
            ImageIO.write(image, "png", imageFile.toFile());

            q.ImageMOTDGenerator generator =
                    new q.ImageMOTDGenerator(dataFolder, LoggerFactory.getLogger(ImageMOTDGeneratorTest.class), 4, 2);

            boolean ok = generator.generate();

            assertTrue(ok, "generate() should succeed with a valid image");
            assertTrue(generator.isGenerated(), "isGenerated() should be true after generate()");
            assertEquals(4 * 2, generator.getCellCount(), "cell count should be width * height");
            assertFalse(generator.getImagePath().isBlank(), "image path should be set");
        } finally {
            deleteRecursively(dataFolder);
        }
    }

    @Test
    void generateWithInvalidImageFails() throws Exception {
        Path dataFolder = Files.createTempDirectory("imagemotd-test-");
        try {
            Path images = dataFolder.resolve("images");
            Files.createDirectories(images);
            Path imageFile = images.resolve("image.png");

            // Écrit un fichier qui n'est pas une image PNG valide.
            Files.writeString(imageFile, "this is not a png");

            q.ImageMOTDGenerator generator =
                    new q.ImageMOTDGenerator(dataFolder, LoggerFactory.getLogger(ImageMOTDGeneratorTest.class), 4, 2);

            assertFalse(generator.generate(), "generate() should fail with an invalid image");
            assertFalse(generator.isGenerated(), "isGenerated() should stay false after a failed generate()");
        } finally {
            deleteRecursively(dataFolder);
        }
    }

    @Test
    void generateFallsBackToDefaultResourceWhenNoUserImage() throws Exception {
        Path dataFolder = Files.createTempDirectory("imagemotd-test-");
        try {
            q.ImageMOTDGenerator generator =
                    new q.ImageMOTDGenerator(dataFolder, LoggerFactory.getLogger(ImageMOTDGeneratorTest.class), 4, 2);

            boolean ok = generator.generate();

            assertTrue(ok, "generate() should fall back to the bundled default resource");
            assertTrue(generator.isGenerated(), "isGenerated() should be true after fallback generation");
        } finally {
            deleteRecursively(dataFolder);
        }
    }

    private static void deleteRecursively(Path path) throws IOException {
        if (Files.isDirectory(path)) {
            Files.walk(path)
                    .sorted((a, b) -> b.compareTo(a))
                    .forEach(p -> {
                        try {
                            Files.deleteIfExists(p);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    });
        } else {
            Files.deleteIfExists(path);
        }
    }
}
