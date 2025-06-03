package com.foreDev.it.StudyPointSchoolSystem.Services;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.foreDev.it.StudyPointSchoolSystem.Models.TutorialVideo;
import com.foreDev.it.StudyPointSchoolSystem.Repositories.TutorialVideoRepository;

@Service
public class FileStorageService {
    
    @Autowired
    private TutorialVideoRepository tutorialVideoRepository;
     
    public void handleMecBMTheory2(MultipartFile fileToSave, double amount, String courseName, String location) throws IOException {
    	
			// Validate input parameters
			if (fileToSave == null || fileToSave.isEmpty()) {
			throw new IllegalArgumentException("File cannot be null or empty");
			}
			if (amount <= 0) {
			throw new IllegalArgumentException("Amount must be positive");
			}
			if (courseName == null || courseName.trim().isEmpty()) {
			throw new IllegalArgumentException("Course name cannot be empty");
			}
			if (location == null || location.trim().isEmpty()) {
			throw new IllegalArgumentException("Location cannot be empty");
			}
			
			// Convert and validate price
			BigDecimal price;
			try {
			price = BigDecimal.valueOf(amount)
			        .setScale(2, RoundingMode.HALF_UP);
			} catch (NumberFormatException e) {
			throw new IllegalArgumentException("Invalid amount format", e);
			}
			
			// Define storage directory
			final String STORAGE_DIRECTORY = "C:\\Users\\user\\Desktop\\STORAGE\\Mechanical Engineering\\Boiler Maker Trade\\mechanicalN2\\BoilerMakerTradeTheory\\paid tutorials";
			
			// Create target file path
			Path targetDirectory = Path.of(STORAGE_DIRECTORY);
			String originalFilename = Objects.requireNonNull(fileToSave.getOriginalFilename());
			Path targetPath = targetDirectory.resolve(originalFilename);
			
			// Security checks
			if (!targetPath.normalize().startsWith(targetDirectory.normalize())) {
			throw new SecurityException("Attempted directory traversal attack");
			}
			
			// Create directory if it doesn't exist
			if (!Files.exists(targetDirectory)) {
			Files.createDirectories(targetDirectory);
			}
			
			// Save file to storage
			try (InputStream inputStream = fileToSave.getInputStream()) {
			Files.copy(inputStream, targetPath, StandardCopyOption.REPLACE_EXISTING);
			}
			
			// Save metadata to database
			TutorialVideo video = new TutorialVideo();
			video.setCourseName(courseName);
			video.setFileName(originalFilename);
			video.setAmount(price);
			video.setFilePath(targetPath.toString());
			video.setLocation(location);
			
			try {
			tutorialVideoRepository.save(video);
			} 
			catch (DataAccessException e) {
			// Try to delete the file if database save fails
				try {
				Files.deleteIfExists(targetPath);
				} 
				catch (IOException ioException) {
				e.addSuppressed(ioException);
				}
			throw new IOException("Failed to save video metadata", e);
			}
		}

	
	
	public void handleMecBMTMath2(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Boiler Maker Trade\\N2\\Engineering Mathematics";
		
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecBMTScie2(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Boiler Maker Trade\\N2\\Engineering Science"; 
				
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	public void handleMecBMTMecDrw2(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Boiler Maker Trade\\N2\\Mechanical Drawing";
		
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecBMTheory3(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Boiler Maker Trade\\N3\\Boiler Maker Trade Theory";
		
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecBMTMath3(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Boiler Maker Trade\\N3\\Engineering Mathematics";
		
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecBMTScie3(MultipartFile fileToSave) throws IOException {
		
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Boiler Maker Trade\\N3\\Engineering Science";
		
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecBMTMecDrw3(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Boiler Maker Trade\\N3\\Engineering Drawing";
		
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecDTTheory2(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Diesel Trade\\N2\\Diesel Trade Theory";
		
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecDTMath2(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Diesel Trade\\N2\\Engineering Mathematics"; 
		
				// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	
	public void handleMecDTScie2(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Diesel Trade\\N2\\Engineering Science";
			
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecDTDrw2(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Diesel Trade\\N2\\Engineering Drawing"; 
		
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecDTTheory3(MultipartFile fileToSave) throws IOException {
		
		final  String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Diesel Trade\\N3\\Diesel Trade Theory";
		
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	
	public void handleMecDTMath3(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Diesel Trade\\N3\\Engineering Mathematics";
		
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	
	
	public void handleMecDTScie3(MultipartFile fileToSave) throws IOException {
		
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Diesel Trade\\N3\\Engineering Science";
		
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	public void handleMecDTMecDrw3(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Diesel Trade\\N3\\Mechanical Drawing";
		
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecFM2(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Fitting and Mechining\\N2\\Fitting and Machining";
		
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecFMMath2(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY =  "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Fitting and Mechining\\N2\\Engineering Mathematics";
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecFMScie2(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY =  "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Fitting and Mechining\\N2\\Engineering Science";
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	

	
	public void handleMecFMDrw2(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Fitting and Mechining\\N2\\Engineering Drawing";

		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	public void handleMecFM3(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Fitting and Mechining\\N3\\Mechanotechnology";
		
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecFMMath3(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Fitting and Mechining\\N3\\Engineering Mathematics";
		
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecFMScie3(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Fitting and Mechining\\N3\\Engineering Science";    /////
		
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecFMDrw3(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Fitting and Mechining\\N3\\Engineering Drawing";
		
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecMEMath4(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Mechanical Engineering\\N4\\Engineering Mathematics";
				
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecMEScie4(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Mechanical Engineering\\N4\\Engineering Science";
				
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecMEDrw4(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Mechanical Engineering\\N4\\Mechanical Drawing";
				
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	public void handleMecMEMath5(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Mechanical Engineering\\N5\\Engineering Mathematics";
				
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecMEEPhysics5(MultipartFile fileToSave) throws IOException {

		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Mechanical Engineering\\N5\\Engineering Physics";
				
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecMEDrw5(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Mechanical Engineering\\N5\\Mechanical Drawing and Design";
				
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	public void handleMecMEFMec5(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Mechanical Engineering\\N5\\Fluid Mechanics";
				
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	public void handleMecMEMTec5(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Mechanical Engineering\\N5\\Mechanotechniques";
				
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecMEPMachines5(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Mechanical Engineering\\N5\\Power Machines";
				
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecMEStrength5(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Mechanical Engineering\\N5\\Strength";
				
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecCEDrafting5(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Mechanical Engineering\\N5\\Computer Aided Drafting";
				
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecMEMath6(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Mechanical Engineering\\N6\\Engineering Mathematics";
				
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecMEEPhysics6(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Mechanical Engineering\\N6\\Engineering Physics";
				
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecMEDrw6(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Mechanical Engineering\\N6\\Mechanical Drawing and Design";
				
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	public void handleMecMEFMec6(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Mechanical Engineering\\N6\\Fluid Mechanics";
				
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecMEMTec6(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Mechanical Engineering\\N6\\Mechanotechniques";
				
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecMEPMachine6(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Mechanical Engineering\\N6\\Power Machines";
				
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecMEStrength6(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Mechanical Engineering\\N6\\Strength";
				
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	public void handleMecCEDrafting6(MultipartFile fileToSave) throws IOException {
		
		final String STORAGE_DIRECTORY = "C:\\Users\\ForeDev\\Desktop\\STORAGE\\Mechanical Engineering\\Mechanical Engineering\\N6\\Computer Aided Drafting";
		
		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			
			throw new NullPointerException("fileToSave is null");
		}
		
		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		
		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			
			throw new SecurityException("Unsupported Filename");
		}
		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
	}
	
	
	

//	public File getDownloadFile(String fileName) throws FileNotFoundException {
//		// TODO Auto-generated method stub
//		if(fileName == null) {
//			throw new NullPointerException("fileName is null");
//		}
//		
//		var fileToDownload = new File(STORAGE_DIRECTORY + File.separator + fileName);
//		
//		if(!Objects.equals(fileToDownload.getParent(), urlStorageDirectory)) {
//			
//			throw new SecurityException("Unsupported Filename");
//		}
//		
//		if(!fileToDownload.exists()) {
//			
//			throw new FileNotFoundException("No file named:" + fileName);
//		}
//		return fileToDownload;
//	}

}
