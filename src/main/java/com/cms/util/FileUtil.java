package com.cms.util;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;
import java.util.UUID;

public final class FileUtil {
    private static final long MAX_FILE_SIZE = 5L * 1024L * 1024L;
    private static final String[] ALLOWED_EXTENSIONS = {".pdf", ".jpg", ".jpeg", ".png"};

    private FileUtil() { }

    /** Uploads are stored outside the web application by default. */
    private static Path uploadDirectory() {
        String configured = System.getenv("CMS_UPLOAD_DIR");
        if (configured == null || configured.trim().isEmpty()) {
            configured = System.getProperty("cms.upload.dir");
        }
        if (configured == null || configured.trim().isEmpty()) {
            configured = Paths.get(System.getProperty("user.home"), "cms_uploads").toString();
        }
        return Paths.get(configured).toAbsolutePath().normalize();
    }

    public static boolean isAllowedFile(String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) return false;
        String name = new File(fileName).getName().toLowerCase(Locale.ROOT);
        for (String extension : ALLOWED_EXTENSIONS) {
            if (name.endsWith(extension)) return true;
        }
        return false;
    }

    /** Checks the actual file signature as well as its allowed extension. */
    public static boolean isAllowedFileContent(Path file) throws IOException {
        if (file == null || !Files.isRegularFile(file) || !isAllowedFile(file.getFileName().toString())
                || !isValidFileSize(Files.size(file))) return false;
        byte[] header = new byte[8];
        int count;
        try (InputStream in = Files.newInputStream(file)) {
            count = in.read(header);
        }
        if (count < 4) return false;
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        if (name.endsWith(".pdf")) {
            return count >= 5 && header[0] == '%' && header[1] == 'P'
                    && header[2] == 'D' && header[3] == 'F' && header[4] == '-';
        }
        if (name.endsWith(".jpg") || name.endsWith(".jpeg")) {
            return (header[0] & 0xff) == 0xff && (header[1] & 0xff) == 0xd8
                    && (header[2] & 0xff) == 0xff;
        }
        if (name.endsWith(".png")) {
            return count == 8 && (header[0] & 0xff) == 0x89 && header[1] == 'P'
                    && header[2] == 'N' && header[3] == 'G'
                    && header[4] == 0x0d && header[5] == 0x0a
                    && header[6] == 0x1a && header[7] == 0x0a;
        }
        return false;
    }

    public static boolean isValidFileSize(long fileSize) {
        return fileSize > 0 && fileSize <= MAX_FILE_SIZE;
    }

    public static String generateUniqueFileName(String originalFileName) {
        if (!isAllowedFile(originalFileName)) throw new IllegalArgumentException("Invalid file type");
        String extension = originalFileName.substring(originalFileName.lastIndexOf(".")).toLowerCase(Locale.ROOT);
        return UUID.randomUUID().toString() + extension;
    }

    public static void createUploadDirectory() throws IOException {
        Files.createDirectories(uploadDirectory());
    }

    public static String getUploadDirectory() {
        return uploadDirectory().toString();
    }

    public static boolean deleteFile(String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) return false;
        if (!fileName.equals(new File(fileName).getName())) return false;
        Path directory = uploadDirectory();
        Path filePath = directory.resolve(fileName).normalize();
        if (!directory.equals(filePath.getParent())) return false;
        try {
            return Files.deleteIfExists(filePath);
        } catch (IOException e) {
            return false;
        }
    }
}
