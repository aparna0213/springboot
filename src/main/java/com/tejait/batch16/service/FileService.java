package com.tejait.batch16.service;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

public interface FileService {

	String uploadFile(MultipartFile file) throws IllegalStateException, IOException;

}
