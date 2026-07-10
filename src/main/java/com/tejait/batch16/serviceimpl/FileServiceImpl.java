package com.tejait.batch16.serviceimpl;

import java.io.File;
import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

import com.tejait.batch16.service.FileService;

public class FileServiceImpl implements FileService {

	@Override
	public String uploadFile(MultipartFile file) throws IllegalStateException, IOException {
		 file.transferTo(
		            new File("D:/Files/" + file.getOriginalFilename()));

		    return "File Uploaded Successfully";
	}

}
