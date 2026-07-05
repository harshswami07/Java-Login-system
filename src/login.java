import java.util.*;
public class login {
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        ArrayList<user>users=new ArrayList<>();
        while(true){
            System.out.println("======welcome======");
            System.out.println("1.login:");
            System.out.println("2.view users:");
            System.out.println("3.search user:");
            System.out.println("4.delete user:");
            System.out.println("5.exit:");
            System.out.println("enter choice:");
            int choice=sc.nextInt();
            sc.nextLine();
            switch (choice){
                case 1:
                    System.out.println("enter username:");
                    String username=sc.nextLine();
                    System.out.println("enter email:");
                    String email=sc.nextLine();
                    System.out.println("enter password:");
                    String password=sc.nextLine();
                    users.add(new user(username,email,password));
                    System.out.println("login  successfully!");
                    break;
                case 2:
                    System.out.println("view users:");
                    for (user u:users){
                        u.display();
                    }
                    break;
                case 3:
                    System.out.println("entre username to search:");
                    String searchUser =sc.nextLine();
                    boolean found=false;
                    for (user u :users){
                        if (u.username.equals(searchUser)){
                            u.display();
                            found=true;
                            break;
                        }
                }
                    if (!found){
                        System.out.println("user not found!");
                    }break;
                case 4:
                    System.out.println("enter username to delete:");
                    String deleteUser= sc.nextLine();
                    boolean delete=false;
                    for(int i=0;i<users.size();i++) {
                        if (users.get(i).username.equals(deleteUser)) {
                            users.remove(i);
                            System.out.println("user delete successfully!");
                            break;
                        }
                    }
                    if (!delete){
                        System.out.println("user not found:");
                        return;
                    }break;
                case 5:System.out.println("thank you!");
                    return;
                default:
                    System.out.println("choice invalid!");
            }
        }
    }
}