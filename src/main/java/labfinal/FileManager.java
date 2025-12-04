package labfinal;
import java.io.*;
import java.util.ArrayList;

public class FileManager {
    public static void writeProfilesToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Data.txt"))) {
            for (Seeker seeker : NewJFrame.sb) {
                writer.write(seeker.name + "-" + seeker.e_qualification + "-" + seeker.dept + "-" + seeker.gender + "\n");
            }

            writer.write("\n");

            for (Recruiter recruiter : NewJFrame.sl) {
                writer.write(recruiter.company + "-" + recruiter.post_name + "-" + recruiter.skill + "-" + recruiter.vacancy + "\n");
            }

            System.out.println("Data written to file.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void readProfilesFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("Data.txt"))) {
            String line;
            boolean isSeekerSection = true;

            while ((line = reader.readLine()) != null) {
                if (line.isEmpty()) {
                    isSeekerSection = false;
                    continue;
                }

                String[] data = line.split("-");
                if (isSeekerSection) {
                    Seeker seeker = new Seeker(data[0], data[1], data[2], data[3], "", "", "", "", "", "");
                    NewJFrame.sb.add(seeker);
                } else {
                    Recruiter recruiter = new Recruiter(data[0], data[1], "", data[2], data[3], "", "", "");
                    NewJFrame.sl.add(recruiter);
                }
            }

            System.out.println("Data read from file.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
