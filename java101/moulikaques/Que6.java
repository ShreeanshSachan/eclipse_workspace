package moulikaques;

abstract class Persistence{
	
	public abstract void persist();
}

class FilePersistence extends Persistence{
	
	@Override 
	public void persist() {
		System.out.println("Saving to a file");
	}
}

class DatabasePersistence extends Persistence{
	
	@Override
	public void persist() {
		System.out.println("Saving to a DataBase");
	}
	
}

public class Que6 {

	public static void main(String[] args) {

		Persistence file = new FilePersistence();
		Persistence database = new DatabasePersistence();
		
		file.persist();
		database.persist();
		
	}
}
