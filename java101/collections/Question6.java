package collections;

import java.util.*;

class ChatRoom{

	protected String name;
	
	Set<String> user = new HashSet<>();
	List<String> msg = new ArrayList<>();
	
	ChatRoom(String name){
		this.name = name;
	}
	
}

public class Question6 {
	
	static Map<String,ChatRoom> chatroom = new HashMap<>();
	static Map<String,String> loggedUsers = new HashMap<>();
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		
		while (true) {
            System.out.println("\n> Java ChatApplication");
            System.out.println("A) Create a chatroom");
            System.out.println("B) Add the user");
            System.out.println("C) User login");
            System.out.println("D) Send a message");
            System.out.println("E) Display messages from a chatroom");
            System.out.println("F) List users in a chatroom");
            System.out.println("G) Logout");
            System.out.println("H) Delete a user");
            System.out.println("I) Delete the chatroom");
            System.out.println("X) Exit");
            System.out.print("Enter option: ");

            char choice = sc.next().toUpperCase().charAt(0);
            sc.nextLine();

            switch (choice) {
                case 'A': createChatRoom(); break;
                case 'B': addUser(); break;
                case 'C': loginUser(); break;
                case 'D': sendMessage(); break;
                case 'E': displayMessages(); break;
                case 'F': listUsers(); break;
                case 'G': logoutUser(); break;
                case 'H': deleteUser(); break;
                case 'I': deleteChatRoom(); break;
                case 'X': System.exit(0);
                default: System.out.println("Invalid option");
            }
		}
	}
	
	static void createChatRoom() {
		System.out.println("Enter chatroom name : ");
		String name = sc.nextLine();
		
		if(chatroom.containsKey(name)) {
			System.out.println("ChatRoom exists");
			return;
		}
		
		chatroom.put(name,new ChatRoom(name));
		System.out.println("ChatRoom created");
		
	}
	
	static void addUser() {
		System.out.println("Enter chatroom name : ");
		String s = sc.nextLine();
		
		if(!chatroom.containsKey(s)) {
			System.out.println("ChatRoom not found");
			return;
		}
		
		System.out.println("Enter UserName : ");
		String user = sc.nextLine();
		chatroom.get(user).user.add(user);
		System.out.println("User Added");
		
	}
	
	static void loginUser() {
        System.out.print("Enter chatroom name: ");
        String room = sc.nextLine();

        System.out.print("Enter username: ");
        String user = sc.nextLine();

        ChatRoom cr = chatroom.get(room);
        if (cr != null && cr.user.contains(user)) {
            loggedUsers.put(user, room);
            System.out.println("User logged in");
        } else {
            System.out.println("Invalid user or chatroom");
        }
    }

    static void sendMessage() {
        System.out.print("Enter username: ");
        String user = sc.nextLine();

        if (!loggedUsers.containsKey(user)) {
            System.out.println("User not logged in");
            return;
        }

        System.out.print("Enter message: ");
        String msg = sc.nextLine();

        String room = loggedUsers.get(user);
        chatroom.get(room).msg.add(user + ": " + msg);
        System.out.println("Message sent");
    }

    static void displayMessages() {
        System.out.print("Enter chatroom name: ");
        String room = sc.nextLine();

        ChatRoom cr = chatroom.get(room);
        if (cr == null) {
            System.out.println("Chatroom not found");
            return;
        }

        for (String msg : cr.msg) {
            System.out.println(msg);
        }
    }

    static void listUsers() {
        System.out.print("Enter chatroom name: ");
        String room = sc.nextLine();

        ChatRoom cr = chatroom.get(room);
        if (cr != null) {
            for (String user : cr.user) {
                System.out.println(user);
            }
        } else {
            System.out.println("Chatroom not found");
        }
    }

    static void logoutUser() {
        System.out.print("Enter username: ");
        String user = sc.nextLine();

        loggedUsers.remove(user);
        System.out.println("User logged out");
    }

    static void deleteUser() {
        System.out.print("Enter username: ");
        String user = sc.nextLine();

        loggedUsers.remove(user);
        for (ChatRoom cr : chatroom.values()) {
            cr.user.remove(user);
        }
        System.out.println("User deleted");
    }

    static void deleteChatRoom() {
        System.out.print("Enter chatroom name: ");
        String room = sc.nextLine();

        chatroom.remove(room);
        System.out.println("Chatroom deleted");
    }
	
}
