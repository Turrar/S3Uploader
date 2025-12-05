package org.example;

import io.minio.MinioClient;
import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== S3 File Uploader ===");

        try {
            MinioClient minioClient = MinioClient.builder()
                    .endpoint("http://localhost:9000")
                    .credentials("minioadmin", "minioadmin123")
                    .build();

            System.out.println(" Подключено к MinIO");
            System.out.println("Endpoint: http://localhost:9000");

            String bucketName = "student-bucket";

            System.out.println("\n🔍 Проверяем бакет: " + bucketName);

            boolean exists = minioClient.bucketExists(
                    BucketExistsArgs.builder()
                            .bucket(bucketName)
                            .build()
            );

            if (!exists) {
                minioClient.makeBucket(
                        MakeBucketArgs.builder()
                                .bucket(bucketName)
                                .build()
                );
                System.out.println("Бакет создан: " + bucketName);
            } else {
                System.out.println("Бакет уже существует: " + bucketName);
            }

            System.out.println("\n Можно загружать файлы.");

        } catch (Exception e) {
            System.out.println(" Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}