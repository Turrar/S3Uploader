
package org.example;

import io.minio.MinioClient;

public class Main {
    public static void main(String[] args) {
        try {
            MinioClient minioClient = MinioClient.builder()
                    .endpoint("http://localhost:9000")
                    .credentials("minioadmin", "minioadmin123")
                    .build();

            System.out.println("Подключено к MinIO");

        } catch (Exception e) {
            System.out.println("Ошибка подключения: " + e.getMessage());
        }
    }
}