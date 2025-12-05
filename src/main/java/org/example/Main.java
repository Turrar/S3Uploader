package org.example;

import io.minio.MinioClient;
import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.UploadObjectArgs;

public class Main {
    public static void main(String[] args) {
        System.out.println("S3 File Uploader");

        try {

            MinioClient client = MinioClient.builder()
                    .endpoint("http://localhost:9000")
                    .credentials("minioadmin", "minioadmin123")
                    .build();

            System.out.println("Подключено к MinIO");


            String bucket = "my-files";

            boolean exists = client.bucketExists(
                    BucketExistsArgs.builder().bucket(bucket).build()
            );

            if (!exists) {
                client.makeBucket(
                        MakeBucketArgs.builder().bucket(bucket).build()
                );
                System.out.println("Бакет создан: " + bucket);
            }


            System.out.println("\nЗагружаем TXT файл...");

            client.uploadObject(
                    UploadObjectArgs.builder()
                            .bucket(bucket)
                            .object("document.txt")
                            .filename("test-file.txt")
                            .build()
            );

            System.out.println("TXT файл загружен: document.txt");

            System.out.println("\nTXT файл успешно загружен!");

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}