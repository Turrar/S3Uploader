package org.example;

import io.minio.MinioClient;
import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.UploadObjectArgs;

public class Main {
    public static void main(String[] args) {
        System.out.println("S3 File Uploader ");

        try {

            MinioClient client = MinioClient.builder()
                    .endpoint("http://localhost:9000")
                    .credentials("minioadmin", "minioadmin123")
                    .build();

            System.out.println("Подключено к MinIO");


            String bucketName = "student-files";

            boolean exists = client.bucketExists(
                    BucketExistsArgs.builder().bucket(bucketName).build()
            );

            if (!exists) {
                client.makeBucket(
                        MakeBucketArgs.builder().bucket(bucketName).build()
                );
                System.out.println("Бакет создан: " + bucketName);
            }


            System.out.println("\n Загружаем TXT файл...");

            client.uploadObject(
                    UploadObjectArgs.builder()
                            .bucket(bucketName)
                            .object("document.txt")
                            .filename("test-file.txt")
                            .build()
            );

            System.out.println("TXT файл загружен: document.txt");


            System.out.println("\n Загружаем PNG файл...");

            client.uploadObject(
                    UploadObjectArgs.builder()
                            .bucket(bucketName)
                            .object("image.png")
                            .filename("test-image.png")
                            .build()
            );

            System.out.println("PNG файл загружен: image.png");

            System.out.println("\n2 файла загружены: TXT и PNG!");

        } catch (Exception e) {
            System.out.println(" Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}