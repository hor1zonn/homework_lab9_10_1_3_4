import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

class StudentGradeFilter {
    
    public static void main(String[] args) {
        String inputFile = "studentsGroup4.txt";
        String outputFile = "studentsGrade5.txt";
        
        int totalStudents = 0;
        int studentsWithGrade5 = 0;
        
        try (
            FileReader fileReader = new FileReader(inputFile);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            
            FileWriter fileWriter = new FileWriter(outputFile);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter)
        ) {
            
            System.out.println("reading file " + inputFile + "");
            
            String line;
            
            while ((line = bufferedReader.readLine()) != null) {
                totalStudents++;
                
                String[] parts = line.split("\\s+");
                
                if (parts.length >= 3) {
                    String lastName = parts[0];
                    String firstName = parts[1];
                    String grade = parts[parts.length - 1];
                    
                    if (grade.equals("5")) {
                        studentsWithGrade5++;
                        
                        bufferedWriter.write(line);
                        bufferedWriter.newLine();
                        
                        System.out.println("students with mark 5: " + 
                                         lastName + " " + firstName);
                    }
                }
            }
            
            System.out.println("stats:");
            System.out.println("total: " + totalStudents);
            System.out.println("students with mark 5: " + studentsWithGrade5);
            System.out.println("result saved to file: " + outputFile);
            
       } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}