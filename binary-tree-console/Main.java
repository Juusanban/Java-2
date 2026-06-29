import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BinarySearchTree tree = new BinarySearchTree();

        int[] sampleData = {50, 30, 70, 20, 40, 60, 80};

        for (int value : sampleData) {
            tree.insert(value);
        }

        int choice;

        do {
            showMenu();
            choice = readInt(scanner);

            switch (choice) {
                case 1:
                    insertValue(scanner, tree);
                    break;
                case 2:
                    searchValue(scanner, tree);
                    break;
                case 3:
                    System.out.print("Inorder: ");
                    tree.printInOrder();
                    break;
                case 4:
                    System.out.print("Preorder: ");
                    tree.printPreOrder();
                    break;
                case 5:
                    System.out.print("Postorder: ");
                    tree.printPostOrder();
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
        System.out.println("=== Binary Tree Console ===");
        System.out.println("1. 数値を追加");
        System.out.println("2. 数値を検索");
        System.out.println("3. Inorderで表示");
        System.out.println("4. Preorderで表示");
        System.out.println("5. Postorderで表示");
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

    private static void insertValue(Scanner scanner, BinarySearchTree tree) {
        System.out.print("追加する数値を入力してください: ");
        int value = readInt(scanner);

        tree.insert(value);
        System.out.println(value + " を追加しました。");
        System.out.println();
    }

    private static void searchValue(Scanner scanner, BinarySearchTree tree) {
        System.out.print("検索する数値を入力してください: ");
        int value = readInt(scanner);

        if (tree.search(value)) {
            System.out.println(value + " は見つかりました。");
        } else {
            System.out.println(value + " は見つかりませんでした。");
        }

        System.out.println();
    }

}