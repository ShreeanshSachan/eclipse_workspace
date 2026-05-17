package collections;

class Parked_CarOwner_Details{

    private String ownerName;
    private String carModel;
    private String carNo;
    private String ownerMobileNo;
    private String ownerAddress;

    public String getOwnerName(){
        return ownerName;
    }
    public void setOwnerName(String ownerName){
        this.ownerName = ownerName;
    }

    public String getCarModel(){
        return carModel;
    }
    public void setCarModel(String carModel){
        this.carModel = carModel;
    }

    public String getCarNo(){
        return carNo;
    }
    public void setCarNo(String carNo){
        this.carNo = carNo;
    }

    public String getOwnerMobileNo(){
        return ownerMobileNo;
    }
    public void setOwnerMobileNo(String ownerMobileNo){
        this.ownerMobileNo = ownerMobileNo;
    }

    public String getOwnerAddress(){
        return ownerAddress;
    }
    public void setOwnerAddress(String ownerAddress){
        this.ownerAddress = ownerAddress;
    }
}

class Parked_CarOwenerList{

    private Parked_CarOwner_Details[][][] parking = new Parked_CarOwner_Details[3][4][20];

    public int add_new_car(Parked_CarOwner_Details car){

        for (int f = 0; f < 3; f++){
            for (int s = 0; s < 4; s++){
                for (int sl = 0; sl < 20; sl++){
                    if (parking[f][s][sl] ==null){
                        parking[f][s][sl]= car;
                        return generateToken(f,s, sl);
                    }
                }
            }
        }

        System.out.println("Parking Full!");
        return -1;
    }

    public void remove_car(int token){

        int[] pos = decodeToken(token);
        parking[pos[0]][pos[1]][pos[2]] =null;

        System.out.println("Car removed successfully.");
    }

    public void get_parked_car_location(int token){

        int[] pos = decodeToken(token);

        if (parking[pos[0]][pos[1]][pos[2]] == null){
            System.out.println("Invalid token!");
            return;
        }

        System.out.println("Car Location:");
        System.out.println("Floor   : " + (pos[0] + 1));
        System.out.println("Section : " + (char) ('A' + pos[1]));
        System.out.println("Slot    : " + (pos[2] + 1));
    }

    private int generateToken(int f, int s, int sl){
        return f * 100 + s * 10 + sl;
    }

    private int[] decodeToken(int token){
        int f = token / 100;
        int s = (token / 10) % 10;
        int sl = token % 10;
        return new int[]{f, s, sl};
    }
}

public class Question7 {

	 public static void main(String[] args) {

	        Parked_CarOwenerList parking = new Parked_CarOwenerList();

	        Parked_CarOwner_Details car = new Parked_CarOwner_Details();
	        car.setOwnerName("Rahul");
	        car.setCarModel("Creta");
	        car.setCarNo("UP32AB9999");
	        car.setOwnerMobileNo("9876543210");
	        car.setOwnerAddress("Lucknow");

	        int token = parking.add_new_car(car);
	        System.out.println("Token issued: " + token);

	        parking.get_parked_car_location(token);
	        parking.remove_car(token);
	    }
}
