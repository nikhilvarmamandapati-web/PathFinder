
public class AfterIntermediate {

    public static void recommendCourses(String stream, String interest) {

        stream = stream.toUpperCase();
        interest = interest.toLowerCase();

        System.out.println("\n================================");
        System.out.println("  HIGHER EDUCATION GUIDANCE");
        System.out.println("================================");

        System.out.println("\nYour Stream: " + stream);
        System.out.println("Your Interest: " + interest);

        if (stream.equals("MPC")) {

            System.out.println("\nRecommended Courses:");

            System.out.println("1. B.Tech - Engineering");
            System.out.println("2. B.Sc - Mathematics / Physics");
            System.out.println("3. BCA - Computer Applications");
            System.out.println("4. B.Arch - Architecture");

            if (interest.contains("computer") ||
                interest.contains("technology")) {
                System.out.println("\nBest Matches:");
                System.out.println("B.Tech CSE and BCA");
                System.out.println("Reason: Suitable for computer and technology interests.");
            }

            else if (interest.contains("science")) {
                System.out.println("\nBest Match: B.Sc");
                System.out.println("Reason: Suitable for science interests.");
            }
        }

        else if (stream.equals("BIPC")) {

            System.out.println("\nRecommended Courses:");

            System.out.println("1. MBBS");
            System.out.println("2. BDS");
            System.out.println("3. B.Pharmacy");
            System.out.println("4. B.Sc Nursing");
            System.out.println("5. B.Sc Biotechnology");

            if (interest.contains("medicine") ||
                interest.contains("health")) {
                System.out.println("\nBest Matches:");
                System.out.println("MBBS, BDS and B.Sc Nursing");
                System.out.println("Reason: Related to healthcare interests.");
            }

            else if (interest.contains("research") ||
                     interest.contains("biology")) {
                System.out.println("\nBest Match: B.Sc Biotechnology");
                System.out.println("Reason: Related to biology and research.");
            }
        }

        else if (stream.equals("MEC") || stream.equals("CEC")) {

            System.out.println("\nRecommended Courses:");

            System.out.println("1. B.Com - Commerce");
            System.out.println("2. BBA - Business Administration");
            System.out.println("3. BA - Arts");
            System.out.println("4. Economics");
            System.out.println("5. Law (subject to eligibility)");

            if (interest.contains("business") ||
                interest.contains("management")) {
                System.out.println("\nBest Match: BBA");
                System.out.println("Reason: Related to business and management.");
            }

            else if (interest.contains("finance") ||
                     interest.contains("account")) {
                System.out.println("\nBest Match: B.Com");
                System.out.println("Reason: Related to finance and accounting.");
            }
        }

        else if (stream.equals("HEC")) {

            System.out.println("\nRecommended Courses:");

            System.out.println("1. BA - Humanities");
            System.out.println("2. BSW - Social Work");
            System.out.println("3. BBA - Business Administration");
            System.out.println("4. Journalism and Mass Communication");
            System.out.println("5. Law (subject to eligibility)");

            if (interest.contains("social")) {
                System.out.println("\nBest Match: BSW");
                System.out.println("Reason: Related to social service.");
            }

            else if (interest.contains("media") ||
                     interest.contains("writing")) {
                System.out.println("\nBest Match: Journalism");
                System.out.println("Reason: Related to communication and media.");
            }
        }

        else {
            System.out.println("\nStream not recognized.");
            System.out.println("Please enter MPC, BiPC, MEC, CEC or HEC.");
        }

        System.out.println("\nNote: These are guidance suggestions.");
        System.out.println("Check college admission and eligibility requirements.");
        System.out.println("================================");
    }
}
