package com.vcrypto.service.aws;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.EncryptedPutObjectRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;

import java.io.File;

@RequiredArgsConstructor
public class AWSS3Service {

    @Value("${aws.s3.bucketName}")
    private String bucketName;

    private final AmazonS3 s3Client;

    public void uploadFile(String fileName, File file) {
        s3Client.putObject(new EncryptedPutObjectRequest(bucketName, fileName, file));
    }
}
