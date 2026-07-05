public class user {
    String username;
    String email;
    String password;
    public user(String username,String email,String password){
        this.username=username;
        this.email=email;
        this.password=password;
    }
    public void display(){
        System.out.println("username:=" +username);
        System.out.println("email=" +email);
        System.out.println("password=" +password);
    }
}