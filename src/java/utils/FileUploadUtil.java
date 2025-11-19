
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/**
 *
 * @author nguye
 */
public class FileUploadUtil {
    private static final String SAVE_FOLDER = "assets/";
    
    public static String saveFile(Part filePart, String fileName, HttpServletRequest request) {
        String url = "";
        String extension = getFileExtension(filePart.getSubmittedFileName());

        // Lấy đúng đường dẫn tuyệt đối đến thư mục 'assets' sau khi deploy
        fileName = fileName.replaceAll("[\\\\/:*?\"<>|]", "");
        String savePath = request.getServletContext().getRealPath("/assets");

        File uploadDirectory = new File(savePath);
        if (!uploadDirectory.exists()) {
            uploadDirectory.mkdirs();
        }

        String fullFileName = new File(fileName).getName() + extension;
        File destinationFile = new File(uploadDirectory, fullFileName);
        Path filePath = destinationFile.toPath();

        try ( InputStream inputStream = filePart.getInputStream()) {
            Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
            url = SAVE_FOLDER + fullFileName;
        } catch (IOException e) {
            e.printStackTrace();
        }

        return url;
    }

    private static String getFileExtension(String fileName) {
        if (fileName == null || !fileName.contains(".")) {
            return "";
        }
        return fileName.substring(fileName.lastIndexOf("."));
    }
}
