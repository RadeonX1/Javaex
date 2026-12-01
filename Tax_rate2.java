import javax.swing.JOptionPane;

class Taxrate2 {
    public void start(){
        String salaryInput;
        // รับข้อมูลเงินเดือนรายเดือนจากผู้ใช้
        salaryInput = JOptionPane.showInputDialog("Enter monthly salary (0 to quit):");
        double monthlySalary = Double.parseDouble (salaryInput);

        // ตรวจสอบว่าเงินเดือนเป็น 0 หรือไม่
        if (monthlySalary == 0) {
            JOptionPane.showMessageDialog(null, "Exit Program", "Message", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // คำนวณรายได้ต่อปี
        int annualIncome = (int) (monthlySalary * 12);
        double[] taxResults = cal_taxrate(annualIncome);

        double taxRate = taxResults[0]; 
        double taxPaid = taxResults[1];

        JOptionPane.showMessageDialog(null, 
        "Annual Income: " + annualIncome + "\n" +
        "Tax Rate: " + (taxRate * 100) + "%\n" + 
        "Tax to be Paid: " + String.format("%.2f", taxPaid),
        "Messge", JOptionPane.INFORMATION_MESSAGE);
    }
    public static double[] cal_taxrate(int annualIncome){
        double taxRate = 0, taxPaid = 0 ;
        // คำนวณอัตราภาษีและภาษีที่ต้องจ่าย
        if (annualIncome <= 150000) {
            taxRate = 0.0;
            taxPaid = 0.0;
        } else if (annualIncome <= 300000) {
            taxRate = 0.05;
            taxPaid = (annualIncome - 150000) * taxRate;
        } else if (annualIncome <= 500000) {
            taxRate = 0.10;
            taxPaid = (300000 - 150000) * 0.05 + (annualIncome - 300000) * taxRate;
        } else if (annualIncome <= 750000) {
            taxRate = 0.15;
            taxPaid = (300000 - 150000) * 0.05 + (500000 - 300000) * 0.10 + (annualIncome - 500000) * taxRate;
        } else if (annualIncome <= 1000000) {
            taxRate = 0.20;
            taxPaid = (300000 - 150000) * 0.05 + (500000 - 300000) * 0.10 + (750000 - 500000) * 0.15 + (annualIncome - 750000) * taxRate;
        } else {
            taxRate = 0.25;
            taxPaid = (300000 - 150000) * 0.05 + (500000 - 300000) * 0.10 + (750000 - 500000) * 0.15 + (1000000 - 750000) * 0.20 + (annualIncome - 1000000) * taxRate;
        }
        
        return new double[]{taxRate, taxPaid};

    }
    public static void main(String[] args) {
        Taxrate2 taxrate2 = new Taxrate2();
        System.out.println("VAT Calculator");
        taxrate2.start();
        
    }
    
}
