package Scenario;

import java.io.FileInputStream;
import java.io.IOException;

class FileProcessingException extends Exception{
	
	FileProcessingException(String msg){
		super(msg);
	}
	
}

class RetrieveFile{
	
	void retrieveFile(String Filename) throws FileProcessingException{
		
		if(Filename == null || Filename.isEmpty()) {
			throw new FileProcessingException("File field is empty");
		}
		try(FileInputStream fis = new FileInputStream(Filename)) {
			System.out.println("File opened Successfully");
		}
		catch(IOException e) {
			System.out.println("Error retrieving file: file does not exist or is inaccessible");
		}
		
	}
}
public class FileManagement {

	public static void main(String[] args) {
		
		RetrieveFile obj = new RetrieveFile();
		
		try {
			obj.retrieveFile("abc.txt");
		}
		catch(FileProcessingException e){
			System.out.println(e.getMessage());
		}
		
		System.out.println("Program execution continues....");
	}
}
