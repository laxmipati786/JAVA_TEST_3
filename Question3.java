import java.io.*;

class PersonalDiary {

    public void writeNote(String fileName, String note) {

        try {

            File file = new File(fileName);

            if (!file.exists()) {
                file.createNewFile();
            }

            FileWriter fw = new FileWriter(fileName, true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(note);
            bw.newLine();

            bw.close();
            fw.close();

        } catch (IOException e) {
            System.out.println("Error: Could not save note.");
        }
    }

    public void createBackup(String sourceFile, String backupFile) {

        try {

            FileReader fr = new FileReader(sourceFile);
            BufferedReader br = new BufferedReader(fr);

            FileWriter fw = new FileWriter(backupFile);
            BufferedWriter bw = new BufferedWriter(fw);

            String line;

            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine();
            }

            br.close();
            fr.close();
            bw.close();
            fw.close();

        } catch (IOException e) {
            System.out.println("Error: Could not create backup.");
        }
    }
}

public class Question3 {

    public static void main(String[] args) {

        PersonalDiary diary = new PersonalDiary();

        diary.writeNote("my_diary.txt",
                "Entry 1: Today I started learning Java File I/O.");
        diary.writeNote("my_diary.txt",
                "Entry 2: It was a bit confusing, but I'm getting the hang of it.");
        diary.writeNote("my_diary.txt",
                "Entry 3: I successfully created and copied a file!");

        diary.createBackup("my_diary.txt", "diary_backup.txt");

        System.out.println("Diary updated and backup created successfully.");
    }
}
