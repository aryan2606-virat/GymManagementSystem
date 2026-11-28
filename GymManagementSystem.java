import java.io.*;
import java.time.LocalDate;
import java.util.*;

// 1. Member Entity Class
class Member implements Serializable {
    private static final long serialVersionUID = 1L;
    int id;
    String name;
    int age;
    String phone;
    String plan; // Monthly, Quarterly, Annual
    String workoutSplit; // PPL, Upper/Lower, Full Body
    boolean feesPaid;
    LocalDate joinDate;

    public Member(int id, String name, int age, String phone, String plan, String workoutSplit, boolean feesPaid) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.phone = phone;
        this.plan = plan;
        this.workoutSplit = workoutSplit;
        this.feesPaid = feesPaid;
        this.joinDate = LocalDate.now();
    }

    @Override
    public String toString() {
        return String.format("%-5d | %-18s | %-4d | %-12s | %-10s | %-14s | %-8s | %s",
                id, name, age, phone, plan, workoutSplit, (feesPaid ? "PAID" : "PENDING"), joinDate);
    }
}

// 2. Trainer Entity Class
class Trainer implements Serializable {
    private static final long serialVersionUID = 1L;
    int id;
    String name;
    String specialization;
    String shift;

    public Trainer(int id, String name, String specialization, String shift) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.shift = shift;
    }

    @Override
    public String toString() {
        return String.format("%-5d | %-18s | %-20s | %-10s", id, name, specialization, shift);
    }
}

// 3. Main Management Engine
public class GymManagementSystem {
    private static final String MEMBER_FILE = "members_data.dat";
    private static final String TRAINER_FILE = "trainers_data.dat";

    private static List<Member> members = new ArrayList<>();
    private static List<Trainer> trainers = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadData();
        int choice;

        do {
            System.out.println("\n==========================================");
            System.out.println("       GYM MANAGEMENT SYSTEM (JAVA)       ");
            System.out.println("==========================================");
            System.out.println("1. Add New Member");
            System.out.println("2. View All Members");
            System.out.println("3. Search Member by ID");
            System.out.println("4. Update Fee Status");
            System.out.println("5. Delete Member");
            System.out.println("6. Add Trainer");
            System.out.println("7. View All Trainers");
            System.out.println("8. Save & Exit");
            System.out.print("Enter choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid input! Number daalo: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine(); // buffer clear

            switch (choice) {
                case 1 -> addMember();
                case 2 -> viewMembers();
                case 3 -> searchMember();
                case 4 -> updateFeeStatus();
                case 5 -> deleteMember();
                case 6 -> addTrainer();
                case 7 -> viewTrainers();
                case 8 -> {
                    saveData();
                    System.out.println("Data saved. Exiting system...");
                }
                default -> System.out.println("Galat choice! 1 se 8 ke beech select karo.");
            }
        } while (choice != 8);
    }

    // --- MEMBER OPERATIONS ---
    private static void addMember() {
        int id = members.isEmpty() ? 101 : members.get(members.size() - 1).id + 1;

        System.out.print("Member Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Membership Plan (Monthly / Quarterly / Annual): ");
        String plan = sc.nextLine();

        System.out.print("Workout Split (PPL / Upper-Lower / Full-Body): ");
        String split = sc.nextLine();

        System.out.print("Fees Paid? (true/false): ");
        boolean paid = sc.nextBoolean();
        sc.nextLine();

        members.add(new Member(id, name, age, phone, plan, split, paid));
        saveData();
        System.out.println("Member registered successfully! Assigned ID: " + id);
    }

    private static void viewMembers() {
        if (members.isEmpty()) {
            System.out.println("Abhi koi member registered nahi hai.");
            return;
        }
        System.out.println("\n------------------------------------------------------------------------------------------------------");
        System.out.printf("%-5s | %-18s | %-4s | %-12s | %-10s | %-14s | %-8s | %s\n",
                "ID", "Name", "Age", "Phone", "Plan", "Split", "Fees", "Joined");
        System.out.println("------------------------------------------------------------------------------------------------------");
        for (Member m : members) {
            System.out.println(m);
        }
        System.out.println("------------------------------------------------------------------------------------------------------");
    }

    private static void searchMember() {
        System.out.print("Enter Member ID to search: ");
        int id = sc.nextInt();
        for (Member m : members) {
            if (m.id == id) {
                System.out.println("\nMember Found:");
                System.out.println(m);
                return;
            }
        }
        System.out.println("ID " + id + " ka koi member nahi mila.");
    }

    private static void updateFeeStatus() {
        System.out.print("Enter Member ID: ");
        int id = sc.nextInt();
        for (Member m : members) {
            if (m.id == id) {
                System.out.print("Mark fees as PAID? (true/false): ");
                m.feesPaid = sc.nextBoolean();
                saveData();
                System.out.println("Fee status updated for " + m.name);
                return;
            }
        }
        System.out.println("Member ID nahi mili.");
    }

    private static void deleteMember() {
        System.out.print("Enter Member ID to remove: ");
        int id = sc.nextInt();
        Iterator<Member> iterator = members.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().id == id) {
                iterator.remove();
                saveData();
                System.out.println("Member removed successfully.");
                return;
            }
        }
        System.out.println("Member ID nahi mili.");
    }

    // --- TRAINER OPERATIONS ---
    private static void addTrainer() {
        int id = trainers.isEmpty() ? 1 : trainers.get(trainers.size() - 1).id + 1;

        System.out.print("Trainer Name: ");
        String name = sc.nextLine();

        System.out.print("Specialization (Hypertrophy / Strength / Conditioning): ");
        String spec = sc.nextLine();

        System.out.print("Shift (Morning / Evening): ");
        String shift = sc.nextLine();

        trainers.add(new Trainer(id, name, spec, shift));
        saveData();
        System.out.println("Trainer added! Trainer ID: " + id);
    }

    private static void viewTrainers() {
        if (trainers.isEmpty()) {
            System.out.println("Koi trainer record nahi hai.");
            return;
        }
        System.out.println("\n-----------------------------------------------------------------");
        System.out.printf("%-5s | %-18s | %-20s | %-10s\n", "ID", "Name", "Specialization", "Shift");
        System.out.println("-----------------------------------------------------------------");
        for (Trainer t : trainers) {
            System.out.println(t);
        }
        System.out.println("-----------------------------------------------------------------");
    }

    // --- FILE HANDLING (AUTO-SAVE & LOAD) ---
    @SuppressWarnings("unchecked")
    private static void loadData() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(MEMBER_FILE))) {
            members = (List<Member>) ois.readObject();
        } catch (Exception ignored) {}

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(TRAINER_FILE))) {
            trainers = (List<Trainer>) ois.readObject();
        } catch (Exception ignored) {}
    }

    private static void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(MEMBER_FILE))) {
            oos.writeObject(members);
        } catch (IOException e) {
            System.out.println("Error saving members: " + e.getMessage());
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(TRAINER_FILE))) {
            oos.writeObject(trainers);
        } catch (IOException e) {
            System.out.println("Error saving trainers: " + e.getMessage());
        }
    }
}