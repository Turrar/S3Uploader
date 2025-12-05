package org.example;

import io.minio.MinioClient;
import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.UploadObjectArgs;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.Map;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        System.out.println("S3 File Uploader ");

        try {
            ObjectMapper mapper = new ObjectMapper();
            Map<String, String> config = mapper.readValue(
                    new File("test-data.json"),
                    new TypeReference<Map<String, String>>() {}
            );

            System.out.println("Проект: " + config.get("project"));
            System.out.println("Пользователь: " + config.get("name"));

            MinioClient client = MinioClient.builder()
                    .endpoint("http://localhost:9000")
                    .credentials("minioadmin", "minioadmin123")
                    .build();

            System.out.println("Подключено к MinIO");

            String userName = config.get("name");
            String bucketName = userName + "-files";

            boolean exists = client.bucketExists(
                    BucketExistsArgs.builder().bucket(bucketName).build()
            );

            if (!exists) {
                client.makeBucket(
                        MakeBucketArgs.builder().bucket(bucketName).build()
                );
                System.out.println("Бакет создан: " + bucketName);
            }


            client.uploadObject(
                    UploadObjectArgs.builder()
                            .bucket(bucketName)
                            .object("document.txt")
                            .filename("test-file.txt")
                            .build()
            );
            System.out.println("TXT файл загружен: document.txt");


            client.uploadObject(
                    UploadObjectArgs.builder()
                            .bucket(bucketName)
                            .object("image.png")
                            .filename("test-image.png")
                            .build()
            );
            System.out.println("PNG файл загружен:image.png");


            client.uploadObject(
                    UploadObjectArgs.builder()
                            .bucket(bucketName)
                            .object("config.json")
                            .filename("test-data.json")
                            .build()
            );
            System.out.println("JSON файл загружен:");

            System.out.println("\n3 файла загружены в бакет '" + bucketName + "':");
            System.out.println("document.txt");
            System.out.println("image.png");
            System.out.println("config.json");

        } catch (Exception e) {
            System.out.println(" Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}