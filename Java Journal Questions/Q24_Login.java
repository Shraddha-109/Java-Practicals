import java.util.Scanner;
class InvalidLoginException extends Exception {InvalidLoginException(String msg){super(msg);}}
class Login {String username="admin",password="12345";void validate(String u,String p) throws InvalidLoginException {if(!username.equals(u)||!password.equals(p)) throw new InvalidLoginException("Invalid Username or Password");System.out.println("Login Successful");}}
public class Q24_Login { public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
Login l=new Login();System.out.println("Enter Username:");String u=sc.nextLine();System.out.println("Enter Password:");String p=sc.nextLine();try{l.validate(u,p);}catch(InvalidLoginException e){System.out.println(e.getMessage());}
} }
