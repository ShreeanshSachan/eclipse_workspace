package collections;

import java.util.*;

class Forum {

    protected String name;

    Forum(String name) {
        this.name = name;
    }

    Set<String> members = new HashSet<>();
    List<String> comments = new ArrayList<>();
}

public class ForumScenario {

    static Scanner sc = new Scanner(System.in);

    static Map<String, Forum> forum = new HashMap<>();
    static Map<String, String> ForumMember = new HashMap<>(); 

    static void createForum() {
        System.out.println("Enter Forum Name : ");
        String s = sc.nextLine();

        if (forum.containsKey(s)) {
            System.out.println("Forum already exists");
            return;
        }

        forum.put(s, new Forum(s));
        System.out.println("Forum Created");
    }

    static void addMember() {
        System.out.println("Enter the Forum : ");
        String s = sc.nextLine();

        if (!forum.containsKey(s)) {
            System.out.println("Forum does not exist");
            return;
        }

        System.out.println("Enter the member name : ");
        String name = sc.nextLine();

        forum.get(s).members.add(name);
        System.out.println("Member added to the forum");
    }

    static void loginMember() {
        System.out.println("Enter the Forum Name : ");
        String f = sc.nextLine();

        System.out.println("Enter the Registered Name : ");
        String name = sc.nextLine();

        if (forum.containsKey(f) && forum.get(f).members.contains(name)) {
            ForumMember.put(name, f);
            System.out.println("Member logged in");
            return;
        }

        System.out.println("Invalid forum or member");
    }

    static void postComment() {
        System.out.println("Enter Forum Name : ");
        String foru = sc.nextLine();

        System.out.println("Enter Member Name : ");
        String memb = sc.nextLine();

        if (!ForumMember.containsKey(memb) || 
            !ForumMember.get(memb).equals(foru)) {
            System.out.println("Member not logged in to this forum");
            return;
        }

        System.out.println("Enter your comment : ");
        String str = sc.nextLine();

        forum.get(foru).comments.add(memb + ": " + str);
        System.out.println("Comment added");
    }

    static void getAllComments() {
        System.out.println("Enter the Forum Name : ");
        String foru = sc.nextLine();

        if (!forum.containsKey(foru)) {
            System.out.println("Forum does not exist");
            return;
        }

        System.out.println("Displaying all comments:\n");
        for (String s : forum.get(foru).comments) {
            System.out.println(s);
        }
    }
    
    static void displayMembers() {
    	
    	System.out.println("Enter Forum Name : ");
    	String foru = sc.nextLine();
    	
    	if(forum.containsKey(foru)) {
    		Forum fo = forum.get(foru);
    		System.out.println("Printing all Members in "+foru+" : \n");
    		for(String s : fo.members) {
    			System.out.println(s);
    		}
    		return;
    	}
    	
    	System.out.println("Forum does not exist");
    	return;
    }
    
    static void logout() {
    	
    	System.out.println("Enter Username : ");
    	String str = sc.nextLine();
    	
    	if(ForumMember.containsKey(str)) {
    		ForumMember.remove(str);
        	System.out.println("The member "+str+" was logged out");
        	return;
    	}
    	
    	System.out.println("The Member never logged in or does not exist");
    	
    }
    
    static void removeMember() {

        System.out.println("Enter Member Name : ");
        String s = sc.nextLine();

        boolean found = false;

        for (Forum f : forum.values()) {
            if (f.members.contains(s)) {
                f.members.remove(s);
                ForumMember.remove(s); 
                System.out.println("The Member " + s + " was removed from " + f.name);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("The Member does not exist");
        }
    }
    
    static void deleteForum() {
    	
    	System.out.println("Enter Forum Name : ");
    	String s = sc.nextLine();
    	
    	if(forum.containsKey(s)) {
    		Forum f = forum.get(s);
    		f.members.clear();
    		f.comments.clear();
    		forum.remove(f);
    		//Removing Members from ForumMember
    	}
    }

    
    
}
