import java.util.Random;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

public class Random_grade {
    
    public static void random_input(){
        String subjects;
        boolean isRunning = true;
        while(isRunning){
            subjects = JOptionPane.showInputDialog("Enter Number of Subjects (0-exit) : ");
            if (subjects == null || subjects.equals("0")) {
                JOptionPane.showMessageDialog(null,"Exit Program...");
                isRunning = false;
            } else{
                int subjects_count;
                subjects_count = Integer.parseInt(subjects);
                if (subjects_count > 0 && subjects_count <= 8) {
                    String[][] data = new String[subjects_count][6];
                    generate_scores(data);
                    Calculate_grade(data);
                    displayReport(data);
                }
                else{
                    JOptionPane.showMessageDialog(null,"Enter again");
                }
            }
        }
        System.exit(0);
    }

    public static void generate_scores (String[][] data){
        Random random = new Random();
        StringBuilder report = new StringBuilder();
        report.append("Randomized scores:\n");
        report.append("========================================\n");
        report.append("Sub No.\tMid\tFinal\tHW\n");
        report.append("========================================\n");

        for (int i = 0; i < data.length; i++){
            int mid = random.nextInt(31);
            int final_exem = random.nextInt(41);
            int home_work = random.nextInt(31);
            data[i][0] = String.valueOf(mid);
            data[i][1] = String.valueOf(final_exem);
            data[i][2] = String.valueOf(home_work);
            report.append((i + 1) + "\t" + mid + "\t" + final_exem + "\t" + home_work + "\n");
        }
        JTextArea textArea = new JTextArea(report.toString());
        JOptionPane.showMessageDialog(null, textArea, "generate_scores", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void Calculate_grade(String[][] data){
        StringBuilder report = new StringBuilder();
        report.append("Calculategrade\n");
        report.append("=========================================\n");
        report.append("Sub No.\ttotal\tgrade\n");
        report.append("=========================================\n");
        for (int i = 0; i < data.length; i++){
            String grade;
            int grade_value;
            int mid = Integer.parseInt(data[i][0]);
            int final_exem = Integer.parseInt(data[i][1]);
            int home_work = Integer.parseInt(data[i][2]);
            int total = mid + final_exem + home_work;

           if (total >= 80) {
                grade = "A";
                grade_value = 4;
           }else if(total >=70){
                grade = "B";
                grade_value = 3;
           }else if (total >= 60) {
                grade = "C";
                grade_value = 2;
           }else if (total >= 60) {
                grade = "D";
                grade_value = 1;
           }else{
                grade = "F";
                grade_value = 0;
           }
           data[i][3] = String.valueOf(total);
           data[i][4] = grade;
           data[i][5] = String.valueOf(grade_value);
           report.append((i + 1) + "\t" + total + "\t" + grade + "\n");
           
        }
        JTextArea textArea = new JTextArea(report.toString());
        JOptionPane.showMessageDialog(null, textArea, "Calculategrade", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void displayReport(String[][] data) {
        StringBuilder report = new StringBuilder();
        int totalGradeValue = 0;

        report.append("Detailed Report:\n");
        report.append("====================================================================\n");
        report.append("Sub No.\tMid\tFinal\tHW\tTotal\tGrade\n");
        report.append("====================================================================\n");

        for (int i = 0; i < data.length; i++) {
            report.append((i + 1));
            for (int j = 0; j < data[i].length - 1; j++) {
                report.append("\t" + data[i][j]);
            }
            totalGradeValue += Integer.parseInt(data[i][5]);
            report.append("\n");
        }

        float gpa = (float) totalGradeValue / data.length;
        report.append("====================================================================\n");
        report.append("Grade Point Average (GPA): " + String.format("%.2f", gpa));

        JTextArea textArea = new JTextArea(report.toString());
        JOptionPane.showMessageDialog(null, textArea, "Final Report", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        Random_grade.random_input();
    }
}
