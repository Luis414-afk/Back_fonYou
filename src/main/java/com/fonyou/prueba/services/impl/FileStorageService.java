package com.fonyou.prueba.services.impl;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.fonyou.prueba.exception.ApiException;
import com.fonyou.prueba.exception.EMensajeException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class FileStorageService {

    @Value("${file.storage-dir}")
    private String uploadDir;

    public String guardar(MultipartFile file) {
        try {

            if (file.isEmpty()) {
                throw new ApiException("El archivo está vacío", EMensajeException.E400);
            }
            Path path = Paths.get(uploadDir).toAbsolutePath().normalize();
            Files.createDirectories(path);
            String nombre = file.getOriginalFilename();
            String extension = "";
            if (nombre != null && nombre.contains(".")) {
                extension = nombre.substring(nombre.lastIndexOf('.') + 1);
            }
            String fileName = UUID.randomUUID().toString() + "." + extension;
            Path destino = path.resolve(fileName);
            file.transferTo(destino.toFile());
            return fileName;

        } catch (IOException e) {
            throw new ApiException("Error al guardar archivo", EMensajeException.E500, e);
        }
    }

    public Resource obtener(String filePath) {
        try {

            Path file = Paths.get(uploadDir).resolve(filePath).normalize();
            Resource resource = new UrlResource(file.toUri());

            if (resource.exists() && resource.isReadable()) {
                return resource;
            } else {
                throw new ApiException("Archivo no encontrado: " + filePath, EMensajeException.E404);
            }
        } catch (MalformedURLException e) {
            throw new ApiException("Error al cargar archivo: " + filePath, EMensajeException.E500, e);
        }
    }

    public void borrar(String filePath) {
        try {
            Path file = Paths.get(uploadDir).resolve(filePath).normalize();
            Files.deleteIfExists(file);
        } catch (IOException e) {
            throw new ApiException("Error al eliminar archivo: " + filePath, EMensajeException.E500, e);
        }
    }
}
