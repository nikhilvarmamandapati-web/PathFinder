
public class EngineeringGuidance {

    public static void showOptions(String branch) {

        branch = branch.toLowerCase().trim();

        System.out.println("\n======================================");
        System.out.println("       ENGINEERING CAREER GUIDANCE");
        System.out.println("======================================");

        switch (branch) {

            case "cse":
            case "computer science":
                System.out.println("Branch: Computer Science Engineering");
                System.out.println("\nCareer Opportunities:");
                System.out.println("1. Software Developer");
                System.out.println("2. Web Developer");
                System.out.println("3. Data Analyst");
                System.out.println("4. Cybersecurity Analyst");
                System.out.println("\nSkills to develop:");
                System.out.println("Java, Python, SQL, Data Structures");
                break;

            case "ece":
            case "electronics":
                System.out.println("Branch: Electronics and Communication");
                System.out.println("\nCareer Opportunities:");
                System.out.println("1. Electronics Engineer");
                System.out.println("2. Embedded Systems Developer");
                System.out.println("3. Communication Engineer");
                System.out.println("\nSkills to develop:");
                System.out.println("Electronics, C, Embedded Systems");
                break;

            case "eee":
            case "electrical":
                System.out.println("Branch: Electrical and Electronics");
                System.out.println("\nCareer Opportunities:");
                System.out.println("1. Electrical Engineer");
                System.out.println("2. Power Systems Engineer");
                System.out.println("3. Control Systems Engineer");
                System.out.println("\nSkills to develop:");
                System.out.println("Electrical Circuits, MATLAB, Automation");
                break;

            case "mech":
            case "mechanical":
                System.out.println("Branch: Mechanical Engineering");
                System.out.println("\nCareer Opportunities:");
                System.out.println("1. Design Engineer");
                System.out.println("2. Manufacturing Engineer");
                System.out.println("3. Automobile Engineer");
                System.out.println("\nSkills to develop:");
                System.out.println("CAD, Mechanics, Manufacturing");
                break;

            case "civil":
                System.out.println("Branch: Civil Engineering");
                System.out.println("\nCareer Opportunities:");
                System.out.println("1. Civil Engineer");
                System.out.println("2. Structural Engineer");
                System.out.println("3. Construction Engineer");
                System.out.println("\nSkills to develop:");
                System.out.println("AutoCAD, Structural Design, Surveying");
                break;

            default:
                System.out.println("Branch not found.");
                System.out.println("Available branches: CSE, ECE, EEE, Mechanical, Civil");
        }

        System.out.println("\nNote: Explore different career paths");
        System.out.println("based on your interests and skills.");
        System.out.println("======================================");
    }
}
