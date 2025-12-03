package day28throw;

public class Exam9 {
	
	public static void checkfile(String fileName)throws Example9{
		
		if ("data.txt".equals(fileName)) {
            throw new Example9("File not found: " + fileName);
        } 
		else {
            System.out.println("File found: " + fileName);
        }
	}

	public static void main(String[] args) {
		
		try {
			checkfile("missing txt");
		}
		catch(Example9 e) {
			System.out.println("caught exception="+e.getMessage());
		}
		

	}

}
