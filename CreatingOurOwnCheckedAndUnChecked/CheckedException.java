package CreatingOurOwnCheckedAndUnChecked;

class InValidAgeException extends Exception{
    public InValidAgeException(String message){
        super(message);

    }
}
public class CheckedException {
    public static void  validateAge(int age) throws InValidAgeException{
        if(age<18){
            throw new InValidAgeException("Age must be above or equal to 18.");

        }
        System.out.println("Valid Age: "+age);
    }
    public static void main(String[] args) {

        try {
            validateAge(22);
        } catch (InValidAgeException e) {
            System.out.println("Caught Exception: "+ e.getMessage());
        }
        
    }
}
