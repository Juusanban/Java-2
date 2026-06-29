import java.util.Scanner;

public class Main {
    private static Staff[] staffList = {
            new KitchenStaff("S001", "Sato", 220000, 20000),
            new HallStaff("S002", "Suzuki", 210000, 15000),
            new ManagerStaff("S003", "Tanaka", 260000, 50000),
            new PartTimeStaff("S004", "Yamada", 1200, 96),
            new KitchenStaff("S005", "Kobayashi", 230000, 25000)
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            showMenu();
            choice = readInt(scanner);

            switch (choice) {
                case 1:
                    showAllStaff();
                    break;
                case 2:
                    searchStaffById(scanner);
                    break;
                case 3:
                    showSalaryList();
                    break;
                case 4:
                    showSalarySummary();
                    break;
                case 5:
                    showWorkReports();
                    break;
                case 0:
                    System.out.println("プログラムを終了します。");
                    break;
                default:
                    System.out.println("正しい番号を入力してください。");
                    break;
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("=== Restaurant Staff Manager ===");
        System.out.println("1. スタッフ一覧を表示");
        System.out.println("2. IDでスタッフを検索");
        System.out.println("3. 給与一覧を表示");
        System.out.println("4. 給与合計と平均を表示");
        System.out.println("5. 作業内容を表示");
        System.out.println("0. 終了");
        System.out.print("番号を選択してください: ");
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("数字を入力してください: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private static void showAllStaff() {
        System.out.println();
        System.out.println("--- スタッフ一覧 ---");

        for (Staff staff : staffList) {
            staff.printInfo();
        }
    }

    private static void searchStaffById(Scanner scanner) {
        System.out.print("検索するIDを入力してください: ");
        String id = scanner.next();

        Staff staff = findStaffById(id);

        if (staff == null) {
            System.out.println("該当するスタッフが見つかりません。");
            System.out.println();
            return;
        }

        System.out.println();
        staff.printInfo();
    }

    private static Staff findStaffById(String id) {
        for (Staff staff : staffList) {
            if (staff.getId().equalsIgnoreCase(id)) {
                return staff;
            }
        }

        return null;
    }

    private static void showSalaryList() {
        System.out.println();
        System.out.println("--- 給与一覧 ---");

        for (Staff staff : staffList) {
            System.out.println(staff.getId() + " " + staff.getName() + " : " + staff.calculateSalary() + " yen");
        }

        System.out.println();
    }

    private static void showSalarySummary() {
        int total = 0;

        for (Staff staff : staffList) {
            total += staff.calculateSalary();
        }

        int average = total / staffList.length;

        System.out.println();
        System.out.println("--- 給与合計と平均 ---");
        System.out.println("Total salary: " + total + " yen");
        System.out.println("Average salary: " + average + " yen");
        System.out.println();
    }

    private static void showWorkReports() {
        System.out.println();
        System.out.println("--- 作業内容 ---");

        for (Staff staff : staffList) {
            System.out.println(staff.getId() + " " + staff.getName());
            System.out.println(staff.getWorkReport());
            System.out.println();
        }
    }
}