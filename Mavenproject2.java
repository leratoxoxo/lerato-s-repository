import java.util.ArrayList;
import java.util.Scanner;
import java.util.regex.Pattern;

class Details {
	String name;
	String surname;
	String number;
	String username;
	String password;

	public Details(String name, String surname, String number, String username, String password) {
		this.name = name;
		this.surname = surname;
		this.number = number;
		this.username = username;
		this.password = password;
	}
}

public class Mavenproject2 {
	private static ArrayList<Details> userDatabase = new ArrayList<>();
	private static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		while (true) {
			System.out.println("\n--- Chat App System ---");
			System.out.println("1. Register");
			System.out.println("2. Login");
			System.out.println("3. Run Tests");
			System.out.println("4. Exit");
			System.out.print("Choose an option: ");
			String choice = scanner.nextLine();

			if (choice.equals("1")) {
				registerDetails();
			} else if (choice.equals("2")) {
				returnLoginStatus();
			} else if (choice.equals("3")) {
				runUnitTests();
			} else if (choice.equals("4")) {
				System.out.println("Thank You & Goodbye!");
				break;
			} else {
				System.out.println("Invalid option.");
			}
		}
	}

	public static void registerDetails() {
		System.out.print("Enter Your Name: ");
		String name = scanner.nextLine();

		System.out.print("Enter Your Surname: ");
		String surname = scanner.nextLine();

		String phone;
		while (true) {
			System.out.print("Enter Number (must start with +27): ");
			phone = scanner.nextLine();
			if (checkCellPhoneNumber(phone)) {
				break;
			} else {
				System.out.println("Invalid format.Please use region code (+27) at the beginning.");
			}
		}

		String username;
		while (true) {
			System.out.print("Enter Username (max 8 characters, must contain '!'): ");
			username = scanner.nextLine();
			if (checkUserName(username)) {
				break;
			} else {
				System.out.println("Incorrect username requirements.");
			}
		}

		String password;
		while (true) {
			System.out.print("Enter Password: ");
			password = scanner.nextLine();
			if (checkPasswordComplexity(password)) {
				break;
			} else {
				System.out.println("Your password is weak.Please ensure theres are 8+ characters, 1 uppercase, 1 lowercase, and 1 special character.");
			}
		}

		userDatabase.add(new Details(name, surname, phone, username, password));
		System.out.println("\nRegistration successful!");
	}

	public static boolean returnLoginStatus() {
		System.out.print("Enter Number: ");
		String loginPhone = scanner.nextLine();
		System.out.print("Enter Password: ");
		String loginPass = scanner.nextLine();

		for (Details user : userDatabase) {
			if (user.number.equals(loginPhone) && user.password.equals(loginPass)) {
				System.out.println("\nwelcome " + user.name + ", " + user.surname + " it's so nice to meet you");
				return true;
			}
		}

		System.out.println("\nLogin failed. Check your credentials.");
		return false;
	}


	public static boolean checkCellPhoneNumber(String number) {
		return number.startsWith("+27") && number.length() > 3;
	}

	public static boolean checkUserName(String username) {
		return username.length() <= 8 && username.contains("!");
	}

	public static boolean checkPasswordComplexity(String password) {
		if (password.length() < 10) return false;

		boolean hasUpper = Pattern.compile("[A-Z]").matcher(password).find();
		boolean hasLower = Pattern.compile("[a-z]").matcher(password).find();
		boolean hasSpecial = Pattern.compile("[#%^*+=<>b,B#B%~!?$&@:;]").matcher(password).find();

		return hasUpper && hasLower && hasSpecial;
	}

	// --- UNIT TESTS ---
	public static void runUnitTests() {
		System.out.println("\n--- Starting Unit Tests ---");
		int passed = 0;
		int total = 5;

//Test 1
		if (checkCellPhoneNumber("+27719131211") == true) {
			System.out.println("Test 1 (Valid Phone): PASSED");
			passed++;
		} else {
			System.out.println("Test 1 (Valid Phone): FAILED");
		}

		// Test 2
		if (checkCellPhoneNumber("0719131211") == false) {
			System.out.println("Test 2 (Invalid Phone): PASSED");
			passed++;
		} else {
			System.out.println("Test 2 (Invalid Phone): FAILED");
		}

		// Test 3
		if (checkUserName("Olerato!") == true) {
			System.out.println("Test 3 (Valid Username): PASSED");
			passed++;
		} else {
			System.out.println("Test 3 (Valid Username): FAILED");
		}

		// Test 4
		if (checkUserName("Olerato!") == false) {
			System.out.println("Test 4 (Long Username): PASSED");
			passed++;
		} else {
			System.out.println("Test 4 (Long Username): FAILED");
		}

		// Test 5
		if (checkPasswordComplexity("P@ssword69") == true) {
			System.out.println("Test 5 (Strong Password): PASSED");
			passed++;
		} else {
			System.out.println("Test 5 (Strong Password): FAILED");
		}

		System.out.println("\nTests Completed: " + passed + "/" + total + " passed.");
	}
}
