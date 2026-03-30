package Ex10_6;


import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        OrderManager manager = new OrderManager();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Sửa đơn hàng");
            System.out.println("3. Xóa đơn hàng");
            System.out.println("4. Hiển thị danh sách");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Nhập sai định dạng!");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Nhập mã đơn: ");
                    String id = sc.nextLine();

                    System.out.print("Nhập tên khách: ");
                    String name = sc.nextLine();

                    manager.add(new Order(id, name));
                    break;

                case 2:
                    try {
                        System.out.print("Nhập vị trí cần sửa: ");
                        int index = Integer.parseInt(sc.nextLine());

                        System.out.print("Nhập mã mới: ");
                        String newId = sc.nextLine();

                        System.out.print("Nhập tên mới: ");
                        String newName = sc.nextLine();

                        manager.update(index, new Order(newId, newName));
                    } catch (Exception e) {
                        System.out.println("Lỗi nhập liệu!");
                    }
                    break;

                case 3:
                    try {
                        System.out.print("Nhập vị trí cần xóa: ");
                        int index = Integer.parseInt(sc.nextLine());

                        manager.delete(index);
                    } catch (Exception e) {
                        System.out.println("Lỗi nhập liệu!");
                    }
                    break;

                case 4:
                    manager.display();
                    break;

                case 0:
                    System.out.println("Thoát chương trình!");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}
