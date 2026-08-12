import java.util.Scanner;

public class Demo2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double Social_insurance = 0.08;
        final double Health_Insurance = 0.015;
        final double Unemployment_Insurance = 0.1;
        final double union_fee = 150000;


        System.out.println("nhap ma nhan vien");
        String employeeid = sc.nextLine();
        System.out.println("nhap ho ten nhan vien");
        String employeeName = sc.nextLine();
        System.out.println("nhap so gio lam");
        double workingHours = Double.parseDouble(sc.nextLine());
        System.out.println("nhap luong theo gio lam");
        double hourlyRate = Double.parseDouble(sc.nextLine());
        System.out.println("nhap luong phu cap");
        double allowance = Double.parseDouble(sc.nextLine());
// tính lương cơ bản
        double baseSalary = workingHours * hourlyRate;
        // tính lương theo giờ.
           double grossSalary = (workingHours * hourlyRate) + allowance;
        // tính tổng các khoảng khấu trừ.
        double totalDeduction = baseSalary * Social_insurance + baseSalary * Health_Insurance + baseSalary * Unemployment_Insurance + union_fee;
        // tính tổng lương nhận và khấu trừ.
        double Netsalary = grossSalary - totalDeduction;

        System.out.printf(""" 
                +-------------------------------------------------------------------+
                                |               PHIẾU LƯƠNG NHÂN VIÊN (PAYROLL SLIP)                |
                                +-------------------------------------------------------------------+
                                | Mã nhân viên   : %-30s                                   |
                                | Họ và tên      : %s                                            |
                                | Số giờ làm việc: %f giờ  | Lương giờ:         %.2f VNĐ          |
                                +-------------------------------------------------------------------+
                                | I. THU NHẬP (EARNINGS)                                            |
                                | - Lương cơ bản theo giờ               :        %.2f VNĐ           |
                                | - Phụ cấp cố định                     :         %.2f VNĐ          |
                                | -> TỔNG THU NHẬP GỘP (GROSS)          :        %.2f VNĐ           |
                                +-------------------------------------------------------------------+
                                | II. KHẤU TRỪ BẢO HIỂM & ĐOÀN PHÍ (DEDUCTIONS)                     |
                                | - BHXH (8.0%%)                         :         %.2f VNĐ          |
                                | - BHYT (1.5%%)                         :           %.2f VNĐ        |
                                | - BHTN (1.0%%)                         :           %.2f VNĐ        |
                                | - Đoàn phí Công đoàn (Cố định)        :           %.2f VNĐ        |
                                | -> TỔNG KHẤU TRỪ                      :         %.2f VNĐ          |
                                +-------------------------------------------------------------------+
                                | III. THỰC NHẬN (NET PAY)                                          |
                                | -> LƯƠNG THỰC NHẬN CUỐI CÙNG          :        %.2f VNĐ           |
                                +-------------------------------------------------------------------+
                """,
                        employeeid,
                employeeName,
                workingHours,
                hourlyRate,
                baseSalary,
                allowance,
                grossSalary,
                (baseSalary * Social_insurance),
                (baseSalary * Unemployment_Insurance),
                (baseSalary * Health_Insurance), union_fee,
                Netsalary,
                totalDeduction
        );
    }
}
