
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // System.out.println("Placement Eligibility Decision Engine");
        Scanner sc = new Scanner(System.in);

        String name = sc.next();
        double percentage = sc.nextDouble();
        int backlogs = sc.nextInt();
        int graduationYear = sc.nextInt();
        int skillCount = sc.nextInt();

        String[] skills = new String[skillCount];
        for (int i = 0; i < skillCount; i++) {
            skills[i] = sc.next();
        }

        Candidate candidate = new Candidate(name, percentage, backlogs, graduationYear, skills);
        String[] requiredSkills = {"Java", "SQL"};

        Job job = new Job(
                "Infosys",
                "Java Developer",
                65.0,
                0,
                2026,
                requiredSkills
        );

        EligibilityChecker e = new EligibilityChecker();

        System.out.println("================================");
        System.out.println("PLACEMENT ELIGIBILITY RESULT");
        System.out.println("================================");
        System.out.println();

        System.out.println("Candidate: " + candidate.getName());
        System.out.println("Company: " + job.getCompany());
        System.out.println("Role: " + job.getRole());
        System.out.println();

        boolean eligible = e.evaluate(candidate, job);

        System.out.println();

        if (eligible) {
            System.out.println("Final Result : ELIGIBLE");
        } else {
            System.out.println("Final Result : NOT ELIGIBLE");
        }

        System.out.println("================================");

        sc.close();
    }
}
